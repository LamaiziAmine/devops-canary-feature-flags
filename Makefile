APP_NAME = student-management
VERSION ?= v1
CONTAINER_NAME = student-$(VERSION)
PORT ?= 8080

.PHONY: build docker-build run stop clean logs

build:
	cd app && mvn clean package -DskipTests

docker-build: build
	docker build \
		-t $(APP_NAME):$(VERSION) \
		./app

run:
	docker run -d \
		--name $(CONTAINER_NAME) \
		-p $(PORT):8080 \
		-e APP_VERSION=$(VERSION) \
		-e UNLEASH_API_URL=http://host.docker.internal:4242/api/ \
		$(APP_NAME):$(VERSION)

stop:
	docker stop $(CONTAINER_NAME)

clean:
	docker rm -f $(CONTAINER_NAME)

logs:
	docker logs -f $(CONTAINER_NAME)





# Kubernetes configuration
NAMESPACE = student-management

# Load Docker images into Minikube
minikube-load:
	minikube image load student-management:v1
	minikube image load student-management:v2

# Deploy Kubernetes resources
k8s-deploy:
	kubectl apply -f kubernetes/app/namespace.yaml
	kubectl apply -f kubernetes/app/deployment-stable.yaml
	kubectl apply -f kubernetes/app/service-stable.yaml
	kubectl apply -f kubernetes/app/deployment-canary.yaml
	kubectl apply -f kubernetes/app/service-canary.yaml

# Show Kubernetes resources
k8s-status:
	kubectl get pods -n $(NAMESPACE)
	kubectl get services -n $(NAMESPACE)

# Port forwarding - Stable
k8s-port-stable:
	kubectl port-forward -n $(NAMESPACE) service/student-stable 8081:80

# Port forwarding - Canary
k8s-port-canary:
	kubectl port-forward -n $(NAMESPACE) service/student-canary 8082:80


k8s-up: minikube-load k8s-deploy k8s-status