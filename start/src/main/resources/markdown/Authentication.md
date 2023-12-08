# AuthenticationRestController

`AuthenticationRestController` is a REST controller that handles user authentication requests.

## Class Definition

```java
@RestController
public class AuthenticationRestController {
  private final TokenProvider tokenProvider;
  private final AuthenticationManagerBuilder authenticationManagerBuilder;
  @Resource
  RedisCacheUtil redisCacheUtil;
  ...
}
```

## Member Variables

- `TokenProvider tokenProvider`: A component used to generate and validate JWT tokens.
- `AuthenticationManagerBuilder authenticationManagerBuilder`: Spring Security's authentication
  manager builder, used to build an authentication manager.
- `RedisCacheUtil redisCacheUtil`: A utility class for operating Redis cache.

## Methods

### authorize

```java
@ApiVersion("1")
@PostMapping("/authenticate")
public ResponseEntity<Response> authorize(@RequestBody LoginDto postAuthenticationRequest) {
  ...
}
```

This method is used to handle authentication requests. It accepts a `LoginDto` object, which
contains the user's username and password. Then, it uses `AuthenticationManagerBuilder` to attempt
authentication. If authentication is successful, it will create a JWT token and add it to the
response header. If authentication fails, it will return a response containing an error message.

During the authentication process, it also handles various possible `AuthenticationException`s,
including `UsernameNotFoundException`, `BadCredentialsException`, `LockedException`,
and `DisabledException`.

In addition, if authentication is successful, it will also store the user's username in the Redis
cache.

## Annotations Used

- `@RestController`: Indicates that this is a REST controller class, all method return values will
  be directly written into the HTTP response body.
- `@ApiVersion("1")`: Indicates that the API version corresponding to this method is 1.
- `@PostMapping("/authenticate")`: Indicates that this method handles POST requests, with the path "
  /authenticate".
- `@Resource`: Used to inject the `RedisCacheUtil` instance.