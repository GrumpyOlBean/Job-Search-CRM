# ANNOTATIONS

Annotations on classes describe what the class IS. Annotations on methods describe what the method DOES or when it should run.

## @Entity
- class annotation
- package. represents a database table
- Java class Company = Database table Company

- maps fields: Company.java	|	SQL company table
-- id				|	id
-- name				|	name
-- website			|	website


## @GeneratedValue
- method annotation
- The database generates this value
we would not send a generated value. the database auto creates it. like a unique id


## @Service
- class annotation
- This class contains business logic
- import org.springframework.stereotype.Service;
- Services answer: "What should happen"
- Service = employee who knows the business rules. The employee asks:
-- Does this company already exist?
-- Is the website valid?
-- Should we create a follow-up task?
-- Should we notify the user?
| Method         | Purpose                   | SQL equivalent    |
| -------------- | ------------------------- | ----------------- |
| `save()`       | Insert or update a record | INSERT / UPDATE   |
| `findAll()`    | Get all records           | SELECT *          |
| `findById()`   | Get one record by ID      | SELECT WHERE id=? |
| `existsById()` | Check if something exists | SELECT COUNT      |
| `deleteById()` | Delete a record           | DELETE WHERE id=? |
| `count()`      | Count records             | SELECT COUNT(*)   |



## @RestController
- class annotation
- This class receives HTTP requests and returns data. Handles web requests.
- 2 things combined:

- @Controller
- This handles web requests

- @ResponseBody
- Return the data directly as JSON


## @RequestMapping("/api/companies")
- class annotation and method annotation
- Set the base URL for this controller.
- This means every method starts with: /api/companies

- @GetMapping("/{id}") ->  Company getCompany(@PathVariable Long id)
-- method annotation
-- curl http://localhost:8080/api/companies

- @PostMapping ->  Company createCompany()
-- method annotation
-- curl -X POST http://localhost:8080/api/companies \
    -H "Content-Type: application/json" \
    -d '{"name":"Google","website":"www.google.com"}'

- @PutMapping ->  putCompanyData(@RequestBody Company companyData)
-- method annotation
-- curl -X PUT http://localhost:8080/api/companies/update \
    -H "Content-Type: application/json" \
    -d '{"name":"Google","website":"www.google.com"}'

- @PutMapping
-- method annotation

- @DeleteMapping
-- method annotation


## @Repository
- class annotation


## @Autowired


## @Transactional
- method annotation
- Everything inside this method should succeed together or fail together.

# @RestControllerAdvice
- Watch all controllers in this application.
- global version of @Controller or @RestControler
- tells spring this class has logic that applied to ALL controllers
- **@ExceptionHandler(CompanyNotFoundException.class)**
-- If any controller throws CompanyNotFoundException, run this method.

