# vocabulary-api

- JWT authentication
- Two question types: multiple choice and fill-in-the-blank
- Basic spaced repetition: a correct answer brings the word back after 2 days, then 14 days, and the 3rd one marks it as learned. A wrong answer brings it back the next day.
- Admins can manage words, meanings, example sentences and word relations
   
Built with Java 21, Spring Boot, PostgreSQL, RabbitMQ, Prometheus, Grafana, Swagger and Docker. I mostly added RabbitMQ to experiment with it. Right now it just queues a message on user registration and logs it.


## Notes
- Requires Java 21 and Docker.
- Requires `DB_PASSWORD` and `JWT_SECRET` as environment variables.
- Swagger UI: http://localhost:8080/swagger-ui.html
- New accounts are created with the `USER` role by default. To test admin endpoints, update the role directly in the database:

```sql
UPDATE users SET role = 'ADMIN' WHERE email = 'mail@example.com';
```


