# Assumptions

- **Environment Setup:** The application is assumed to be deployed correctly, accessible from the test environment, and all required services are running.

- **JWT Behavior:** A valid JWT token is generated after successful login and is required to access protected pages and APIs.

- **Token Expiration:** JWT tokens are assumed to expire after a predefined duration. Once expired, users must log in again to access protected resources.

- **Validation Rules:** The application validates all mandatory fields, including Name, Email, Password, and Confirm Password, according to the specified business rules.

- **Authentication Flow:** Unauthenticated users attempting to access protected pages are redirected to the Login page or receive an appropriate unauthorized response.
