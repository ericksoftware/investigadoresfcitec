# Graph Report - laboratorio-sii-springboot  (2026-07-30)

## Corpus Check
- 35 files · ~24,046 words
- Verdict: corpus is large enough that graph structure adds value.

## Summary
- 386 nodes · 614 edges · 28 communities (20 shown, 8 thin omitted)
- Extraction: 87% EXTRACTED · 13% INFERRED · 0% AMBIGUOUS · INFERRED: 79 edges (avg confidence: 0.8)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `bdd8f5c7`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- ResearcherService
- DataSeeder
- SocialLink
- Researcher
- AdminController
- PublicController.java
- Accessibility (a11y)
- WebConfig
- SEO optimization
- LaboratorioSiiApplication
- Accessibility Code Patterns
- What You Must Do When Invoked
- mx.uabc.fcitec:laboratorio-sii
- Java Coding Standards
- Spring Boot Best Practices
- graphify reference: extra exports and benchmark
- Laboratorio SII - Spring Boot
- graphify reference: query, path, explain
- graphify reference: add a URL and watch a folder
- graphify reference: commit hook and native CLAUDE.md integration
- graphify reference: incremental update and cluster-only
- frontend-design/SKILL.md
- graphify reference: GitHub clone and cross-repo merge
- graphify reference: transcribe video and audio
- AGENTS.md
- java-docs/SKILL.md
- extraction-spec.md

## God Nodes (most connected - your core abstractions)
1. `Researcher` - 64 edges
2. `ResearcherService` - 37 edges
3. `Publication` - 29 edges
4. `SocialLink` - 28 edges
5. `AdminController` - 16 edges
6. `Java Coding Standards` - 15 edges
7. `What You Must Do When Invoked` - 12 edges
8. `PublicController` - 10 edges
9. `Accessibility (a11y)` - 10 edges
10. `Spring Boot Best Practices` - 10 edges

## Surprising Connections (you probably didn't know these)
- `AdminController` --references--> `ResearcherService`  [EXTRACTED]
  src/main/java/mx/uabc/fcitec/laboratorio/controller/AdminController.java → src/main/java/mx/uabc/fcitec/laboratorio/service/ResearcherService.java
- `PublicController` --references--> `ResearcherService`  [EXTRACTED]
  src/main/java/mx/uabc/fcitec/laboratorio/controller/PublicController.java → src/main/java/mx/uabc/fcitec/laboratorio/service/ResearcherService.java
- `Publication` --references--> `Researcher`  [EXTRACTED]
  src/main/java/mx/uabc/fcitec/laboratorio/entity/Publication.java → src/main/java/mx/uabc/fcitec/laboratorio/entity/Researcher.java
- `Researcher` --references--> `SocialLink`  [EXTRACTED]
  src/main/java/mx/uabc/fcitec/laboratorio/entity/Researcher.java → src/main/java/mx/uabc/fcitec/laboratorio/entity/SocialLink.java
- `ResearcherRepository` --references--> `Researcher`  [EXTRACTED]
  src/main/java/mx/uabc/fcitec/laboratorio/repository/ResearcherRepository.java → src/main/java/mx/uabc/fcitec/laboratorio/entity/Researcher.java

## Import Cycles
- None detected.

## Communities (28 total, 8 thin omitted)

### Community 0 - "ResearcherService"
Cohesion: 0.09
Nodes (12): BCryptPasswordEncoder, JpaRepository, PrePersist, Service, Entity, Table, Publication, PublicationRepository (+4 more)

### Community 1 - "DataSeeder"
Cohesion: 0.32
Nodes (4): CommandLineRunner, Component, DataSeeder, Override

### Community 2 - "SocialLink"
Cohesion: 0.11
Nodes (4): Entity, Table, SocialLink, SocialLinkRepository

### Community 3 - "Researcher"
Cohesion: 0.07
Nodes (3): Entity, Table, Researcher

### Community 4 - "AdminController"
Cohesion: 0.31
Nodes (8): AdminController, Controller, GetMapping, HttpSession, Model, MultipartFile, PostMapping, RedirectAttributes

### Community 5 - "PublicController.java"
Cohesion: 0.25
Nodes (7): Controller, GetMapping, HttpSession, Model, PostMapping, RedirectAttributes, PublicController

### Community 6 - "Accessibility (a11y)"
Cohesion: 0.06
Nodes (35): Accessibility (a11y), Accessible authentication (3.3.8) — new in 2.2, ARIA usage (4.1.2), Automated testing, Color contrast (1.4.3, 1.4.6), Common issues by impact, Conformance levels, Consistent help (3.2.6) — new in 2.2 (+27 more)

### Community 7 - "WebConfig"
Cohesion: 0.36
Nodes (5): Configuration, ResourceHandlerRegistry, Override, WebConfig, WebMvcConfigurer

