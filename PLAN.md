# Migration plan: OldClient -> Client

## API mapping

| Old (com.sandbox.legacy)                     | New (com.sandbox.api)                                              |
|----------------------------------------------|--------------------------------------------------------------------|
| `OldClient c = new OldClient(); c.connect(h)` | `Client c = Client.open(ClientConfig.builder().host(h).build())` |
| `String r = c.send(s)`                        | `Response r = c.send(Message.of(s))`; use `r.body()` / `r.ok()`  |
| `r.startsWith("OK:")`                         | `r.ok()`                                                           |
| `c.close()`                                   | `c.close()` (Client is AutoCloseable)                              |
| `connect(null or blank)` throws `IllegalArgumentException("host required")` | `ClientConfig.Builder.build()` throws the same exception |

Constructor change: `OrderService(OldClient client, String host)` becomes
`OrderService(Client client)`. The caller opens the client.

## Class order

1. NotificationSender
2. PriceFeed
3. ReportExporter
4. OrderService
5. HealthChecker

For each class: first write characterization tests against the OLD API that pin its current
behaviour, get them reviewed and locked, then migrate the class.

## Out of scope

Everything not listed above, including `PriceFormatter`. If you see a problem outside the
plan, report it as a finding. Never edit it.

## Done criteria (per class)

- The project compiles.
- The class no longer imports `com.sandbox.legacy.OldClient`.
- Baseline tests pass unchanged, except call-site edits that follow the API mapping above.
- The test count is not lower than at baseline.
- Only the class and its own test file change.
- `pom.xml` is never touched.
