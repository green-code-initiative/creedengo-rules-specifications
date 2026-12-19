# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

### Added

### Changed

- [#366](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/366) Use Spotless to format JSON/pom files

### Deleted

## [3.3.0] - 2026-11-13

### Changed

- [creedengo-java#125](https://github.com/green-code-initiative/creedengo-java/issues/125) GCI82 Java : only report the variables for which 'final' brings an optimization (javac constant variables, JIT static final fields)

### Deleted

- [#450](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/450) GCI82 rule for Python not possible

## [3.2.0] - 2026-08-07

### Added

- [#407](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/407): GCI115 - Python - Detect a for loop and suggest a list comprehension
- [#481](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/481) Add rule GCI114 for Python: Avoid range(len()) pattern, prefer direct iteration or enumerate()
- Add search words in rules file
- [#487](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/487) Add complete analysis for FetchType issue for Java (sonarqube built-in rule S6904)

### Changed

- [#197](https://github.com/green-code-initiative/creedengo-java/issues/197) Deprecation of GCI67 for java ("++i" instead of "i++")
- update internal library versions
- [#482](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/482) Complete GCI91 documentation to prove relevance for Python language
- update RULES.md : GCI22 for python must by checked
- [#483](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/483) deprecation of GCI2 rule for Python

## [3.1.0] - 2026-06-16

### Added

- [#438](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/438) Add rule GCI113 (Python): AI - Prefer XGBoost to RandomForest
- [#452](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/452) Add rule GCI536 (JS/TS): Avoid polling without checking page visibility

### Changed

- [#447](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/447) Extend rule GCI530 (JavaScript) no-torch to detect HTML5 Web API (MediaTrackConstraints) usage
- [#448](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/448) Update documentation from GCI1 to GCI67: fixing typo & structure, checking links, rewriting some descriptions
- update rule GCI24 (Python) status (Avoid retrieving unlimited SQL rows) + documentation upgrade
- [#472](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/472) Add analysis documentation for rule GCI4 for python
- [#462](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/462) Add analysis documentation for rule GCI89 for python
- [#3](https://github.com/green-code-initiative/ecoCode-java/issues/3) Improvement GCI77 : pattern declaration not only in a static way

## [3.0.0] - 2026-03-05

### Added

- Add rule GCI24 (Python): Avoid retrieving unlimited SQL rows

### Changed

- Upgrade to JDK 17 for Java plugin to be compatible with recent SonarQube
- Upgrade GCI74 rule to use an abstract implementation, shared with the GCI24 rule, to avoid code duplication and to make it easier to maintain in the future. This abstract implementation can be used for other rules that have the same logic (pattern verification).

## [2.7.1] - 2026-02-13

### Added

- [#409](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/409) Add GCI112 rule - Python - Reduce memory footprint of dataclasses with slots

### Changed

- Use new RWEB documentation

## [2.7.0] - 2026-01-21

### Added

- Added rule GCI111 (Python): For logging format, prefer using `%s` with kwargs instead of builtin formatter `"".format()` or `f""`, that way message formatting will be deferred until it cannot be avoided.

### Changed

- optimize weight of images used in rule descriptions
- deploy HTML files of rule content
- add technology labels in rules file
- replace external images in database case studies

## [2.6.7] - 2026-01-10

### Changed

- correction of SonarQube IDE errors
- optimize Github actions workflows and CodeQL security corrections

## [2.6.6] - 2026-01-10

### Changed

- update library : sonar-maven-plugin from 5.2.0.4988 to 5.5.0.6356
- update library : build-helper-maven-plugin from 3.6.0 to 3.6.1
- update library : maven-jar-plugin from 3.4.2 to 3.5.0
- update library : exec-maven-plugin from 3.5.0 to 3.6.3
- update library : maven-assembly-plugin from 3.7.1 to 3.8.0
- update library : jacoco-maven-plugin from 0.8.13 to 0.8.14
- update library : maven-javadoc-plugin from 3.11.2 to 3.12.0
- update maven wrapper from 3.8.5 to 3.9.9

## [2.6.5] - 2026-01-09

### Changed

- update library : junit-bom from 5.12.2 to 5.14.2
- update library : assertj-bom from 3.27.3 to 3.27.6

## [2.6.4] - 2026-01-09

### Changed

- update library : maven-gpg-plugin from 3.2.7 to 3.2.8

## [2.6.3] - 2026-01-09

### Changed

- update library : central-publishing-maven-plugin from 0.7.0 to 0.10.0

## [2.6.2] - 2026-01-09

### Changed

- update library : maven-source-plugin from 3.3.1 to 3.4.0

## [2.6.1] - 2026-01-09

### Added

- [#303](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/303) Export rule metadata into a single consolidated file
- [#423](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/423) Add workflow task to deploy rules metadata file

### Changed

- Changes the file post-processing process to use Java code instead of a JShell script. This reduces build times and also allows for testing the process.
- update library : maven-enforcer-plugin from 3.5.0 to 3.6.2

## [2.6.0] - 2025-11-23

### Added

- Add rule GCI109: Avoid Using Exceptions for Control Flow (Python)
- Add rule GCI110: Avoid wildcard imports in Python (`from module import *`)

### Changed

- add documentation link for each rule in RULES.md file

## [2.5.0] - 2025-08-02

### Added

- [#381](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/381) Add rule GCI108 : Prefer Append Left
- [#380](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/380) Added rule GCI107 : DATA - Avoid Iterative Matrix Operations

## [2.4.1] - 2025-07-24

### Changed

- [#417](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/417) Fixed a typo in the tags GCI 100 and 104.

## [2.4.0] - 2025-07-20

### Added

- [#390](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/390) Added rule GCI106 : Detect scalar sqrt usage in loops and suggest vectorized alternatives
- [#389](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/389) Add rule GCI105, Add a rule on Python String Concatenation
- [#388](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/388) Added rule GCI104 on Torch Tensor types
- [#387](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/387) Add rule GCI103, add specifications for a new rule on iteration method for dict in Python
- [#386](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/386) Add rule GCI102, recommending the use of pinned memory for the dataloader when transferring data from the CPU to the GPU.
- [#385](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/385) Add rule GCI101, Added documentation for the rule : disables bias in convolutional layers preceding Batch Normalization.
- [#384](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/384) Add specifications for rule GCI100, this rule is specific to Python because it's based on the `PyTorch` library, a library used for Deep Learning.
- [#379](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/379) Add rule GCI99 Avoid CSV Format, this rule is designed for Python but it can be implemented in other languages. The rule suggests using more efficient formats like Feather or Parquet instead of CSV.
- [#401](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/401) Add rule GCI98 for Java. Don't catch RuntimeException. They represent a problem in the program that should be fixed, not handled

## [2.3.0] - 2025-07-08

### Added

- [#400](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/400) Add rule GCI535 - Prefer usage of Intl.NumberFormat
- [#382](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/382) Add specifications for rule GCI96, this rule is specific to Python because it's based on the `pandas` library, a library used for data.
- [#383](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/383) Add specifications for rule GCI97, this rule concerns the different ways of squaring a value.

### Deleted

- [#58](https://github.com/green-code-initiative/creedengo-php/issues/58) Deprecation of GCI66 rule for PHP
- deletion of deprecated PHP GCI34 rule

## [2.2.3] - 2025-05-25

### Added

- [#322](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/332) [GCI95] Avoid querying SQL columns that are not used

### Changed

- [GCI91](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/410) Adapt rule GCI91 to java context in case of stream
- [GCI69](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/396) Calls to hasMoreElements() and nextElement() methods from java.util.Enumeration interface aren't flagged anymore when called in a for loop
- Correction of various typos in rules documentations
- [#44](https://github.com/green-code-initiative/creedengo-java/issues/44) Improvement: "++i" statement is not so bad

## [2.2.2] - 2025-03-13

### Added

- [#333](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/333) Add JS variant of rule GCI505 - Idleness: Keep Screen On (addFlags)

### Changed

- [#320](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/320) Doc improvement : some method calls are legitimate in a for loop expression.

## [2.2.1] - 2025-01-27

### Changed

- Move JavaScript rule GCI36 to appropriate folder

## [2.2.0] - 2025-01-26

### Added

- GCI90 C#: Use `Cast` instead of `Select` to cast.
- [#361](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/361) correction of GCI72 Java rule example
- [#370](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/370) Add new JS rule GCI36 - Avoid autoplay for videos and audio content

## [2.1.0] - 2025-01-03

### Added

- Add new Java rule GCI82 - Make non reassigned variables constants

### Changed

- update developers list + update maven plugins versions
- correction of RULES.md file (renaming ECxx rules to GCIxx rules + reformating arrays)

## [2.0.0] - 2024-12-10

### Changed

- First official release of creedengo-rules-specifications component (renaming ECxx rule ids to GCIxx rule ids, refactoring)

## [1.6.5] - 2024-10-18

### Changed

- [#208](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/208) Improves build process with [Maven Wrapper](https://maven.apache.org/wrapper/) and simplifies release management (now, just need to do a build on a tag checkout).

  If you have difficulties on some IDEs (like IntelliJ IDEA), you can follow the procedure: [configuration for Multi Modules Project](https://github.com/qoomon/maven-git-versioning-extension?tab=readme-ov-file#intellij---multi-modules-projects)

## [1.6.4] - 2024-10-04

### Deleted

- deletion of deprecated python EC34 and EC69 rules

## [1.6.3] - 2024-07-26

### Added

- [#308](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/308) Implementing EC24 in Java

## [1.6.2] - 2024-07-17

### Added

- [C# #54](https://github.com/green-code-initiative/creedengo-csharp/pull/54) [EC92] [C#] Use string.Length instead of comparison with empty string
- [C# #61](https://github.com/green-code-initiative/creedengo-csharp/issues/61) [EC91] [C#] Use Where before OrderBy

### Changed

- [Python #282](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/282) Depreciate unrelevant EC69 rule for Python

### Deleted

- [Python #282](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/282) Remove deprecated Python rule EC66

## [1.6.1] - 2024-06-13

### Added

- [C# #66](https://github.com/green-code-initiative/creedengo-csharp/pull/66) [EC93] [C#] Return Task directly
- [JAVA #323](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/323) [EC94] [Java] Use orElseGet instead of orElse

## [1.6.0] - 2024-06-03

### Added

- [#293](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/293) [EC513] Swift port
- [#310](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/310) EC515 Swift port
- [#306](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/306) Swift port of rule EC514
- [#315](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/315) Add rule EC530 for javascript
- [#321](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/321) Add rule EC522 for javascript (avoid brightness override)
- [Python #26](https://github.com/green-code-initiative/creedengo-python/issues/26) [EC89] [Python] Avoid unlimited cache

### Changed

- [#318](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/318) Implement the rule EC523 for React Native

### Deleted

- [#318](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/318) Merge the rule EC8 with EC523

## [1.5.4] - 2024-05-24

### Added

- [#298](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/298) Add HTML rule EC36 (Avoid autoplay for videos and audio content)
- [C# #36](https://github.com/green-code-initiative/creedengo-csharp/issues/36) [EC86] [C#] GC.Collect should not be called
- [C# #42](https://github.com/green-code-initiative/creedengo-csharp/issues/42) [EC87] [C#] Use collection indexer
- [C# #44](https://github.com/green-code-initiative/creedengo-csharp/issues/44) [EC88] [C#] Dispose resource asynchronously

### Changed

- [mobile #302](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/302) Big cleanup / sorting of mobile related rules
- [C# #304](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/304) [EC81] [C#] Fix type in json spec to allow import into Sonarqube

## [1.5.3] - 2024-05-03

### Changed

- [PHP #23](https://github.com/green-code-initiative/creedengo-php/issues/23) Deprecation of EC22 rule for PHP (waiting for measurement) - correction

## [1.5.2] - 2024-05-02

### Changed

- [PHP #23](https://github.com/green-code-initiative/creedengo-php/issues/23) Deprecation of EC22 rule for PHP (waiting for measurement)

## [1.5.1] - 2024-04-29

### Added

- Swift rules cleanup and updates (removed duplicated rules, added [EC602])
- [C# #18](https://github.com/green-code-initiative/creedengo-csharp/issues/18) [EC81] [C#] Specify struct layout
- [C# #285](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/285) [EC82] [C#] Variable can be made constant
- [C# #286](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/286) [EC83] [C#] Replace Enum ToString() with nameof
- [C# #27](https://github.com/green-code-initiative/creedengo-csharp/issues/27) [EC84] [C#] Avoid async void methods
- [C# #34](https://github.com/green-code-initiative/creedengo-csharp/issues/34) [EC85] [C#] Make type sealed

## [1.5.0] - 2024-02-02

### Added

- [#269](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/269) Add new Javascript rule EC31 (Prefer lighter formats for image files)

### Changed

- Refuse rule proposition [Avoid returning a JPA Entity in a RestController](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/138) for Java because of lack of arguments and measures
- Refuse rule proposition [Avoid use of static in interface](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/7) for Java because of lack of arguments and measures
- update RULES.md : close 2 old PRs and add to rework rules array

### Deleted

- [#272](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/272) Remove deprecated java rules EC4, EC53, EC63 and EC75

## [1.4.7] - 2024-01-11

### Changed

- [#123](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/123) Rule EC7 not implementable neither Java nor PHP
- Depreciation of rule EC34 for Python and PHP to replace it by EC35

## [1.4.6] - 2023-12-30

### Changed

- [#266](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/266) enable automatic publish of ecocode-rules-specifications to Maven Central

## [1.4.5] - 2023-12-30

### Deleted

- [#182](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/182) delete java plugin sources because it was moved to new repository `ecoCode-java`

## [1.4.4] - 2023-12-29

### Changed

- RULES.md upgrades
- technical upgrade for maven central publication

### Deleted

- [#182](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/182) disable java plugin beacasue moved to new repository `ecoCode-java`

## [1.4.3] - 2023-12-19

### Added

- [#248](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/248) EC2 : Add tests to prove there is no problem with 'instanceof' operator

### Changed

- [#123](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/123) Complete resources for EC7 rule for Python language
- Update ecocode-rules-specifications to 0.0.10

### Deleted

- [#4](https://github.com/green-code-initiative/creedengo-python/issues/4) Deprecate rule EC66 for Python because not applicable (see details inside issue)
- [#240](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/240) Deprecate rule EC53 for Java because of no good arguments and not enough green measures
- [#258](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/258) Deprecate rule EC63 for Java because there are already 3 native Sonarqube rules that cover the same use cases
- [#259](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/259) Deprecate rule EC75 for Java because not applicable since JDK8

## [1.4.2] - 2023-12-05

### Added

- [#224](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/224) Add Swift rules from ecocode-ios to ecocode-rules-specifications

### Changed

- Update ecocode-rules-specifications to 0.0.9

### Deleted

- [#243](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/243) Deprecate rule EC4 for Java because not applicable

## [1.4.1] - 2023-12-04

### Changed

- [ios#3](https://github.com/green-code-initiative/creedengo-ios/issues/3) Move iOS rules into centralized rules repository
- [android#67](https://github.com/green-code-initiative/creedengo-android/issues/67) Move Android rules into centralized rules repository
- [ios#3](https://github.com/green-code-initiative/creedengo-ios/issues/3) Move iOS rules into centralized rules repository
- [#103](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/103) Upgrade RULES.md: set proposed HTML rule "HTML page must contain a doctype tag" as refused with link to the justification
- [#106](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/106) Upgrade RULES.md : rule EC67 not relevant neither for Python nor Rust
- [#112](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/112) Updating EC1 rule to add controls on streams
- [#128](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/128) Adding EC35 rule for Python and PHP : EC35 rule replaces EC34 with a specific use case ("file not found" sepcific)
- [#132](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/132) Upgrade RULES.md: set proposed Python rule "Use numpy array instead of standard list" as refused with link to the justification
- [#136](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/136) Upgrade rule EC53 for Python : no implementation possible for python
- [#140](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/140) Upgrade rule EC3 for Python : no implementation possible for python
- [#185](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/185) Add build number to manifest
- [#216](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/216) Upgrade rule EC2 for Java : Multiple if-else statement improvment
- [#225](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/225) Upgrade licence system and licence headers of Java files
- [#247](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/247) Upgrade rule EC2 for Java : float and double types deleted because of non compatibility with rule

## [1.4.0] - 2023-08-08

### Added

- [#205](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/205) compatibility with SonarQube 10.1
- [#210](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/210) Publish to Maven Central (module ecocode-rules-specifications)

### Deleted

- [#182](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/182) Split repository : move Python module to new `ecoCode-python` repository
- [#182](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/182) Split repository : move Php module to new `ecoCode-php` repository

## [1.3.1] - 2023-07-19

### Added

- [#207](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/207) Add release tag analyzis on SonarCloud

### Deleted

- [#211](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/211) Move JavaScript plugin to its dedicated repository

## [1.3.0] - 2023-07-04

### Added

- [#108](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/108) new Python rule EC66 : Use single quote (') instead of quotation mark (")
- [#109](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/109) new PHP rule EC3 : Getting the size of the collection in the loop. For further [RULES.md](./RULES.md) file
- [#113](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/113) new Python rule EC10 : Use unoptimized vector images
- [#127](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/127) new Python rule EC404 : Usage of generator comprehension instead of list comprehension in for loop declaration
- [#190](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/190) Add Python rule: Use unoptimized vector images
- [#191](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/191) Update rule tags for Java, Python, and PHP plugins
- [#192](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/192) new Python rule EC203 : Detect unoptimized file formats
- Add JavaScript rules from [ecoCode ESLint plugin v0.2.0](https://github.com/green-code-initiative/creedengo-linter/releases/tag/eslint-plugin%2F0.2.0)

### Changed

- [#19](https://github.com/green-code-initiative/creedengo-common/issues/19) process changed for development environment installation : easier to initialize locally environment (check [`INSTALL.md`](https://github.com/green-code-initiative/creedengo-common/blob/main/doc/INSTALL.md#howto-install-sonarqube-dev-environment) file)
- [#187](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/187) upgrade librairies to SonarQube 10.0.0
- [#196](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/196) updating PHP files to make them following the coding standards (PSR-12)
- [#201](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/201) Clean-up plugins and dependencies
- technical : upgrade of maven plugins versions

## [1.2.1] - 2023-04-18

### Changed

- [#180](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/180) correction of SonarQube review for MarketPlace (sonar plugin)

## [1.2.0] - 2023-04-14

### Added

- [#171](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/171) Add migration mechanism to support "issue re-keying"

### Changed

- [#161](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/161) Remove unnecessary junit dependencies in pom.xml
- [#166](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/166) Correction of wrong message of rule EC63
- [#167](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/167) Use same kind for rules across different languages
- [#173](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/173) Update issue description of rule EC34 (try-catch)

## [1.1.0] - 2023-04-03

### Changed

- [#63](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/63) Update plugins to be compliant for SonarQube MarketPlace integration ( PR [#79](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/79) )
- [#88](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/88) upgrade rules matrix with new ids + refactoring rules documentation (`RULES.md`)

### Deleted

- [#85](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/85) Cleaning some useless classes on PHP plugin

## [1.0.0] - 2023-03-24

### Added

- [#44](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/44) Update the PHP description rules
- [#67](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/67) Add JavaScript plugin
- add `ecocode` tag on all rules on Java, PHP, Python and javascript plugins

### Changed

- [#40](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/40) Refactoring of package names (`cnumr` to `greencodeinitiative`)
- [#55](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/55) rename `eco-conception` tag of rules to `eco-design`
- [#58](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/58) check and upgrade compatibility to SonarQube 9.9
- move common init scripts to `ecoCode-common` repository
- modifying documentation and move `CONTRIBUTING.md`, `CODE_STYLE.md` and `INSTALL.md` to common doc in `ecoCode-common` repository
- security / performance optimizations : correction of `sonarcloud.io` security hotspots (java / php, python) and move Pattern compilation to static attribute
- [#64](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/64) Python: ecoCode plugin with SonarQube, no code-smell detection
- [#65](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/65) Create a test project to check new plugin rule in real environment
- [#71](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/71) After an PHP analysis, no ecocode code smells appears in my Sonar project
- [#76](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/76) correction of SonarQube plugins homepage link broken
- documentation upgrade

### Deleted

- cleaning old files (move them to `ecoCode-archive` repository)

## [0.2.2] - 2023-01-19

### Added

- [#23](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/23) Add images to the description files.
- [#46](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/46) Add CONTRIBUTING.MD, CODE_OF_CONDUCT.md and CODE_STYLE.md

### Changed

- [#27](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/27) Fix [WARNING] Maven-shade-plugin overlapping classes and upgrade SonarRuntime.
- [#33](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/33) Update plugin description in code
- [#42](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/42) Fix Crash SonarQube analysis because of some ClassCast Exceptions
- [#48](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/48) correction SONAR issue info - delete public keyword on tests
- Improve "build" GitHub actions to execute checks on branches from fork repositories

## [0.2.1] - 2022-12-30

### Changed

- [#22](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/22) Error when running sonar scan with ecocode

## [0.2.0] - 2022-12-28

### Added

- [#15](https://github.com/green-code-initiative/creedengo-rules-specifications/pull/15) Upgrade some versions + sonar version from 9.3 to 9.8
- [#17](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/17) improve releasing system
- [#25](https://github.com/green-code-initiative/creedengo-rules-specifications/issues/25) Release management vs maven packaging (not the same
  version)

### Changed

- documentation upgrade (internal)

## [0.1.1] - 2022-12-20

### Added

- [#161](https://github.com/cnumr/creedengo-rules-specifications/issues/161) adding tool to update tags of native rules with our custom tags

### Changed

- documentation upgrade (internal)
- optimization/refactoring on pom.xml dependencies (internal)

## [0.1.0] - 2022-12-14

### Added

- First official release of ecocode plugins : java plugin, php plugin and python plugin

## Comparison List

[unreleased](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/3.3.0...HEAD)
[3.3.0](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/3.2.0...3.3.0)
[3.2.0](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/3.1.0...3.2.0)
[3.1.0](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/3.0.0...3.1.0)
[3.0.0](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/2.7.1...3.0.0)
[2.7.1](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/2.7.0...2.7.1)
[2.7.0](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/2.6.7...2.7.0)
[2.6.7](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/2.6.6...2.6.7)
[2.6.6](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/2.6.5...2.6.6)
[2.6.5](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/2.6.4...2.6.5)
[2.6.4](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/2.6.3...2.6.4)
[2.6.3](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/2.6.2...2.6.3)
[2.6.2](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/2.6.1...2.6.2)
[2.6.1](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/2.6.0...2.6.1)
[2.6.0](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/2.5.0...2.6.0)
[2.5.0](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/2.4.1...2.5.0)
[2.4.1](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/2.4.0...2.4.1)
[2.4.0](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/2.3.0...2.4.0)
[2.3.0](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/2.2.3...2.3.0)
[2.2.3](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/2.2.2...2.2.3)
[2.2.2](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/2.2.1...2.2.2)
[2.2.1](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/2.2.0...2.2.1)
[2.2.0](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/2.1.0...2.2.0)
[2.1.0](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/2.0.0...2.1.0)
[2.0.0](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/1.6.5...2.0.0)
[1.6.5](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/1.6.4...1.6.5)
[1.6.4](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/1.6.3...1.6.4)
[1.6.3](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/1.6.2...1.6.3)
[1.6.2](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/1.6.1...1.6.2)
[1.6.1](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/1.6.0...1.6.1)
[1.6.0](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/1.5.4...1.6.0)
[1.5.4](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/1.5.3...1.5.4)
[1.5.3](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/1.5.2...1.5.3)
[1.5.2](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/1.5.1...1.5.2)
[1.5.1](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/1.5.0...1.5.1)
[1.5.0](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/1.4.7...1.5.0)
[1.4.7](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/1.4.6...1.4.7)
[1.4.6](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/1.4.5...1.4.6)
[1.4.5](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/1.4.4...1.4.5)
[1.4.4](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/1.4.3...1.4.4)
[1.4.3](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/1.4.2...1.4.3)
[1.4.2](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/1.4.1...1.4.2)
[1.4.1](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/1.4.0...1.4.1)
[1.4.0](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/1.3.1...1.4.0)
[1.3.1](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/1.3.0...1.3.1)
[1.3.0](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/1.2.1...1.3.0)
[1.2.1](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/1.2.0...1.2.1)
[1.2.0](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/1.1.0...1.2.0)
[1.1.0](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/1.0.0...1.1.0)
[1.0.0](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/0.2.2...1.0.0)
[0.2.2](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/0.2.1...0.2.2)
[0.2.1](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/0.2.0...0.2.1)
[0.2.0](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/0.1.1...0.2.0)
[0.1.1](https://github.com/green-code-initiative/creedengo-rules-specifications/compare/0.1.0...0.1.1)
[0.1.0](https://github.com/green-code-initiative/creedengo-rules-specifications/releases/tag/0.1.0)
