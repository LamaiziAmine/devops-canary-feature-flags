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