# Project configuration
APP_NAME = student-management
IMAGE_TAG = v1
CONTAINER_NAME = student-v1
PORT = 8080

# Build Spring Boot JAR
build:
	cd app && mvn clean package -DskipTests

# Build Docker image
docker-build: build
	docker build -t $(APP_NAME):$(IMAGE_TAG) ./app

# Run Docker container
run:
	docker run -d \
		--name $(CONTAINER_NAME) \
		-p $(PORT):8080 \
		$(APP_NAME):$(IMAGE_TAG)

# Stop Docker container
stop:
	docker stop $(CONTAINER_NAME)

# Remove Docker container
clean:
	docker rm -f $(CONTAINER_NAME)

# Show container logs
logs:
	docker logs -f $(CONTAINER_NAME)

# Show Docker images
images:
	docker images