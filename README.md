# Appointment Coordination System [cloud_computing_2025]

**Course:** Cloud Computing  
**Semester:** SS2025  
**Author:** Marija Voloder

---

## Project Overview

- Containerized appointment coordination application
- Uses Spring Boot (Java backend service)
- Uses PostgreSQL (Database)
- Uses HAProxy (Load Balancer)
- Supports deployment with Docker Compose (local/single-host) and Kubernetes (scalable clusters)

---

## Development Environment

- Windows 10 / Windows 11 with Docker Desktop (includes Docker Compose and Kubernetes)
- Minikube for local Kubernetes testing
- Git for cloning the repository

---

## Prerequisites

- Docker Desktop installed and running (includes Docker Compose and Kubernetes)
- Minikube installed (with `minikube tunnel` for LoadBalancer support)
- `kubectl` CLI installed and configured for your Kubernetes cluster
- Git installed

---

## Getting the Code

git clone https://gitlab.hof-university.de/mariii/cloud_computing_2025.git

---

## HAProxy Configuration

---

HAProxy configuration needs to be adjusted based on your deployment environment (Docker Compose or Kubernetes).

- **For Docker Compose:** Edit the `haproxy.cfg` file located at `docker-images/haproxy/haproxy.cfg`. Uncomment the lines corresponding to the Docker Compose backend servers and comment out the Kubernetes backend server line.

- **For Kubernetes:** Edit the `haproxy.cfg` file located at `docker-images/haproxy/haproxy.cfg`. Uncomment the line corresponding to the Kubernetes backend server and comment out the Docker Compose backend server lines.

`haproxy.cfg `

backend springboot_back
balance roundrobin

    # Uncomment this line when using Kubernetes
    server springboot springboot.appointment-app.svc.cluster.local:8080 check

    # Uncomment these lines when using Docker Compose
    server springboot1 springboot-1:8080 check
    server springboot2 springboot-2:8080 check

## 🐳Running with Docker Compose

---

    ###1.  Make sure HAProxy is configured for Docker Compose (see section HAProxy Configuration).

    ###2.  Open a terminal in the project root.

    ###3.  Build and start the containers:

    `docker-compose up --build -d`

    ###4.  Once all services are up, access the app in your browser:\
        <http://localhost/appointments/new>

---

## ☸️Kubernetes (Minikube) Deployment

---

### 1\. Start Minikube

```minikube start --driver=docker```
Optionally with more resources:

```minikube start --driver=docker --cpus=4 --memory=4g```

### 2\. Point Docker to Minikube

```
minikube docker-env --shell powershell
& minikube -p minikube docker-env | Invoke-Expression

```

### 3\. Build Images Inside Minikube

```

docker build -t my-postgres ./docker-images/db-postgres
docker build -t myhaproxy ./docker-images/haproxy
docker build -t springboot ./docker-images/springboot

```

### 4\. Apply Kubernetes Resources

#### a. Apply the namespace

```

kubectl apply -f k8s-manifests/namespace.yaml

```

#### b. Apply all other manifests

```
kubectl apply -f k8s-manifests/

```

### 5\. Check pods and services

```
kubectl get pods -n appointment-app
kubectl get svc -n appointment-app

```

* * * * *

🌐 Accessing the App (Minikube)
-------------------------------

1.  Start the Minikube tunnel:

```
minikube tunnel

```

1.  Find your service's external IP:

```
kubectl get svc -n appointment-app

```
1.  Then access the Create Appointment website in your browser at:

```

http://localhost:8080/appointments/new

```

* * * * *

🧼 Tear Down
------------

### Docker Compose:

```

docker compose down

```

### Kubernetes: Cleaning Up and Re-deploying

If you want to delete and reset your Kubernetes setup:

```
kubectl delete -f k8s-manifests/
kubectl delete namespace appointment-app

```

> ⚠️ **Important:** If you delete the namespace and plan to recreate it, you must also clean up leftover volumes that may cause issues (especially with Minikube's default hostPath provisioner).\
> Run the following inside your Minikube VM:

```
minikube ssh
sudo ls /tmp/hostpath-provisioner
sudo rm -rf /tmp/hostpath-provisioner/*
exit

```

Then you can safely recreate the namespace and re-apply the resources.

## Web Application Overview
------------------------

The app offers a simple appointment coordination with three main pages:

1.  **Create Appointment:**\
    <http://localhost/appointments/new>\
    Create a new appointment with up to three fixed time suggestions.

2.  **Reply to Appointment:**\
    [http://localhost/appointments/{id}/reply]\
    Submit your availability for an appointment.

3.  **View Results:**\
    [http://localhost/appointments/{id}/results]\
    See aggregated responses to find the best appointment time.

This minimal setup covers creating, replying, and viewing appointment coordination easily.

````
