# CleanArchitectureWithMVVm

A small Android app that loads a list of users from a REST API, built to show **Clean Architecture with MVVM** in the simplest working form.

## Why this project matters

Clean Architecture is how larger Android apps stay maintainable. It splits the code into layers so that business rules do not depend on the UI, the network or any framework. This repo is a compact reference: every layer is a few small files, and the whole flow can be read in minutes.

## Architecture

```text
Presentation  ->  Domain  <-  Data
```

The domain layer sits in the middle and depends on nothing else. The presentation and data layers depend on it.

```text
MainActivity
  -> UserViewModel
    -> UserUseCase                (domain)
      -> UserRepository           (domain interface)
        <- UserRepositoryImpl     (data)
          -> UserRemoteDataSource (data interface)
            <- UserRemoteDataSourceImpl
              -> ApiService (Retrofit)  ->  mock users API
```

| Layer | Package | Responsibility |
| --- | --- | --- |
| Presentation | `app/activities`, `app/viewmodels` | `MainActivity` shows the users. `UserViewModel` exposes them as `LiveData`. `UserViewModelFactory` is the composition root that builds the object graph. |
| Domain | `domain/models`, `domain/usecases`, `domain/repos` | The `User` model, the `UserUseCase` and the `UserRepository` interface. Pure Kotlin, with no Android or network classes. |
| Data | `data` | `UserRepositoryImpl` and `UserRemoteDataSource` (with its Retrofit-backed implementation). |
| Network | `network` | The Retrofit `ApiService` and its builder. |

### Key idea: dependency inversion

The domain layer defines the `UserRepository` interface and the data layer implements it. The dependency arrow points toward the domain, so the data source can change (REST, database, fake) without touching business logic or UI.

## Testing

`UserUseCaseTest` tests the use case and repository with a **fake data source**. It needs no emulator, no network and no Android framework, which is the practical payoff of the layering.

```bash
./gradlew :app:testDebugUnitTest
```

## Tech stack

- Kotlin, Coroutines
- AndroidX ViewModel and LiveData
- Retrofit 2 + Gson
- JUnit

Min SDK 24, target SDK 33, compile SDK 34.

## Run

Open the project in Android Studio and run the `app` configuration on an emulator or device. The app needs internet access to reach the sample API.

## Possible next steps

- Add loading and error states.
- Replace manual wiring in `UserViewModelFactory` with Hilt.
- Add a local Room data source and cache users offline.
- Show the list in a `RecyclerView` or Jetpack Compose.

See [FinanceTracker](https://github.com/RRJ265/FinanceTracker) for a larger project with the same layering, using Compose, Room, DataStore and Hilt.

