<div align="center">
  <picture>
    <source media="(prefers-color-scheme: dark)" width="500" height="100" srcset="docs/resources/creedengo_light.svg">
    <source media="(prefers-color-scheme: light)" width="500" height="100" srcset="docs/resources/creedengo_dark.svg">
    <img alt="Creedengo logo" width="500" height="100" src="docs/resources/creedengo_light.svg">
  </picture>
  <p>
    <strong>A Green Code Initiative project</strong>
  </p>
</div>

---

<br/>

[![License: GPL v3](https://img.shields.io/badge/License-GPLv3-blue.svg)](https://www.gnu.org/licenses/gpl-3.0)
[![Contributor Covenant](https://img.shields.io/badge/Contributor%20Covenant-2.1-4baaaa.svg)](https://github.com/green-code-initiative/creedengo-common/blob/main/doc/CODE_OF_CONDUCT.md)

**`creedengo-rules-specifications`** is the central repository containing the specifications for every static-analysis rule available in [Creedengo](https://github.com/orgs/green-code-initiative/repositories?q=creedengo) plugins.

Browse the complete rule catalog in the [Creedengo rule repository](https://green-code-initiative.org/rules).

Creedengo is a collective project aiming to reduce the environmental footprint of software at the code level. It provides a list of static code analyzers to highlight code structures that may have a negative ecological impact (e.g., energy and resources over-consumption, "fatware", shortening terminals' lifespan).

![Screenshot](docs/resources/screenshot.jpg)

## 📖 What's in this repository?

This project acts as the **Single Source of Truth** for the rules used by Creedengo's SonarQube plugins.

Instead of duplicating rule text across multiple plugins, the specifications are centralized here. It contains:

- The metadata for each rule (JSON format)
- The description of each rule (AsciiDoc format)

During the build process, these definitions are processed and exported into formatted HTML and consolidated JSON files used by the various Creedengo analyzers.

## 🌿 SonarQube Plugins

If you are looking to install or explore the actual SonarQube analyzers, please refer to their respective repositories:

- **Standard plugins:** [C#](https://github.com/green-code-initiative/creedengo-csharp-sonarqube) · [HTML](https://github.com/green-code-initiative/creedengo-html) · [Java](https://github.com/green-code-initiative/creedengo-java) · [JavaScript](https://github.com/green-code-initiative/creedengo-javascript) · [Kotlin](https://github.com/green-code-initiative/creedengo-kotlin) · [PHP](https://github.com/green-code-initiative/creedengo-php) · [Python](https://github.com/green-code-initiative/creedengo-python)
- **Mobile plugins:** [Android Java](https://github.com/green-code-initiative/creedengo-android-java) · [Android Kotlin](https://github.com/green-code-initiative/creedengo-android-kotlin) · [Flutter](https://github.com/green-code-initiative/creedengo-flutter-mobile) · [iOS](https://github.com/green-code-initiative/creedengo-ios)

These plugins can be obtained via the SonarQube Marketplace or from their GitHub Releases.

## 📂 Structure of a Rule

Rules are organized by folder based on their unique ID (e.g., `GCI104`) inside the [`src/main/rules`](src/main/rules) directory.

```text
src/main/rules/
├── GCI104/
│   ├── java/
│   │   ├── GCI104.asciidoc   # Java-specific rule description
│   │   ├── GCI104.json       # Java-specific overrides (optional)
│   ├── php/
│   │   ├── GCI104.asciidoc   # PHP-specific rule description
│   ├── python/
│   │   ├── GCI104.asciidoc   # Python-specific rule description
│   └── GCI104.json           # Common metadata for the rule
├── ...
```

### Rule Metadata (`.json`)

The generic metadata file uses the format supported by the [SonarSource Analyzers Commons](https://github.com/SonarSource/sonar-analyzer-commons/tree/master/commons) library.
To specify metadata for a specific language (for example, deprecating a rule only for Python), create a JSON file in the language folder. This specific file will be merged with the common file during the build, taking priority over the global keys.

### Rule Description (`.asciidoc`)

The descriptions follow the AsciiDoc format (with [Markdown compatibility](https://docs.asciidoctor.org/asciidoc/latest/syntax-quick-reference/#markdown-compatibility)). This allows for including other pages, which is not available in standard Markdown.

- [AsciiDoc Syntax Quick Reference](https://docs.asciidoctor.org/asciidoc/latest/syntax-quick-reference/)

## 🛠️ Building the Specifications

This repository uses Maven to parse, validate, and build the rule resources.
The internal `maven-build` module copies and merges JSON metadata and AsciiDoc descriptions, exporting an optional consolidated `index.json`.

To process the rules locally:

```bash
./mvnw clean process-resources
```

The resulting files (HTML and aggregated JSON) will be located in the `target/` directory.

## 🤝 Contribution

Whether you are a technical expert, CSR expert, or developer, we welcome your help!

- You have ideas for new green-code rules?
- You've found a typo in a specification?

Please refer to our [Starter pack](https://github.com/green-code-initiative/creedengo-common/blob/main/doc/starter-pack.md) and open an issue or Pull Request.

## 🏆 Platinum & Gold Sponsors

**Platinum** · Capgemini · Crédit Agricole

**Gold** · Aubay · Bouygues Telecom Business Solution · Davidson · inside|app · Sonar · Thales · TOSIT · UPPA

[See all partners and sponsors](https://green-code-initiative.org/partenaires).

## 🤓 Main contributors & Emeriti

**Core Team** · [Alexandre Morgaut](https://www.linkedin.com/in/alexandre-morgaut) · [David De Carvalho](https://www.linkedin.com/in/david%E2%80%8E-de-carvalho-8b395284/) · [Geoffrey Lalloué](https://github.com/glalloue) · [Johanna Duigou](https://www.linkedin.com/in/johannaduigou/) · [Jules Delecour](https://www.linkedin.com/in/jules-delecour-498680118/) · [Maxime Malgorn](https://www.linkedin.com/in/maximemalgorn/) · [Mickaël PICARD](https://github.com/MP-Aubay) · [Olivier Le Goaër](https://olegoaer.perso.univ-pau.fr) · [Vianney De Bellabre](https://www.linkedin.com/in/vianney-de-bellabre/)

**Core Team Emeriti** · Gaël Pellevoizin · [Gilles Grousset](https://www.linkedin.com/in/gillesgrousset/) · [Julien Hertout](https://www.linkedin.com/in/julien-hertout-b1175449/) · [Mathilde Grapin](https://github.com/fkotd) · [Maxime Dubois](https://www.linkedin.com/in/maxime-dubois-%F0%9F%8C%B1-649a3a3/) · [Nicolas Daviet](https://github.com/NicolasDaviet)
