# DOOnjons et Dragons 🐉

[English version below](#english-version)

## 🎲 Description

**DOOnjons et Dragons** est une application Java développée dans le cadre d'un projet universitaire. Il s'agit d'un jeu de rôle tour par tour inspiré de D&D, où des joueurs incarnent des personnages qui affrontent des monstres dans une série de donjons.

## 👥 Équipe de développement

- **Andy PHAN** ([@cestlelheure](https://github.com/cestlelheure))
- **Adrien THIERRY**

## 🎮 Règles du jeu

### Objectif
Les joueurs doivent éliminer tous les monstres de trois donjons successifs. Si un seul personnage meurt, l'équipe perd la partie.

### Personnages
Chaque joueur crée un personnage en choisissant :
- **Un nom**
- **Une race** : Humain, Nain, Elfe ou Halfelin
- **Une classe** : Guerrier, Clerc, Magicien ou Roublard

Chaque personnage possède des caractéristiques (points de vie, force, dextérité, vitesse, initiative) et peut s'équiper d'armes et d'armures.

### Système de combat
Le combat se déroule au tour par tour :
- L'ordre des tours est déterminé par un jet d'initiative (1d20 + initiative)
- Chaque tour, un personnage peut effectuer jusqu'à 3 actions parmi :
  - Se déplacer
  - Attaquer
  - S'équiper
  - Ramasser un équipement

Les attaques sont résolues avec des jets de dés (1d20 + modificateurs) comparés à la classe d'armure de la cible.

## 🛠️ Technologies utilisées

- **Langage** : Java
- **Modélisation** : UML (PlantUML)
- **Gestion de version** : Git

## 📁 Structure du projet

```
.
├── README.md
├── .gitignore
├── src/
│   ├── Main.java
│   └── ...
└── uml/
    ├── semaine1.puml
    └── ...
```

## 🚀 Installation et exécution

### Prérequis
- Java JDK 11 ou supérieur
- Un IDE Java (IntelliJ IDEA, Eclipse, VS Code, etc.)

### Compilation et exécution
```bash
# Compiler le projet
javac -d bin src/**/*.java

# Exécuter le jeu
java -cp bin Main
```

## 📖 Documentation

Les diagrammes UML du projet sont disponibles dans le dossier `uml/` et sont mis à jour chaque semaine.

## 🎯 État du projet

Ce projet est développé en deux phases sur 5 semaines dans le cadre d'un cours universitaire. Les rendus hebdomadaires sont effectués via des branches `rendu<numéro>`.

## 📝 Licence

Projet académique réalisé à l'Université de Strasbourg.

---

# English Version

## 🎲 Description

**DOOnjons et Dragons** is a Java application developed as part of a university project. It's a turn-based role-playing game inspired by D&D, where players embody characters who face monsters in a series of dungeons.

## 👥 Development Team

- **Andy PHAN** ([@cestlelheure](https://github.com/cestlelheure))
- **Adrien THIERRY**

## 🎮 Game Rules

### Objective
Players must eliminate all monsters from three successive dungeons. If a single character dies, the team loses the game.

### Characters
Each player creates a character by choosing:
- **A name**
- **A race**: Human, Dwarf, Elf, or Halfling
- **A class**: Warrior, Cleric, Wizard, or Rogue

Each character has characteristics (hit points, strength, dexterity, speed, initiative) and can equip weapons and armor.

### Combat System
Combat takes place turn by turn:
- Turn order is determined by an initiative roll (1d20 + initiative)
- Each turn, a character can perform up to 3 actions among:
  - Move
  - Attack
  - Equip
  - Pick up equipment

Attacks are resolved with dice rolls (1d20 + modifiers) compared to the target's armor class.

## 🛠️ Technologies Used

- **Language**: Java
- **Modeling**: UML (PlantUML)
- **Version Control**: Git

## 📁 Project Structure

```
.
├── README.md
├── .gitignore
├── src/
│   ├── Main.java
│   └── ...
└── uml/
    ├── semaine1.puml
    └── ...
```

## 🚀 Installation and Execution

### Prerequisites
- Java JDK 11 or higher
- A Java IDE (IntelliJ IDEA, Eclipse, VS Code, etc.)

### Compilation and Execution
```bash
# Compile the project
javac -d bin src/**/*.java

# Run the game
java -cp bin Main
```

## 📖 Documentation

UML diagrams of the project are available in the `uml/` folder and are updated weekly.

## 🎯 Project Status

This project is being developed in two phases over 5 weeks as part of a university course. Weekly submissions are made via `rendu<number>` branches.

## 📝 License

Academic project carried out at the University of Strasbourg.
