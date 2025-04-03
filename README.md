# ArchSimul_NDYCode 🖥️🔌

[![Java](https://img.shields.io/badge/Java-21-007396?logo=java)](https://openjdk.org/projects/jdk/21/)
[![Maven](https://img.shields.io/badge/Maven-3.8.6-C71A36?logo=apache-maven)](https://maven.apache.org)
[![JavaFX](https://img.shields.io/badge/JavaFX-21-008080?logo=javafx)](https://openjfx.io/)

Un simulateur de circuits logiques inspiré de Logisim, avec gestion de composants personnalisés et simulation interactive.


## ✨ Fonctionnalités

- Conception visuelle de circuits logiques
- Simulation en temps réel
- Import/export de composants (JSON/.archsimul)
- Raccourcis clavier personnalisés
- Super-composants récursifs
- Tests unitaires intégrés

## 🛠️ Prérequis

- JDK 21 ([Téléchargement](https://jdk.java.net/21/))
- Maven 3.8.6+ ([Guide d'installation](https://maven.apache.org/install.html))
- Git ([Téléchargement](https://git-scm.com/))

## 🚀 Installation & Exécution

```bash
# Cloner le dépôt
git clone https://gitlab.sorbonne-paris-nord.fr/ndy_code/archsimul_aknymd.git

# Basculer sur la branche stable
git checkout main

# Compiler et exécuter
cd ArchSimul_NDYCode
mvn clean javafx:run
```

## 🧩 Structure du projet

```bash
.
├── src/main
│   ├── java/archsimul_aknymd
│   │   ├── circuit    # Composants de base (Portes, Fils, Circuits)
│   │   ├── fich       # Persistance (Sauvegarde/Chargement)
│   │   ├── ihm        # Gestion des raccourcis clavier
│   │   ├── logique    # Moteur de simulation
│   │   ├── rec        # Super-composants récursifs
│   │   └── ig         # Interface graphique
│   └── resources
│       ├── styles.css  # Style visuel
│       └── iconLogo.png # Logo
├── pom.xml             # Configuration Maven
└── target             # Fichiers compilés
```

## 🧪 Exécution des tests

```bash
# Lancer tous les tests unitaires
mvn test

# Exécuter un test spécifique (pour la méthode simuler)
mvn test -Dtest=Logique.Test1
```

## 📁 Gestion des fichiers

**Si vous avez un fichier .archsimul contenant un circuit sauvegardé et que vous souhaitez récupérer son résultat directement en ligne de commande (sans lancer l'interface graphique), vous pouvez utiliser la commande suivante 
:**
```bash
mvn exec:java -Dexec.mainClass="Logique.Main" -Dexec.args="chemin/vers/circuit.archsimul"
```

**Formats supportés :**
- `.archsimul` (format binaire personnalisé)
- `.json` (composants personnalisés)

## ⚙️ Dépendances

| Bibliothèque | Version | Usage |
|--------------|---------|-------|
| JavaFX       | 21      | Interface graphique |
| Jackson      | 2.16.1  | Sérialisation JSON |
| JUnit Jupiter| 5.8.1   | Tests unitaires |

## 📚 Raccourcis Clavier

- Utilisez `Ctrl+S` pour sauvegarder rapidement
- Utilisez `Ctrl+F` pour fermer le logiciel
- Utilisez `Ctrl+D` pour supprimer un composant ou un fil sélectionné du **canvas**
- Utilisez `Ctrl+E` pour passer en mode plein écran
- Utilisez `Ctrl+R` pour réinitialiser le **canvas** (efface tous les éléments dessinés sur le canevas)

---

*Développé  par [NYD_CODE] - [2025]*
