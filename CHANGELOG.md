# Release Changelog
> All notable changes to this project will be documented in this file.

> The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

### Available Tags

For each app version, changes can be grouped with the following tags

* `What's new` for new features and functionality.
* `Bug fixes` for any bug fixes.
* `Security` in case of known vulnerabilities.

## [Unreleased]

## [v0.11.2] - 2026-12-21 11:51:00 Z

### Other
- Internal improvements.

## [v0.11.1] - 2026-12-17 23:17:05 Z

### Other
- Internal improvements.

## [v0.11.0] - 2026-12-01 10:16:26 Z

### What's new
- Add `logHandlers` and `consoleLogLevel` to `MozioSDK.init`, to receive and filter the SDK's logs
- **Breaking:** Kermit's global settings no longer apply to the SDK's logs: use `logHandlers` and `consoleLogLevel` (`INFO` by default)
- **Breaking:** `logSeverity` is replaced by `httpLogging` (`NONE`, `BASIC`, `FULL`)
- **Breaking:** `BookingEvent.BookingComplete` is now a class with the booking numbers, outbound first

### Other
- Update internal dependencies

## [v0.10.0] - 2026-11-24 08:29:53 Z

### Other
- Improve error reporting and logging
- `logSeverity` now only sets the SDK's HTTP log level: set Kermit's minimum severity in your app
- Requires Kotlin 2.4, kotlinx-coroutines 1.11 and kotlinx-serialization 1.11

## [v0.9.1] - 2026-05-21 23:27:05 Z

### Bug fixes
- Hide seconds when formatting date/time

## [v0.9.0] - 2026-05-21 22:16:51 Z

### What's new
- Add new locales (Catalan `ca`, Japanese `ja`, Indonesian `in`, Polish `pl`, Swedish `sv`, Russian `ru`, Vietnamese `vi`, Simplified Chinese `zh-CN`, Traditional Chinese `zh-TW`, Korean `ko`, Thai `th`)
- Add share ride status option

## [v0.8.0] - 2026-03-17 15:27:28 Z

### What's new
- Update koin to `v4.1.1`
- Update kotlin to `v2.3.20`

## [v0.7.1] - 2026-03-06 09:19:31 Z

### Bug fixes
- Fix crash when app is restored with invalid contact details

## [v0.7.0] - 2026-02-20 12:31:39 Z

### What's new
- Update `compileSdk` to `36`
- Add more analytics events

### Bug fixes
- Fix return trip time selection
- Fix crash when searching places with not-url-encoded symbols
- Fix edge-case crash during booking flow

## [v0.6.0] - 2025-11-24 17:25:11 Z

### What's new
- Add way to customize bottom sheets colors

## [v0.5.1] - 2025-11-11 12:22:58 Z

### Bug fixes
- Fix some dark theme colors

## [v0.5.0] - 2025-10-30 10:23:29 Z

### What's new
- Update to ktor v3.x
- Update to coil v3.x

## [v0.4.0] - 2025-10-13 15:05:36 Z

### What's new
- Downgrade to JVM 17 to compile the project

## [v0.3.0] - 2025-10-10 07:16:37 Z

### What's new
- Add analytics support

## [v0.2.2] - 2025-10-07 06:16:13 Z

### Bug fixes
- Fix minor theme colors issue
- Minor bug fixes on internal API

## [v0.2.1] - 2025-09-23 13:45:23 Z

### Bug fixes
- Fix font not applied correctly everywhere
- Fix some theme colors not applied correctly
- Fix wrong selected date with timezones before UTC

## [v0.2.0] - 2025-08-22 14:56:45 Z

### What's new
- Add flow to see reservation details
- Add driver live tracking
- Add flight information input to ride booking form
- Add option to set locations directly from the map
- Add new languages: Dutch, French, German, Greek, Italian, Portuguese, Spanish 
- Replace STAGING environment with TESTING

## [v0.1.2] - 2025-05-28 09:29:35 Z

### Bug fixes
- Fix more cosmetic issues on search results
- Improve payment method selection
- Fix cosmetic issue on booking confirmation screen
- Fix phone number formatting
- Fix cosmetic issue on FullScreenDialog
- Fix minor UI issues on small devices
- Fix some Stripe configuration issues

## [v0.1.1] - 2025-05-01 10:44:13 Z

### Bug fixes
- Fix some timeZone handling
- Fix cosmetic issue on search results

## [v0.1.0] - 2025-04-30 07:50:44 Z

### What's new
- Add flow to search and book rides
