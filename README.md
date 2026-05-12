# Compteur de Mots - Java

Petit programme Java permettant de lire un fichier texte et compter le nombre total de mots qu’il contient.

---

# Fonctionnalités

- Lecture d’un fichier texte
- Lecture ligne par ligne
- Comptage des mots
- Gestion des erreurs si le fichier n’existe pas
- Utilisation de `Scanner` et `File`

---

# Structure du projet

```text
Main.java
test.txt
```

---

# Description du programme

Le programme :
1. ouvre un fichier texte,
2. lit son contenu ligne par ligne,
3. découpe chaque ligne en mots,
4. compte le nombre total de mots,
5. affiche le résultat final.

---

# Importations utilisées

```java
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
```

---

## `File`

Permet de représenter un fichier.

---

## `Scanner`

Permet de lire le contenu du fichier.

---

## `FileNotFoundException`

Exception déclenchée si le fichier n’existe pas.

---

# Variable principale

```java
int nbTotalDeMot = 0;
```

Cette variable stocke le nombre total de mots trouvés dans le fichier.

---

# Création du fichier

```java
File file = new File("test.txt");
```

## Fonctionnement

Crée un objet représentant le fichier :

```text
test.txt
```

Le fichier doit se trouver dans le même dossier que le programme.

---

# Lecture du fichier

```java
Scanner scanner = new Scanner(file);
```

Le scanner lit le contenu du fichier.

---

# Boucle principale

```java
while (scanner.hasNextLine())
```

## Fonctionnement

La boucle continue tant qu’il reste des lignes à lire dans le fichier.

---

# Lecture d’une ligne

```java
String line = scanner.nextLine();
```

Lit une ligne complète du fichier.

---

# Suppression des espaces inutiles

```java
line.trim()
```

## Rôle

Supprime :
- les espaces au début,
- les espaces à la fin.

---

# Vérification d’une ligne vide

```java
if (!line.trim().isEmpty())
```

## Fonctionnement

Cette condition vérifie que la ligne n’est pas vide.

---

# Découpage des mots

```java
String[] words = line.trim().split(" ");
```

## Fonctionnement

La méthode :

```java
split(" ")
```

découpe la ligne en plusieurs mots grâce aux espaces.

---

# Comptage des mots

```java
nbTotalDeMot += words.length;
```

## Explication

```java
words.length
```

représente le nombre de mots trouvés dans la ligne.

Puis :

```java
+=
```

ajoute ce nombre au total général.

---

# Fermeture du scanner

```java
scanner.close();
```

Permet de libérer les ressources utilisées par le scanner.

---

# Affichage du résultat

```java
System.out.println("Nombre total de mots : " + nbTotalDeMot);
```

Affiche le nombre total de mots présents dans le fichier.

---

# Gestion des erreurs

```java
catch (FileNotFoundException e)
```

## Fonctionnement

Ce bloc s’exécute si le fichier :

```text
test.txt
```

n’est pas trouvé.

---

# Message d’erreur

```java
System.out.println("Fichier non trouvé !");
```

---

# Exemple de fichier `test.txt`

```text
Bonjour tout le monde
Java est intéressant
```

---

# Résultat

```text
Nombre total de mots : 6
```

---

# Concepts Java utilisés

- Variables
- Conditions
- Boucles `while`
- Tableaux
- Chaînes de caractères (`String`)
- Méthodes (`split`, `trim`)
- Gestion des exceptions
- Lecture de fichiers
- `Scanner`
- `File`

---

# Améliorations possibles

- Compter les caractères
- Compter les lignes
- Ignorer les ponctuations
- Compter les mots uniques
- Lire plusieurs fichiers
- Ajouter une interface graphique

---

# Auteur
Ouattara Cheick Tydiane Othniel 

Projet Java débutant pour apprendre :
- la lecture de fichiers,
- les boucles,
- les chaînes de caractères,
- et la gestion des exceptions.
