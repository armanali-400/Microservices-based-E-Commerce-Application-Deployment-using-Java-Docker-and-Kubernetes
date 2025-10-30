
# 🛒 Microservices-based E-Commerce Application Deployment using Java, Docker, and Kubernetes

## 📘 Project Overview
This project demonstrates the design and deployment of a **cloud-native e-commerce application** using a **microservices architecture**.  
It includes three independently deployable services — **User Service**, **Product Service**, and **Order Service** — each developed with **Spring Boot**, containerized using **Docker**, and orchestrated using **Kubernetes**.

---

## 🧩 Services Overview

| Service Name | Description | Port |
|---------------|--------------|------|
| **User Service** | Manages user registration and user details. | `8081` |
| **Product Service** | Handles product catalog and stock management. | `8082` |
| **Order Service** | Manages orders and integrates with User & Product services. | `8083` |

Each service uses its own **MySQL database** and communicates with other services via **REST APIs**.

---

## ⚙️ Technologies Used

- **Backend:** Java, Spring Boot  
- **Database:** MySQL  
- **Containerization:** Docker  
- **Orchestration:** Kubernetes (via Minikube / WSL)  
- **Tools:** Kompose, Docker Compose, Postman, Eclipse STS, MySQL Workbench  
- **CI/CD (Optional):** Jenkins / GitHub Actions  
- **Cloud Awareness:** AWS (Cloud Practitioner Certified)

---

## 🏗️ Architecture

The application follows a **Microservices Architecture** pattern:
- Each service runs in its own container.
- Services communicate via REST endpoints.
- Databases are isolated for each service.
- Kubernetes handles scaling, service discovery, and high availability.
---

## 🚀 Project Workflow

### **1️⃣ Microservices Development**
Each service was developed independently using Spring Boot and configured with its own MySQL database.  
Inter-service communication was implemented using REST APIs.

---

### **2️⃣ Dockerization**
- Created `Dockerfile` for each service.  
- Built images and tested locally using **Docker Compose**.  
- Verified inter-service communication between containers.  

Example Commands:
```bash
docker build -t user-service .
docker build -t product-service .
docker build -t order-service .
docker-compose up
````

---

### **3️⃣ Pushing Images to Docker Hub**

```bash
docker login
docker tag <local-image> <dockerhub-username>/<image-name>:v1
docker push <dockerhub-username>/<image-name>:v1
```

All three microservice images were successfully pushed to the Docker Hub registry.

---

### **4️⃣ Kubernetes Deployment**

Kubernetes was configured on **WSL Ubuntu** with Docker Desktop.

Steps followed:

1. Pulled images from Docker Hub in WSL.
2. Used **Kompose** to convert Docker Compose YAML into Kubernetes manifests:

   kompose convert
   ```
3. Applied all manifests in Kubernetes:

   kubectl apply -f .
   ```
4. Verified deployments and services:

   kubectl get pods
   kubectl get svc
   ```
---

### **5️⃣ Testing**

* Accessed APIs via NodePort/Ingress.
  * User creation (User Service)
  * Product listing (Product Service)
  * Order creation (Order Service)
  * Automatic stock decrement observed in Product DB.

---

## 📂 Repository Structure

```
ecommerce-app/
│
├── user-service/
│   ├── src/
│   ├── Dockerfile
│   └── application.properties
│
├── product-service/
│   ├── src/
│   ├── Dockerfile
│   └── application.properties
│
├── order-service/
│   ├── src/
│   ├── Dockerfile
│   └── application.properties
│
├── docker-compose.yml
├── k8s-manifests/
│   ├── user-service-deployment.yaml
│   ├── product-service-deployment.yaml
│   ├── order-service-deployment.yaml
│   ├── mysql-services.yaml
│   └── configmap.yaml
└── README.md
```

---

## 🧠 Key Learnings

* Implemented **Microservices Architecture** using Java Spring Boot.
* Containerized applications using **Docker** and tested locally.
* Deployed scalable services using **Kubernetes**.
* Managed configurations using **ConfigMaps** and **Secrets**.
* Ensured seamless **inter-service communication** via REST APIs.
* Demonstrated **CI/CD readiness** for cloud-native environments.

---

## 💡 Future Enhancements

* Add **API Gateway (Spring Cloud Gateway)**.
* Implement **Service Discovery (Eureka)**.
* Add **Centralized Logging & Monitoring** (Prometheus + Grafana).
* Integrate **CI/CD Pipeline** (GitHub Actions / Jenkins).
* Deploy on **AWS EKS / GCP GKE** for production.

---