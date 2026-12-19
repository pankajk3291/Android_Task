# Nova Bank (demo)

A small retail banking app built for an Android coding assessment. It is **not** a real banking app.

## What it does

| Task | Implementation |
|---|---|
| Splash | Android 12 SplashScreen API (`core-splashscreen`), bank logo on a blue background, shown for ~1.5s on a fresh start |
| Login | Username and password fields, required-field validation, mock authentication, Show/Hide password |
| Home | Welcome message, name / username / email from `GET /users` (first user), three mock accounts, loading spinner, error message with retry, pull to refresh |
| Bottom navigation | Home, Payments (placeholder), Cards (placeholder), Profile. Selected tab is highlighted |
| Extras | Logout, mock session, retry on error, pull to refresh, dark mode, accessibility labels, one Compose UI test |

**Mock login:** `testuser` / `Password123`

## Architecture

Clean Architecture with MVVM, split into three layers inside one module:

```
ui/       Compose screens, ViewModels, navigation, theme      -> depends on domain
domain/   models, repository interfaces, use cases            -> plain Kotlin, no Android
data/     Retrofit API, JSON asset reader, repositories       -> implements domain interfaces
di/       Hilt modules (NetworkModule, DataModule) + IoDispatcher qualifier
```

Flow for the Home screen:

`HomeScreen` -> `CustomerViewModel` -> `GetCustomerSummaryUseCase` -> `CustomerRepository` -> (`UsersApi` + `accounts.json`)

- The ViewModel exposes one `StateFlow<CustomerUiState>` (`Loading`, `Success`, `Error`). The screens only draw the state.
- `CustomerViewModel` is created once in `MainScreen` and shared by the Home and Profile tabs. Switching tabs therefore does not recreate the screen data or call the API again.
- Tab navigation uses `saveState` / `restoreState` / `launchSingleTop` so each tab keeps its state.
- The repository turns library exceptions (`IOException`, `HttpException`) into our own `AppException`, so the UI layer does not depend on Retrofit.

## Mock account data

JSONPlaceholder has no bank data, so the accounts live in `app/src/main/assets/accounts.json`. `AssetAccountsDataSource` reads and parses it with Gson. Only the last 4 digits are stored, and the app builds the masked number (`**** 1234`) itself.

## Libraries and why

| Library | Reason |
|---|---|
| Jetpack Compose + Material 3 | Modern UI toolkit, less code than XML |
| Navigation Compose | Standard navigation, supports the bottom bar state saving |
| Hilt | Dependency injection: removes manual object creation, makes classes easy to test, and gives ViewModels their dependencies via `@HiltViewModel` |
| Retrofit + Gson | Simple and well known way to call a REST API |
| Kotlin Coroutines + StateFlow | Async work and observable UI state |
| core-splashscreen | Official splash screen API, works on all supported versions |
| JUnit, MockK, coroutines-test | Unit testing |

## Dependency injection (Hilt)

- `NovaBankApp` is annotated with `@HiltAndroidApp` and `MainActivity` with `@AndroidEntryPoint`.
- Classes we own use constructor injection (`@Inject constructor`): use cases, repositories, data sources, ViewModels (`@HiltViewModel`).
- `DataModule` uses `@Binds` to connect interfaces to implementations (e.g. `CustomerRepository` -> `CustomerRepositoryImpl`). The domain and ViewModels only know the interfaces.
- `NetworkModule` uses `@Provides` for things we cannot annotate: `Retrofit`, `UsersApi` and the IO dispatcher (`@IoDispatcher` qualifier).
- Screens get ViewModels with `hiltViewModel()` (from `hilt-navigation-compose`), scoped to the navigation back stack entry.
- Because everything uses constructor injection, unit tests simply create the classes with fakes or mocks. No Hilt is needed in the unit tests.
- KSP is used as the annotation processor for Hilt (faster than kapt).

## Build and run

1. Open the `NovaBankDemo` folder in Android Studio (latest stable).
2. Let Gradle sync (needs internet, JDK 17 is bundled with Android Studio).
3. Run the `app` configuration on an emulator or device (Android 8.0 / API 26 or higher).
4. Log in with `testuser` / `Password123`.

Run tests:

- Unit tests: `./gradlew testDebugUnitTest` (or right click `app/src/test` -> Run)
- UI test (needs a device or emulator): `./gradlew connectedDebugAndroidTest`

## Tests

- `LoginUseCaseTest` – valid login, wrong password, empty fields, blank username
- `CustomerRepositoryImplTest` – mocked API (MockK): success, no connection, server error, empty response
- `CustomerViewModelTest` – success state, error then retry, logout clears the session
- `LoginScreenTest` (androidTest) – validation messages are shown, button click works

## Known limitations

- Login is a mock. The only thing saved is a "logged in" flag, never the password.
- Needs internet for the customer details. There is no offline cache.
- Payments and Cards are placeholders. Account details screen is not implemented.
- Only the first user from the API is used as the customer.
- Single module for simplicity. A larger app could split data / domain / ui into modules.