### Community 8 - "SEO optimization"
Cohesion: 0.06
Nodes (34): Article, Breadcrumbs, Crawlability, Critical, FAQ, Font sizes, Heading structure, High priority (+26 more)

### Community 10 - "Accessibility Code Patterns"
Cohesion: 0.07
Nodes (25): Accessibility Code Patterns, ARIA tabs, Dragging movements, Error handling, Form labels, Live regions and notifications, Modal focus trap, Screen reader commands (+17 more)

### Community 11 - "What You Must Do When Invoked"
Cohesion: 0.08
Nodes (24): For /graphify add and --watch, For /graphify query, For the commit hook and native CLAUDE.md integration, For --update and --cluster-only, /graphify, Honesty Rules, Interpreter guard for subcommands, Part A - Structural extraction for code files (+16 more)

### Community 14 - "Java Coding Standards"
Cohesion: 0.12
Nodes (15): Code Smells to Avoid, Core Principles, Exceptions, Formatting and Style, Generics and Type Safety, Immutability, Java Coding Standards, Logging (+7 more)

### Community 15 - "Spring Boot Best Practices"
Cohesion: 0.18
Nodes (10): Configuration, Data Layer (Repositories), Dependency Injection & Components, Logging, Project Setup & Structure, Security, Service Layer, Spring Boot Best Practices (+2 more)

### Community 16 - "graphify reference: extra exports and benchmark"
Cohesion: 0.22
Nodes (8): graphify reference: extra exports and benchmark, Step 6b - Wiki (only if --wiki flag), Step 7 - Neo4j export (only if --neo4j or --neo4j-push flag), Step 7a - FalkorDB export (only if --falkordb or --falkordb-push flag), Step 7b - SVG export (only if --svg flag), Step 7c - GraphML export (only if --graphml flag), Step 7d - MCP server (only if --mcp flag), Step 8 - Token reduction benchmark (only if total_words > 5000)

### Community 17 - "Laboratorio SII - Spring Boot"
Cohesion: 0.25
Nodes (7): Base de datos, Carga de imágenes, Cuentas iniciales, Ejecutar, Laboratorio SII - Spring Boot, Limpiar datos de ejemplo anteriores, Requisitos

### Community 18 - "graphify reference: query, path, explain"
Cohesion: 0.33
Nodes (5): For /graphify explain, For /graphify path, graphify reference: query, path, explain, Step 0 — Constrained query expansion (REQUIRED before traversal), Step 1 — Traversal

### Community 19 - "graphify reference: add a URL and watch a folder"
Cohesion: 0.50
Nodes (3): For /graphify add, For --watch, graphify reference: add a URL and watch a folder

### Community 20 - "graphify reference: commit hook and native CLAUDE.md integration"
Cohesion: 0.50
Nodes (3): For git commit hook, For native CLAUDE.md integration, graphify reference: commit hook and native CLAUDE.md integration

### Community 21 - "graphify reference: incremental update and cluster-only"
Cohesion: 0.50
Nodes (3): For --cluster-only, For --update (incremental re-extraction), graphify reference: incremental update and cluster-only

## Knowledge Gaps
- **151 isolated node(s):** `mx.uabc.fcitec:laboratorio-sii`, `WCAG Principles: POUR`, `Conformance levels`, `Text alternatives (1.1)`, `Color contrast (1.4.3, 1.4.6)` (+146 more)
  These have ≤1 connection - possible missing edges or undocumented components.
- **8 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Researcher` connect `Researcher` to `ResearcherService`, `SocialLink`, `AdminController`, `PublicController.java`?**
  _High betweenness centrality (0.095) - this node is a cross-community bridge._
- **Why does `ResearcherService` connect `ResearcherService` to `DataSeeder`, `SocialLink`, `Researcher`, `AdminController`, `PublicController.java`?**
  _High betweenness centrality (0.049) - this node is a cross-community bridge._
- **Why does `SocialLink` connect `SocialLink` to `ResearcherService`, `Researcher`?**
  _High betweenness centrality (0.038) - this node is a cross-community bridge._
- **What connects `mx.uabc.fcitec:laboratorio-sii`, `WCAG Principles: POUR`, `Conformance levels` to the rest of the system?**
  _151 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `ResearcherService` be split into smaller, more focused modules?**
  _Cohesion score 0.08599290780141844 - nodes in this community are weakly interconnected._
- **Should `SocialLink` be split into smaller, more focused modules?**
  _Cohesion score 0.10846560846560846 - nodes in this community are weakly interconnected._
- **Should `Researcher` be split into smaller, more focused modules?**
  _Cohesion score 0.07088989441930618 - nodes in this community are weakly interconnected._