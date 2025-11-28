<div align="center">
<h1><strong>Session-based auth template 🍪</strong></h1>
<img width="2816" height="1536" alt="cookiesss" src="https://github.com/user-attachments/assets/82f9f9bd-1268-43a7-a26f-82ccc464620f" />
</div>

<div align="center">
</br>
Authentication template for Stateful Auth with Spring Boot 3 + Spring Security 6.
</br>
</br>
</div>
</br>


Tech Stack 🛠️
-----
</br>
<strong>Java 21</strong>
</br>
</br>
<strong>Spring Boot 3.4.X</strong>
</br>
</br>
<strong>Spring Security:</strong> Spring Security 6, J BCrypt Encryption
</br>
</br>
<strong>Database:</strong> H2
</br>
</br>
<strong>Lombok</strong> to reduce boilerplate code
</br>
</br>



Key Features 🛃
--------
</br>
*Stateful Authentication: `HttpSession` and Cookies.
</br>
</br>
*Cookie Security: `HttpOnly` prevent XSS attacks (JavaScript can not cookie).
</br>
</br>
*Security Configuration: Custom `SecurityFilterChain` protect private endpoints while allowing public access.
</br>
</br>


Tools & Technologies 💻
------------
</br>
<p align="center">
<a href="#"><img src="https://img.shields.io/badge/Spring%20Boot-6DB33F?logo=springboot&logoColor=fff&style=flat" alt="SpringBoot"></a>  
<a href="#"><img src="https://img.shields.io/badge/Apache%20Maven-C71A36?logo=apachemaven&logoColor=white" alt="Maven"></a>
<a href="#"><img src="https://img.shields.io/badge/macOS-000000?logo=apple&logoColor=F0F0F0" alt="macOS"></a>
<a href="#"><img src="https://img.shields.io/badge/Spotify-1ED760?logo=spotify&logoColor=white" alt="Spotify"></a> 
<a href="#"><img src="https://custom-icon-badges.demolab.com/badge/Visual%20Studio%20Code-0078d7.svg?logo=vsc&logoColor=white" alt="VSC"></a>
<a href="#"><img src="https://img.shields.io/badge/GitHub-181717?logo=github&logoColor=white" alt="GitHub"></a> 
</p>

Set up ✅
-----------

<strong>*Run the app</strong>
</br>
</br>
<strong>CMD:</strong></br>
mvn spring-boot:run
</br>
</br>
Setup: The application will create a default Admin user on startup because of the DataInitializer
</br>
    --> Username: admin
    </br>
    --> Password: password123


Navigate to:
</br>
--> http://localhost:8080/ + Check DevTools -> Application -> Cookies* (empty before auth). JSESSIONID cookie is created after login (HttpOnly).
</br>
</br>
