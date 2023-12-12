# FundController

`FundController` is a REST controller that handles requests related to funds.

## Class Definition

`FundController` is a public class that uses the following
annotations: `@Tag`, `@RestController`, `@RequiredArgsConstructor`, `@ApiVersion("1")`, `@RequestMapping(value = "/funds")`.

## Member Variables

- `FundService fundService`: A service for handling operations related to funds.

## Methods

### retrieveFunds

This method is used to retrieve a list of funds.

### retrieveFund

This method is used to retrieve detailed information about a specific fund. It accepts an id as a
parameter.

### createFund

This method is used to create a new fund. It accepts a `PostFundRequest` object, which contains
detailed information about the new fund.

### updateFund

This method is used to update detailed information about a specific fund. It accepts an id and
a `PutFundRequest` object as parameters. The `PutFundRequest` object contains the new details of the
fund.

## Annotations Used

- `@Tag`: Used to describe the functionality of the controller.
- `@RestController`: Indicates that this is a REST controller class, and all method return values
  will be written directly into the HTTP response body.
- `@RequiredArgsConstructor`: A Lombok annotation that generates a constructor with all final and
  @NonNull properties.
- `@ApiVersion("1")`: Indicates that the API version of this controller is 1.
- `@RequestMapping(value = "/funds")`: Indicates that this controller handles requests at the "
  /funds" path.
- `@Operation`: Used to describe the functionality of a method.
- `@ApiResponse`: Used to describe the possible responses of a method.
- `@GetMapping`, `@PostMapping`, `@PutMapping`: Indicates the HTTP request type and path that the
  method handles.
- `@RequestBody`: Indicates that the method parameter should be obtained from the request body.
- `@PathVariable`: Indicates that the method parameter should be obtained from the URL path.