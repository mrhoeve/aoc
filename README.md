# Advent of Code

Open `pom.xml` als Maven-project in IntelliJ IDEA en start `main()` in `src/main/kotlin/nl/hicts/aoc/Main.kt`. Je hebt JDK 17 of hoger nodig. Je kunt de app ook vanaf de terminal starten met `mvn -q compile exec:java`.

De app vraagt naar het jaar en de dag. Druk bij beide vragen op Enter om het voorgestelde jaar of de voorgestelde dag te kiezen. Het nieuwste jaar staat standaard geselecteerd, gevolgd door de laatste beschikbare dag in dat jaar. Opeenvolgende dagen verschijnen als een bereik.

`src/main/kotlin/nl/hicts/aoc/puzzles/y2026/Day01.kt` is het startpunt voor 1 december 2026. Voeg voor een volgende dag een klasse toe in een subpackage van `aoc.puzzles`, met een publieke constructor zonder parameters en een unieke datum in `@Day` in het formaat `yyyyMMdd`. Implementeer `Puzzle.part1()` en voeg `part2()` toe zodra je eraan toe bent. Beide methodes geven `Unit` terug en drukken hun eigen resultaat af.
