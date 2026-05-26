# 🔐 Spring Boot JWT Authentication — Complete Implementation

> A production-ready JWT (JSON Web Token) authentication system built with **Spring Boot 3**, **Spring Security**, and **BCrypt** — covering stateless auth, role-based access, and token-based API security.

---

## 📁 Project Structure

### Initial Structure
![Initial Project Structure](ss1_project_structure.png)

### Final Structure (with Security layer added)
![Final Project Structure](ss10_final_project_structure.png)

```
com.jwt.example.jwtExample
├── Config
│   ├── AppConfig.java          # User details, password encoder, auth manager
│   └── SecurityConfig.java     # Security filter chain configuration
├── Controllers
│   ├── AuthController.java     # Login endpoint → returns JWT token
│   └── HomeController.java     # Protected endpoints (users, logged-in user)
├── Entity
│   ├── JWTRequest.java         # Login request payload (email + password)
│   ├── JWTResponse.java        # Login response payload (token + username)
│   └── User.java               # User entity
├── Security
│   ├── JwtAuthenticationEntryPoint.java   # Handles unauthorized access
│   ├── JwtAuthenticationFilter.java       # Intercepts & validates JWT on each request
│   └── JwtHelper.java                     # Token generation & validation utilities
└── Service
    └── Userservice.java        # Business logic for user data
```

---

## 🔄 Complete Security Flow

![Security Flow](ss4_security_flow.png)

```
Client Request
     ↓
JWT Token (in Authorization header)
     ↓
Security Filter Chain
     ↓
JwtAuthenticationFilter   ← validates token, sets SecurityContext
     ↓
Authentication
     ↓
Authorization (role check)
     ↓
Controller → Response
```

---

## ⚙️ Core Configuration — `AppConfig.java`

![AppConfig.java](ss2_appconfig.png)

```java
@Configuration
public class AppConfig {

    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails user = User.builder()
            .username("amit")
            .password(passwordEncoder().encode("amit"))
            .roles("Admin").build();

        UserDetails user1 = User.builder()
            .username("kumar")
            .password(passwordEncoder().encode("kumar"))
            .roles("manager").build();

        return new InMemoryUserDetailsManager(user1, user);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(
        AuthenticationConfiguration builder) throws Exception {
        return builder.getAuthenticationManager();
    }
}
```

**Key points:**
- Passwords are hashed using **BCrypt** — never stored in plain text
- Two in-memory users: `amit` (Admin) and `kumar` (manager)
- `AuthenticationManager` bean is exposed for use in `AuthController`

---

## 🛡️ Protected Endpoints — `HomeController.java`

![HomeController.java](ss3_homecontroller.png)

```java
@RestController
@RequestMapping("/home")
public class HomeController {

    @Autowired
    private Userservice userservice;

    @GetMapping("/user")
    public List<User> getUser() {
        System.out.println("getting users");
        return userservice.getStore();
    }

    @GetMapping("/loggedInuser")
    public String getLoggedInUser(Principal principal) {
        // Returns the currently authenticated user's name
        return principal.getName();
    }
}
```

---

## 🧪 API Testing (Postman)

### 1. Login to get JWT Token — `POST /auth/login`

![Login - Get JWT Token](ss5_login_postman.png)

| Field | Value |
|-------|-------|
| Method | `POST` |
| URL | `http://localhost:8080/auth/login` |
| Body | `{"email":"amit","password":"amit"}` |

**Response:** JWT token returned on `200 OK`

---

### 2. Access Protected Route — Without Token ❌

![401 Unauthorized - No Token](ss6_401_unauthorized.png)

| Field | Value |
|-------|-------|
| Method | `GET` |
| URL | `http://localhost:8080/home/user` |
| Auth | None |

**Response:** `401 Unauthorized`
```
Access Denied !! Full authentication is required to access this resource
```

---

### 3. Access Protected Route — With JWT Token ✅

![200 OK - With Bearer Token](ss7_200_with_token.png)

| Field | Value |
|-------|-------|
| Method | `GET` |
| URL | `http://localhost:8080/home/user` |
| Header | `Authorization: Bearer eyJhbGci...` |

**Response:** `200 OK` — returns list of users
```json
[
  { "userId": "aa10634a-...", "Name": "Amit",  "Email": "amit@gmailcom" },
  { "userId": "2f51435a-...", "Name": "Kumar", "Email": "Kumar@gmailcom" },
  { "userId": "a1c36290-...", "Name": "singh", "Email": "singh@gmailcom" }
]
```

---

### 4. Basic Auth — `/home/loggedInuser` ✅

![Basic Auth - loggedInuser](ss8_basic_auth_loggedinuser.png)

Using Basic Auth with `amit` / `amit` → returns `"amit"` (200 OK)

---

### 5. Basic Auth — `/home/user` ✅

![Basic Auth - user list](ss9_basic_auth_user.png)

Basic Auth also works on the `/home/user` endpoint — returns full user list with `200 OK`.

---

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Spring Boot 3 | Application framework |
| Spring Security | Authentication & authorization |
| JJWT (io.jsonwebtoken) | JWT token generation/validation |
| BCryptPasswordEncoder | Secure password hashing |
| InMemoryUserDetailsManager | User store (for demo) |
| Postman | API testing |

---

## 🚀 Getting Started

```bash
# Clone the repository
git clone https://github.com/your-username/jwt-spring-boot-example

# Run the application
./mvnw spring-boot:run

# App starts on
http://localhost:8080
```

---

## 📌 Key Concepts

- **Stateless Auth**: No session stored on server; token carries all identity info
- **JWT Filter**: Runs before every request — extracts & validates token, sets `SecurityContextHolder`
- **Principal**: Spring injects the authenticated user directly into controller methods
- **BCrypt**: One-way hashing ensures passwords are never recoverable even if DB is compromised

---

## 📄 License

MIT License — free to use, modify, and distribute.

---

*Built with ❤️ using Spring Boot + Spring Security*
