


# Pizza Recipes - Application Android

Une application Android complète pour découvrir et explorer des recettes de pizzas. Parfait pour les amateurs de pizza qui veulent trouver l'inspiration !


https://github.com/user-attachments/assets/cabd7274-ab8e-4ac2-bae0-ad164ff6ad0e



# Aperçu

L'application permet de :
- Parcourir une liste de pizzas avec images et prix
- Voir les détails complets de chaque pizza (ingrédients, description, étapes)
- Interface utilisateur moderne et intuitive

# Captures d'écran

| Écran Splash | Liste des pizzas | Détails d'une pizza |
|--------------|------------------|---------------------|
| (Ajoute tes captures ici) | (Ajoute tes captures ici) | (Ajoute tes captures ici) |

# Technologies utilisées

- **Langage** : Java
- **Framework** : Android SDK
- **Architecture** : Pattern DAO (Data Access Object)
- **Stockage** : Mémoire vive (ArrayList)
- **UI** : XML, ListView, BaseAdapter personnalisé

# 📁 Structure du projet
app/src/main/java/com/exemple/pizzarecipes/
├── adapter/
│ └── PizzaAdapter.java # Adaptateur pour la liste des pizzas
├── classes/
│ └── Produit.java # Modèle Pizza
├── dao/
│ └── IDao.java # Interface générique DAO
├── service/
│ └── ProduitService.java # Service (Singleton) avec données
└── ui/
├── SplashActivity.java # Écran de bienvenue
├── ListPizzaActivity.java # Écran de liste
└── PizzaDetailActivity.java # Écran de détail

##  Fonctionnalités

### ✅ Écran Splash
- Affichage pendant 2 secondes
- Logo et titre de l'application
- Transition automatique vers la liste

### ✅ Liste des pizzas
- Affichage de toutes les pizzas disponibles
- Image, nom, prix et temps de préparation
- Clic sur une pizza pour voir les détails

### ✅ Détail d'une pizza
- Image en grand format
- Nom, prix et temps
- Liste des ingrédients
- Description complète
- Étapes de préparation
