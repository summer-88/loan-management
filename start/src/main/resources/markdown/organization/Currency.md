# CurrencyController Class

The `CurrencyController` class is a part of the `com.lipalater.loan.web.organization` package in a
Java Spring Boot application. This class is responsible for handling HTTP requests related to
currency configurations in the application.

## Endpoints

The class provides two main endpoints:

1. `GET /currencies`: This endpoint is used to retrieve the list of currencies that are permitted
   for use in the application. It also returns the list of currencies that are not selected but are
   available for selection. The method associated with this endpoint is `getCurrencies()`, which
   uses the `CurrencyService` to fetch the data.

2. `PUT /currencies`: This endpoint is used to update the list of currencies that are permitted for
   use in the application. The method associated with this endpoint
   is `updateCurrencies(PutCurrenciesRequest putCurrenciesRequest)`, which takes
   a `PutCurrenciesRequest` object as input and uses the `CurrencyService` to update the data.

## Dependencies

The `CurrencyController` class depends on the `CurrencyService` class to perform its operations.
The `CurrencyService` is injected into the `CurrencyController` class via constructor injection,
which is a form of Dependency Injection.

## Annotations

The class uses several annotations to define its behavior:

- `@RestController`: This annotation is used to mark the class as a controller in a Spring Boot
  application.
- `@RequiredArgsConstructor`: This annotation is used to automatically generate a constructor with
  required arguments, which in this case is `CurrencyService`.
- `@ApiVersion("1")`: This annotation is used to specify the API version.
- `@RequestMapping(value = "/currencies")`: This annotation is used to map HTTP requests to the
  class with a specific URI.

## Swagger Documentation

The class uses Swagger annotations to document its API endpoints. The `@Operation` annotation is
used to describe the purpose of each endpoint, and the `@ApiResponse` annotation is used to describe
the possible responses from each endpoint.