# API Testing Artifacts

## Postman collection — Restful Booker API
`postman/RestfulBooker_QA.postman_collection.json`

A practice CRUD + authentication collection covering:

1. **Health check** — `GET /ping`
2. **Create auth token** — `POST /auth` (stores `token` collection variable)
3. **Create booking** — `POST /booking` (stores `bookingId`)
4. **Get booking** — `GET /booking/{{bookingId}}`
5. **Update booking** — `PUT /booking/{{bookingId}}` with auth cookie
6. **Delete booking** — `DELETE /booking/{{bookingId}}`
7. **Verify deletion** — `GET /booking/{{bookingId}}` expects 404

### How to run
1. Import the collection into Postman.
2. Confirm the collection variable `baseUrl` = `https://restful-booker.herokuapp.com`.
3. Run the collection in order with **Collection Runner**.

### What the tests verify
- HTTP status codes
- JSON response fields and data types
- Auth token extraction and reuse
- CRUD lifecycle and 404 after deletion

> Built as a practice portfolio project using the public Restful Booker demo API.
