# CustomerController

`CustomerController` is a Spring Boot REST controller that handles all requests related to customers. Customers are people who take loans from the MFI. Customers are grouped, and groups are assigned to loan officers.

## Endpoints

### POST /customer

This endpoint is used to save new customer information. It accepts a `CustomerAddCmd` object as the request body, which contains the details of the customer. It returns a `SingleResponse<Result>` object, which contains the result of the operation.

### GET /customer

This endpoint is used to get a paginated list of customers. It accepts a `CustomerListQry` object, which contains pagination and query parameters. It returns a `PageResponse<CustomerDTO>` object, which contains a paginated list of customers.

### GET /customer/{id}

This endpoint is used to get the details of a specific customer. It accepts a path parameter `id`, which is the ID of the customer to be queried. It returns a `SingleResponse<CustomerDetailDTO>` object, which contains the details of the customer.

### GET /customer/export

This endpoint is used to export customer information. It accepts a `CustomerListQry` object, which contains pagination and query parameters. It does not return anything, but exports the customer information as an Excel file.