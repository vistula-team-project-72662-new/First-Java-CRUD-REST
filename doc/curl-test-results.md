# cURL API Test Results

Tested against the running application at `http://localhost:8080` on 2026-12-06.
All requests below were sent with `curl.exe`. The temporary customer used for POST, PUT, and DELETE was created with ID `3` and deleted after the test.
The response blocks show the status and relevant body; volatile `Date` headers and generated error timestamps are omitted.

## Screenshots

![Customer application running locally](screenshots/01-app-running.jpg)

![Swagger UI and available endpoints](screenshots/02-swagger-ui.jpg)

![GET /api/info response](screenshots/03-info-endpoint.png)

![GET /api/customers response](screenshots/04-get-all-customers.png)

![Customer name filter response](screenshots/05-filter-customers.png)

![404 response for a missing customer](screenshots/06-not-found-error.png)

![Successful POST, PUT, and DELETE responses](screenshots/07-write-requests.png)

The GET, filter, info, and 404 screenshots show live local application pages. The write-response screenshot is a Swagger UI post request to create customer.

## GET all customers

Request:

```powershell
curl.exe -i http://localhost:8080/api/customers
```

Response:

```http
HTTP/1.1 200
Content-Type: application/json

[{"id":1,"firstName":"John","lastName":"Smith","email":"john.smith@example.com"},{"id":2,"firstName":"Anna","lastName":"Brown","email":"anna.brown@example.com"}]
```

## GET a customer by ID

Request:

```powershell
curl.exe -i http://localhost:8080/api/customers/1
```

Response:

```http
HTTP/1.1 200
Content-Type: application/json

{"id":1,"firstName":"John","lastName":"Smith","email":"john.smith@example.com"}
```

## POST a customer

Request:

```powershell
curl.exe -i -X POST -H "Content-Type: application/json" --data-raw '{"firstName":"CurlCheck","lastName":"Original","email":"curl.check@example.com"}' http://localhost:8080/api/customers
```

Response:

```http
HTTP/1.1 201
Content-Type: application/json

{"id":3,"firstName":"CurlCheck","lastName":"Original","email":"curl.check@example.com"}
```

## PUT a customer

Request:

```powershell
curl.exe -i -X PUT -H "Content-Type: application/json" --data-raw '{"firstName":"CurlCheck","lastName":"Updated","email":"curl.updated@example.com"}' http://localhost:8080/api/customers/3
```

Response:

```http
HTTP/1.1 200
Content-Type: application/json

{"id":3,"firstName":"CurlCheck","lastName":"Updated","email":"curl.updated@example.com"}
```

## DELETE a customer

Request:

```powershell
curl.exe -i -X DELETE http://localhost:8080/api/customers/3
```

Response:

```http
HTTP/1.1 204
```

## Filter customers by name

Request:

```powershell
curl.exe -i "http://localhost:8080/api/customers?name=John"
```

Response:

```http
HTTP/1.1 200
Content-Type: application/json

[{"id":1,"firstName":"John","lastName":"Smith","email":"john.smith@example.com"}]
```

## Error: customer not found

Request:

```powershell
curl.exe -i http://localhost:8080/api/customers/999999
```

Response:

```http
HTTP/1.1 404
Content-Type: application/json

{"status":404,"error":"Not Found","path":"/api/customers/999999"}
```

## Error: invalid email

Request:

```powershell
curl.exe -i -X POST -H "Content-Type: application/json" --data-raw '{"firstName":"Bad","lastName":"Request","email":"not-an-email"}' http://localhost:8080/api/customers
```

Response:

```http
HTTP/1.1 400
Content-Type: application/json

{"status":400,"error":"Bad Request","path":"/api/customers"}
```

## GET application information

Request:

```powershell
curl.exe -i http://localhost:8080/api/info
```

Response:

```http
HTTP/1.1 200
Content-Type: application/json

{"studentId":72662,"version":"1.0.0","applicationName":"First Java CRUD REST"}
```
