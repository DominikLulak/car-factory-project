# Konfigurátor vozidel (Car Factory)

Projekt je vytvářen v rámci předmětu **KNAV** na **Univerzitě Pardubice**

* **Autor:** Dominik Lulák
* **Jazyk** Java
* **Architektura** Konzolová aplikace (CLI)

---

## Přehled cvičení a návrhových vzorů

### Cvičení 1: Creational Patterns

V rámci prvího cvičení byla implementována logika pro konfiguraci a sestavení vozidla s využitím dvo vytvářejících návrhových vzorů:

1. **Abstract Factory (`CarPartsFactory`)**
   * **Účel:** Zajišťuje vytváření ucelených rodin kompatibilních dílů pro vybranou řadu vozidla (např. sportovní vs. off-road).
   * **Implementace:** Rozhraní `CarPartsFactory` s metodami `createEngine()` a `createSuspension()`. Konkrétní továrny (`SportsCarFactory`, `OffRoadCarFacotry`) vracejí odpovídající typy motorů a podvozků, aby nedocházelo k míchání nekomatibilních dílů.

2. **Builder (`CarBuilder`)**
    * **Účel:** Umožňuje postupné a přehledné sestavování objektu `Car` z vybraných komponent a doplňkových parametrů.
    * **Implementace** Třída `CarBuilder` využívá řetězení metod (fluent interface) pro nastavení vlastností (název, motor, podvozek, barva, GPS). Po dokončení konfigurace metoda `build()` vytvoří a vrátí finální objekt `Car`.

---

### Cvičení 2: Structural Patterns

V rámci druhého cvičení byla aplikována rozšíření a integrace pomocí dvou strukturálních návrhových vzorů:

1. **Decorator (`CarDecorator`)**
   * **Účel:** Umožňuje dynamické přidávání příplatkové výbavy k existujícímu vozidlu (např. prémiová audia) bez nutnosti měnit základní třídu `Car` nebo vytváŕet složitou hirearchii podtříd.
   * **Implementace:** Společné rozhraní `CarComponent` implementované jak samotným vozidlem (`Car`), tak abstraktním dekorátorem (`CarDecorator`). Konkrétní dekorátory (`PremiumAudioDecorator`, `SportSpoilerDecorator`) obalují komponentu, rozšiřují popis a navyšují celkovou cenu.
   
2. **Adapter (`RegistryAdapter`)**
   * **Účel:** Slouží k propojení moderního objektového modelu aplikace (`Car`) se starším, neměnným externím systémem pro registraci vozidel (`OldRegistrySystem`).
   * **Implementace:** Rozhraní `RegistryTarget` definuje jednotné očekávané chování. Třída `RegistryAdapter` přebírá volání z aplikace, adaptuje data z objektu `Car` na formát požadovaný starým systémem a předává je k registraci.

---

### Cvičení 3: Behavioral Patterns (Řetěz kontrol a příkazy)

V rámci třetího cvičení bylo zpracování registrace rozšířeno o dva behaviorální návrhové vzory:

1. **Chain of Responsibility (`ConfigurationCheckHandler`)**
   * **Účel:** Rozděluje validaci vozidla a údajů o majiteli před registrací do posloupnosti samostatných kontrolních kroků.
   * **Implementace:** Abstraktní třída `ConfigurationCheckHandler` řetězí jednotlivé kontroly (`CarConfigurationHandler`, `OwnerValidationHandler`) a postupně spouští jejich ověření.

2. **Command (`Command`, `RegisterCarCommand`, `CommandExecutor`)**
   * **Účel:** Zapouzdřuje akci registrace vozidla včetně jejích vstupních dat a kontrol do samostatného objektu příkazu.
   * **Implementace:** Rozhraní `Command` s metodou `execute()`, konkrétní příkaz `RegisterCarCommand` (využívající `ConfigurationCheckHandler` a `RegistryTarget`) a spouštěč `CommandExecutor`.

---

### Cvičení 4: Behavioral Patterns (Návrat stavu a pozorování události)

V rámci čtvrtého a závěrečného cvičení byla přidána podpora návratu rozpracované výbavy a reakce na události v aplikaci:

1. **Memento (`ConfigurationMemento`, `ConfigurationOriginator`, `ConfigurationHistory`)**
   * **Účel:** Umožňuje uložit snímek rozpracované konfigurace výbavy a vrátit se o krok zpět bez narušení zapouzdření.
   * **Implementace:** Snímek stavu `ConfigurationMemento`, správce aktuálního stavu `ConfigurationOriginator` a zásobník historie `ConfigurationHistory`.

2. **Observer (`CarEventPublisher`, `CarEventListener`, `ConsoleAuditListener`)**
   * **Účel:** Umožňuje reagovat na klíčové události (dokončení konfigurace, registrace vozu) přes nezávislé odběratele.
   * **Implementace:** Rozhraní `CarEventListener`, vydavatel události `CarEventPublisher` a konkrétní posluchač `ConsoleAuditListener`.

---

## Stav cvičení

Všechna čtyři plánovaná cvičení v rámci předmětu KNAV jsou dokončena.