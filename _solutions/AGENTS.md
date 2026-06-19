# AGENTS.md — Coding Standards for Timesheet Sandbox
# AI assistants MUST follow ALL rules in this file before generating any code.

## Rule 1 — Constructor Injection Only (@RequiredArgsConstructor)
- NEVER use `@Autowired` field injection.
- ALL dependencies must be declared as `private final` fields.
- Use Lombok `@RequiredArgsConstructor` on the class.
- Example of CORRECT pattern:
  ```java
  @Service
  @RequiredArgsConstructor
  public class SomeService {
      private final SomeRepository repo;
  }
  ```

## Rule 2 — Standard API Response Wrapper (ApiResponse<T>)
- ALL controller endpoints MUST return `ResponseEntity<ApiResponse<T>>`.
- NEVER return a raw entity or DTO directly from a controller.
- Use the static factory methods: `ApiResponse.success(data)` and `ApiResponse.error(message)`.
- Success responses: HTTP 200 or 201. Error responses: use appropriate 4xx/5xx codes.

## Rule 3 — SLF4J Logging Only (@Slf4j)
- NEVER use `System.out.println` or `System.err.println` anywhere in the codebase.
- ALL classes that produce log output MUST be annotated with Lombok `@Slf4j`.
- Log levels: INFO for normal operations, WARN for business rule violations, ERROR for exceptions.
- NEVER log PII (email addresses, employee names) in log messages.
- Log only non-sensitive identifiers such as entity IDs.

## Rule 4 — Business Exceptions (AppBusinessException hierarchy)
- ALL business rule violations must throw a subclass of `RuntimeException`.
- Specific exceptions: `ResourceNotFoundException` (404), `OvertimeLimitException` (422),
  `InvalidStateException` (409).
- Exceptions are caught globally by `GlobalExceptionHandler` (@RestControllerAdvice).
- NEVER catch exceptions silently or swallow them with empty catch blocks.

## Rule 5 — Jakarta Validation
- ALL request DTOs MUST use Jakarta Validation annotations (`@NotNull`, `@NotBlank`).
- When validating `Double` fields (like `hoursWorked`), you MUST use `@DecimalMin` and `@DecimalMax` because the standard `@Min` and `@Max` annotations do not support floating-point numbers.
- Ensure `@Valid` is used in controller method signatures.

## Rule 6 — Frontend Date Serialization
- When sending dates to the backend from an `<input type="date">` in AngularJS, ALWAYS use `$filter('date')(dateValue, 'yyyy-MM-dd')` to format it as a local `YYYY-MM-DD` string before attaching it to the JSON payload.
- NEVER send the raw `Date` object, as JavaScript's native UTC serialization (`.toISOString()`) causes off-by-one-day bugs in the backend due to local timezone offsets.
