# Stylix — Gestion Salon de Coiffure

Application desktop Java (Swing + MySQL) pour la gestion d'un salon de coiffure à Douala.

## Structure du projet

```
src/main/java/com/stylix/
├── Main.java                        ← Point d'entrée
├── model/
│   ├── Utilisateur.java
│   └── Session.java
├── ui/
│   ├── LoginFrame.java              ← Écran 01 : Connexion
│   ├── MainFrame.java               ← Fenêtre principale + navigation
│   ├── Sidebar.java                 ← Barre latérale persistante
│   └── panels/
│       ├── DashboardPanel.java      ← Écran 02 : Tableau de bord
│       ├── CaissePanel.java         ← Écran 03 : Caisse / POS
│       ├── AgendaPanel.java         ← Écran 04 : Agenda RDV
│       ├── StockPanel.java          ← Écran 05 : Stock
│       ├── PersonnelPanel.java      ← Écran 06 : Personnel
│       └── RapportsPanel.java       ← Écran 07 : Rapports
└── util/
    ├── Theme.java                   ← Palette couleurs & polices
    └── UIFactory.java               ← Composants réutilisables
```

## Lancement dans IntelliJ

### Prérequis
- IntelliJ IDEA (Community ou Ultimate)
- JDK 11 ou supérieur
- Maven (intégré à IntelliJ)

### Étapes
1. **Ouvrir** le projet : `File → Open` → sélectionner le dossier `raph/`
2. IntelliJ détecte automatiquement le `pom.xml` Maven
3. Cliquer **Load Maven Project** si demandé
4. Aller dans `src/main/java/com/stylix/Main.java`
5. Clic droit → **Run 'Main.main()'**

### Sans Maven (compilation directe)
```bash
find src -name "*.java" > sources.txt
javac -d out @sources.txt
java -cp out com.stylix.Main
```

## Identifiants de démonstration
| Rôle    | Login            | Mot de passe |
|---------|------------------|--------------|
| Gérant  | gerant_principal | (n'importe)  |
| Employé | employe          | (n'importe)  |

## Connexion MySQL (à configurer)
Modifier `src/main/java/com/stylix/dao/DatabaseConfig.java` :
```java
static final String URL  = "jdbc:mysql://localhost:3306/stylix";
static final String USER = "root";
static final String PASS = "votre_mot_de_passe";
```

## Charte graphique
- **Aubergine** `#3B1A3A` — couleur principale
- **Or** `#C9963A` — accent, validation
- **Crème** `#FAF5EE` — fond des cartes
- **Typographies** — Cormorant Garamond (titres) / DM Sans (corps)
