# product-service

Microservices communication example using a REST client.

This project is a minimal Spring Boot service that exposes a `/products` endpoint returning a sample list of products. It's intended as a starting point for demonstrating microservices communication using REST clients (e.g., RestTemplate, WebClient, OpenFeign).

## Quick local steps

1. Build and run tests:

   mvn test

2. Run the app locally:

   mvn spring-boot:run

3. Open HTTP GET http://localhost:8080/products to see the sample product list.

## How to create a GitHub repository and push

- Option A (GitHub website):
  1. Create a new repository on GitHub (choose a name like `product-service`).
  2. Follow the instructions on GitHub to add the remote and push an existing repository:
     git remote add origin https://github.com/<your-username>/product-service.git
     git branch -M main
     git push -u origin main

- Option B (GitHub CLI if installed):
  gh repo create <your-username>/product-service --public --source=. --remote=origin --push

If you'd like, I can prepare the push commands for you and (with a personal access token or gh CLI configured locally) push the code — tell me which method you prefer.
