
---

## 🌐 URLs

| Feature | URL |
|--------|-----|
| Frontend UI | http://localhost:8081 |
| REST API | http://localhost:8081/api/customers |
| H2 Console | http://localhost:8081/h2-console |

**H2 Credentials**  
- JDBC URL: `jdbc:h2:file:./data/customerdb`  
- User: `sa`  
- Password: *(empty)*  

---

## 🛠 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/customers` | Get all customers |
| POST | `/api/customers` | Create new customer |
| PUT | `/api/customers/{id}` | Update customer |
| DELETE | `/api/customers/{id}` | Delete customer |
---
## 🧭 Folder-by-Folder Explanation
src/main/java  
  ├── controller → REST endpoints  
  ├── service → business logic  
  ├── repository → JPA interfaces  
  ├── entity → database models  
  └── DemoApplication.java → Spring Boot entry point  

src/main/resources  
  ├── application.properties → configuration  
  └── static → frontend files (index.html, script.js, styles.css)  

src/test → unit tests  

---

## 🧩 Roadmap

- [ ] Add validation  
- [ ] Add pagination  
- [ ] Add search/filter  
- [ ] Add Swagger/OpenAPI  
- [ ] Add Dockerfile  
- [ ] Add authentication (Spring Security)  

---

## 🤝 Contributing

Contributions are welcome!

1. Fork the repo  
2. Create a feature branch  
3. Commit your changes  
4. Push the branch  
5. Open a Pull Request  

See **CONTRIBUTING.md** for full details.

---

## 📜 License

This project is licensed under the **MIT License**.  
See the `LICENSE` file for details.

---

## 🏆 Author

Built with ❤️ by **Markson**.

