# TP6 - Gestion des produits avec SQLite

## Présentation

Cette application Android permet de gérer des produits avec une base de données SQLite locale. Chaque produit possède un identifiant, un nom et un prix. L'application permet d'ajouter un produit, d'afficher la liste, de consulter ses détails, de le modifier et de le supprimer.

## Objectifs

- Créer la base de données `productManager` et la table `produit`.
- Utiliser `SQLiteOpenHelper` pour créer et gérer la base.
- Représenter un produit avec la classe modèle `Produit`.
- Effectuer les opérations d'ajout, de lecture, de modification et de suppression.
- Afficher les produits avec une `ListView` et un `SimpleCursorAdapter`.
- Ouvrir l'écran de détail en sélectionnant un produit.

## Structure de la table

| Colonne | Type | Description |
|---|---|---|
| `_id` | INTEGER | Identifiant du produit |
| `nom` | TEXT | Nom du produit |
| `prix` | REAL | Prix du produit |

## Captures du code

Ajouter les captures correspondantes dans le dossier `captures/`.

### Base de données - `Helper.java`

![Code de Helper.java](captures/code-helper.png)

### Modèle - `Produit.java`

![Code de Produit.java](captures/code-produit.png)

### Écran d'ajout - `MainActivity.java` et `activity_main.xml`

![Code de MainActivity.java](captures/code-main-activity.png)

![Interface activity_main.xml](captures/code-activity-main.png)

### Liste des produits - `listeProduit.java` et `activity_liste_produit.xml`

![Code de listeProduit.java](captures/code-liste-produit.png)

![Interface activity_liste_produit.xml](captures/code-activity-liste-produit.png)

### Élément de la liste - `item.xml`

![Interface item.xml](captures/code-item.png)

### Détail d'un produit - `DetailProduit.java` et `activity_detail_produit.xml`

![Code de DetailProduit.java](captures/code-detail-produit.png)

![Interface activity_detail_produit.xml](captures/code-activity-detail-produit.png)

## Résultat final

### Formulaire d'ajout d'un produit

![Résultat final - ajout d'un produit](captures/resultat-ajout.png)

### Liste des produits enregistrés

![Résultat final - liste des produits](captures/resultat-liste.png)

### Détail, modification et suppression

![Résultat final - détail d'un produit](captures/resultat-detail.png)

## Organisation des captures

Créer le dossier `captures/` à la racine du projet et y placer les captures en utilisant les noms indiqués dans ce README. Remplacer les images d'exemple par les captures réelles du code et de l'application exécutée.

```text
captures/
├── code-helper.png
├── code-produit.png
├── code-main-activity.png
├── code-activity-main.png
├── code-liste-produit.png
├── code-activity-liste-produit.png
├── code-item.png
├── code-detail-produit.png
├── code-activity-detail-produit.png
├── resultat-ajout.png
├── resultat-liste.png
└── resultat-detail.png
```

## Lancement de l'application

1. Ouvrir le projet dans Android Studio.
2. Lancer l'application sur un émulateur ou un appareil Android.
3. Saisir le nom et le prix d'un produit, puis appuyer sur **Ajouter Produit**.
4. Vérifier que le produit apparaît dans la liste.
5. Sélectionner un produit pour ouvrir ses détails.
6. Essayer les fonctions **Modifier** et **Supprimer**.

## Auteur

- Nom et prénom : à compléter
- Filière / groupe : LSI3
- Année universitaire : 2026-2027
