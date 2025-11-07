# CI-CD Project 8 (Java / Spring Boot)

**Configured for**
- DockerHub: `shiva1msk`
- GitHub repo: `https://github.com/Shiva1msk/project8cicd.git`
- Kubernetes: Minikube

## Repo Structure
```
project8cicd-java/
├── src/
│   └── main/java/com/example/project8cicd/Application.java
├── pom.xml
├── Dockerfile
├── Jenkinsfile
├── deployment.yaml
├── service.yaml
└── README.md
```

## Quickstart (local Minikube + Jenkins)

1. Install Java 17, Maven, Docker, Minikube, kubectl, and Jenkins on your machine.

2. Clone this repo:
   ```
   git clone https://github.com/Shiva1msk/project8cicd.git
   cd project8cicd
   ```

3. Build the jar locally (optional):
   ```
   mvn clean package -DskipTests
   ls target/project8cicd-1.0.0.jar
   ```

4. Build and run Docker image locally:
   ```
   docker build -t shiva1msk/project8cicd-java:latest .
   docker run -p 8080:8080 shiva1msk/project8cicd-java:latest
   ```

5. Push image to DockerHub:
   ```
   docker login -u shiva1msk
   docker push shiva1msk/project8cicd-java:latest
   ```

6. Start Minikube and deploy:
   ```
   minikube start --driver=docker
   kubectl apply -f deployment.yaml
   kubectl apply -f service.yaml
   kubectl get pods
   minikube service project8cicd-java-service
   ```

7. Jenkins setup:
   - Install Jenkins and plugins (Maven Integration, Docker Pipeline, Kubernetes CLI, Git).
   - Add credential with id `dockerhub-pass` (DockerHub password as Secret text).
   - Create a Pipeline job using `Pipeline script from SCM` and point to `https://github.com/Shiva1msk/project8cicd.git`.
   - Run the pipeline.

## Notes
- The Jenkinsfile runs `mvn clean package` and expects the built jar at `target/project8cicd-1.0.0.jar`.
- If you want to change artifact names, update `pom.xml` or `Dockerfile` accordingly.
