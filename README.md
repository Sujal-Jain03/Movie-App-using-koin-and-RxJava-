# Movie App (Koin + RxJava)

An Android app that browses popular movies and TV shows, with a details screen
for each title. Built with Jetpack Compose, Koin for dependency injection, and
RxJava for the network layer.

## Features

- Popular movies list
- Popular TV shows list
- Details screen for a selected movie or TV show
- Loading shimmer/placeholder states while content loads

## Tech stack

- Kotlin, Jetpack Compose (Material 3), Navigation Compose
- Koin 4.1 — dependency injection
- Retrofit + RxJava 3 / RxKotlin — networking (`Single` for list calls,
  coroutines for details)
- Coil and Glide — image loading
- Accompanist Placeholder, Facebook Shimmer — loading states
- Min SDK 29, target SDK 36

## Project structure

```
app/src/main/java/com/example/movieapplicationusingkoinandrxjava/
├── MainActivity.kt        # Entry point, hosts the Compose navigation graph
├── WatchApplication.kt    # Application class (Koin setup)
├── data/
│   ├── api/               # Retrofit API interface (movies, TV, details)
│   ├── mapper/            # DTO → domain mappers
│   ├── model/             # API response models
│   └── repository/        # Repository implementations
├── di/                    # Koin modules
├── domain/                # Domain layer (models, use cases)
├── presentation/
│   ├── home/              # Home screen (popular movies / TV)
│   ├── details/           # Details screen
│   ├── navigation/        # Navigation graph
│   └── theme/             # Material 3 theme
└── utilis/                # Helpers
```

## How to build and run

1. Open the project in Android Studio.
2. Let Gradle sync, then run the `app` configuration on an emulator or a
   physical device (Android 10 / API 29 or higher).
3. The app needs an internet connection to fetch content from the API.

## Notes

- A learning project built to practise Koin dependency injection, RxJava with
  Retrofit, and clean architecture in a Compose app.
