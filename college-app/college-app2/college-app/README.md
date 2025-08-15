# College App - OAuth2 Authorization Server

This is a Spring Boot application that implements a custom OAuth2 authorization server for a college management system. It supports three user roles: **Admin**, **Student**, and **Teacher**.

## Features

- ✅ **Custom OAuth2 Authorization Server** using Spring Security OAuth2
- ✅ **Role-based Access Control** (ADMIN, STUDENT, TEACHER)
- ✅ **JWT Token Authentication**
- ✅ **MySQL Database Integration**
- ✅ **User Registration and Management**
- ✅ **Protected API Endpoints**

## Prerequisites

- Java 17+
- Maven 3.6+
- MySQL 8.0+
- Database: `metahorizon_college`

## Quick Start

### 1. Database Setup
```sql
CREATE DATABASE metahorizon_college;
```

### 2. Run the Application
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### 3. Default Users Created Automatically
- **Admin**: `admin` / `admin123`
- **Student**: `student` / `student123`
- **Teacher**: `teacher` / `teacher123`

## OAuth2 Endpoints

### Authorization Server Endpoints
- **Authorization Endpoint**: `GET /oauth2/authorize`
- **Token Endpoint**: `POST /oauth2/token`
- **Token Introspection**: `POST /oauth2/introspect`
- **Token Revocation**: `POST /oauth2/revoke`
- **JWK Set**: `GET /oauth2/jwks`
- **OpenID Connect**: `GET /.well-known/openid_configuration`

### Client Configuration
- **Client ID**: `college-client`
- **Client Secret**: `secret`
- **Redirect URIs**: 
  - `http://127.0.0.1:8080/login/oauth2/code/college-client`
  - `http://127.0.0.1:3000/callback`

## API Endpoints

### Public Endpoints
- `GET /api/test/public` - No authentication required

### Protected Endpoints
- `GET /api/test/authenticated` - Requires authentication
- `GET /api/test/admin` - Requires ADMIN role
- `GET /api/test/student` - Requires STUDENT role
- `GET /api/test/teacher` - Requires TEACHER role
- `GET /api/test/student-or-teacher` - Requires STUDENT or TEACHER role

### Authentication Endpoints
- `POST /api/auth/register` - Register new user
- `GET /api/auth/users` - Get all users
- `GET /api/auth/user/{username}` - Get user by username

## Testing the OAuth2 Flow

### 1. Authorization Code Flow

#### Step 1: Get Authorization Code
```
GET http://localhost:8080/oauth2/authorize?
    response_type=code&
    client_id=college-client&
    redirect_uri=http://127.0.0.1:8080/login/oauth2/code/college-client&
    scope=openid read write&
    state=12345
```

#### Step 2: Exchange Code for Token
```
POST http://localhost:8080/oauth2/token
Authorization: Basic Y29sbGVnZS1jbGllbnQ6c2VjcmV0
Content-Type: application/x-www-form-urlencoded

grant_type=authorization_code&
code={authorization_code}&
redirect_uri=http://127.0.0.1:8080/login/oauth2/code/college-client
```

#### Step 3: Use Access Token
```
GET http://localhost:8080/api/test/admin
Authorization: Bearer {access_token}
```

### 2. Client Credentials Flow
```
POST http://localhost:8080/oauth2/token
Authorization: Basic Y29sbGVnZS1jbGllbnQ6c2VjcmV0
Content-Type: application/x-www-form-urlencoded

grant_type=client_credentials&
scope=read write
```

## User Registration Example

```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "newstudent",
    "password": "password123",
    "email": "newstudent@college.com",
    "firstName": "New",
    "lastName": "Student",
    "role": "STUDENT"
  }'
```

## Database Schema

The application automatically creates the following tables:
- `users` - User accounts with roles
- `oauth2_authorization` - OAuth2 authorizations
- `oauth2_registered_client` - OAuth2 clients
- `oauth2_authorization_consent` - User consent records

## Security Features

- **Password Encryption**: BCrypt hashing
- **JWT Tokens**: RSA-2048 signed tokens
- **Role-based Access Control**: Method-level security
- **CORS Support**: Cross-origin requests enabled
- **Input Validation**: Request validation and sanitization

## Troubleshooting

### Common Issues

1. **Database Connection Error**
   - Verify MySQL is running
   - Check database credentials in `application.properties`

2. **OAuth2 Configuration Error**
   - Ensure all required beans are properly configured
   - Check Spring Security logs for detailed error messages

3. **Role-based Access Denied**
   - Verify user has the required role
   - Check if `@EnableMethodSecurity` is configured

### Logs
Enable debug logging in `application.properties`:
```properties
logging.level.org.springframework.security=DEBUG
logging.level.org.springframework.security.oauth2=DEBUG
```

## Next Steps

- Implement refresh token rotation
- Add user profile management
- Implement password reset functionality
- Add audit logging
- Implement rate limiting
- Add API documentation with Swagger

## Support

For issues or questions, check the Spring Security OAuth2 documentation or create an issue in the project repository. 