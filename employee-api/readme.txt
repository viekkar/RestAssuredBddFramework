✅ 2. Sample Postman Requests
🔹 Get All Employees
Method: GET

URL: http://localhost:8080/api/employees

🔹 Get Employee by ID
Method: GET

URL: http://localhost:8080/api/employees/1

🔹 Add New Employee
Method: POST

URL: http://localhost:8080/api/employees

Body: raw → JSON

json
Copy
Edit
{
  "firstName": "Vishnu",
  "lastName": "Ekkar",
  "email": "vishnu@example.com",
  "department": "QA",
  "salary": 55000
}
🔹 Delete an Employee
Method: DELETE

URL: http://localhost:8080/api/employees/1

