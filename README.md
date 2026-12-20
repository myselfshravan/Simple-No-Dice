# Simple No Dice

**One tap. One roll. Zero clutter.** A featherweight Android dice roller: the whole screen is the die, every face is equally likely, and the app is smaller than most photos.

[![CI](https://github.com/myselfshravan/Simple-No-Dice/actions/workflows/ci.yml/badge.svg)](https://github.com/myselfshravan/Simple-No-Dice/actions/workflows/ci.yml)
![Android](https://img.shields.io/badge/Android-5.0%2B-3DDC84?logo=android)
![License: MIT](https://img.shields.io/badge/License-MIT-blue.svg)

<img src="https://user-images.githubusercontent.com/71520844/138956091-b195b6b5-9799-4e41-9dda-c81974e12a7c.png" alt="Simple No Dice screenshot" width="300" />

## What it does

- **Tap the die to roll.** A fresh value from 1 to 6 appears instantly with crisp face artwork.
- **Provably fair.** Rolls come from a uniform `Random.nextInt(6) + 1`, and a unit test rolls 60,000 times to check every face lands within 5% of its fair share.
- **Accessible.** After each roll the die announces "Dice shows 4" to TalkBack.
- **Runs almost everywhere.** Android 5.0 (API 21) and up, no permissions, no ads, no network.

Perfect for board games, Ludo nights, and settling who pays for chai.

## Get it

- **Download the APK:** [Simple_No_Dice.apk](https://www.mediafire.com/file/4bquuvmd9b7idp9/Simple_No_Dice.apk/file)
- **Or grab a fresh build** from the latest [CI run](https://github.com/myselfshravan/Simple-No-Dice/actions/workflows/ci.yml) (artifact `simple-no-dice-debug-apk`).

## How it works

```mermaid
flowchart LR
    T[Tap on die] --> M[MainActivity]
    M -->|roll| D[DiceRoller<br/>nextInt 6 + 1]
    D -->|value 1-6| M
    M -->|drawableFor value| I[ImageView shows face]
    M -->|contentDescription| A[TalkBack: Dice shows N]
```

`DiceRoller` holds the logic and is pure Java, so it is unit-tested on the JVM with a seeded `Random`. `MainActivity` only wires the tap to the roller and the result to the screen.

## Build from source

Requires JDK 11 and the Android SDK (Android Studio bundles both).

```bash
git clone https://github.com/myselfshravan/Simple-No-Dice.git
cd Simple-No-Dice
./gradlew testDebugUnitTest      # run the dice tests
./gradlew assembleDebug          # APK at app/build/outputs/apk/debug/
./gradlew installDebug           # install on a connected device or emulator
```

## Tech stack

Java, AndroidX AppCompat, ConstraintLayout, Material Components, JUnit 4, Gradle 7, GitHub Actions.

## License

[MIT](LICENSE) © 2021 Shravan Revanna

## Contact

[LinkedIn](https://linkedin.com/in/shravanrevanna) · [X / Twitter](https://twitter.com/myselfshravan) · [Stack Overflow](https://stackoverflow.com/users/17003616/shravan) · [Instagram](https://instagram.com/shravan_revanna)
