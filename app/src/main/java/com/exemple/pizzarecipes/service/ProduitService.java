package com.exemple.pizzarecipes.service;

import com.exemple.pizzarecipes.R;
import com.exemple.pizzarecipes.classes.Produit;
import com.exemple.pizzarecipes.dao.IDao;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProduitService implements IDao<Produit> {

    private static ProduitService INSTANCE;
    private final List<Produit> data = new ArrayList<>();

    private ProduitService() {
        initiate();
    }

    public static ProduitService getInstance() {
        if (INSTANCE == null) INSTANCE = new ProduitService();
        return INSTANCE;
    }

    private void initiate() {
        data.add(new Produit("PIZZA VOLCANO", 12.90,
                R.mipmap.pizza1, "25 min",
                "- Pâte épicée au piment\n- Sauce tomate piquante\n- Pepperoni caliente\n- Jalapeños frais\n- Chorizo grillé\n- Fromage pepper jack\n- Oignons rouges\n- Sauce sriracha",
                "Une explosion de saveurs pour les amateurs de sensations fortes !",
                "STEP 1: Pétrir la pâte avec du piment en poudre\nSTEP 2: Étaler la sauce tomate infusée au habanero\nSTEP 3: Disposer le pepperoni et le chorizo\nSTEP 4: Ajouter les jalapeños et oignons\nSTEP 5: Saupoudrer de fromage pepper jack\nSTEP 6: Arroser de sauce sriracha avant cuisson\nSTEP 7: Enfourner 25 min à 230°C"));

        data.add(new Produit("PIZZA FORESTIÈRE", 14.50,
                R.mipmap.pizza2, "30 min",
                "- Crème de cèpes\n- Mélange de champignons (shiitake, pleurotes, girolles)\n- Lardons fumés\n- Noisettes concassées\n- Thym frais\n- Mozzarella di bufala\n- Huile de truffe",
                "Un voyage en forêt avec des saveurs boisées et raffinées.",
                "STEP 1: Préparer une crème aux cèpes maison\nSTEP 2: Faire revenir les champignons au beurre\nSTEP 3: Étaler la crème sur la pâte\nSTEP 4: Ajouter les champignons et lardons\nSTEP 5: Parsemer de noisettes et thym\nSTEP 6: Ajouter la mozzarella en morceaux\nSTEP 7: Cuire 25 min puis ajouter un filet d'huile de truffe"));

        data.add(new Produit("PIZZA OCEAN BLUE", 16.90,
                R.mipmap.pizza3, "20 min",
                "- Sauce blanche aux algues\n- Creuses sauvages\n- Calamars grillés\n- Moules marinières\n- Anchois\n- Câpres\n- Zeste de citron\n- Persil frais\n- Parmesan",
                "Toute la fraîcheur de la mer sur une pâte croustillante.",
                "STEP 1: Préparer une sauce blanche aux algues nori\nSTEP 2: Précuire les fruits de mer à la plancha\nSTEP 3: Étaler la sauce sur la pâte\nSTEP 4: Disposer tous les fruits de mer\nSTEP 5: Ajouter les câpres et le zeste de citron\nSTEP 6: Saupoudrer de parmesan\nSTEP 7: Cuire 20 min à 220°C\nSTEP 8: Ajouter le persil frais à la sortie du four"));

        data.add(new Produit("PIZZA ORIENT EXPRESS", 13.50,
                R.mipmap.pizza4, "28 min",
                "- Sauce curry-coco\n- Poulet tandoori\n- Poivrons confits\n- Oignons caramélisés\n- Noix de cajou\n- Coriandre fraîche\n- Fromage paneer\n- Jus de citron vert",
                "Une fusion explosive entre l'Italie et l'Asie.",
                "STEP 1: Mariner le poulet au tandoori 2h\nSTEP 2: Préparer une sauce curry lait de coco\nSTEP 3: Étaler la sauce sur la pâte\nSTEP 4: Ajouter le poulet en lamelles\nSTEP 5: Répartir poivrons et oignons\nSTEP 6: Parsemer de noix de cajou concassées\nSTEP 7: Ajouter le paneer en dés\nSTEP 8: Cuire 25 min puis ajouter coriandre et citron"));

        data.add(new Produit("PIZZA CHOCOLAT FOU", 11.90,
                R.mipmap.pizza5, "18 min",
                "- Pâte sucrée à la vanille\n- Crème pâtissière\n- Chocolat noir 70%\n- Chocolat blanc\n- Éclats de noisettes\n- Framboises fraîches\n- Sucre glace\n- Menthe verte",
                "Une pizza dessert incroyablement gourmande !",
                "STEP 1: Étaler la pâte sucrée finement\nSTEP 2: Garnir de crème pâtissière\nSTEP 3: Disposer les deux types de chocolat\nSTEP 4: Ajouter les framboises\nSTEP 5: Saupoudrer de noisettes\nSTEP 6: Cuire 15 min à 180°C\nSTEP 7: Saupoudrer de sucre glace\nSTEP 8: Décorer avec des feuilles de menthe"));

        data.add(new Produit("PIZZA FARMER'S", 15.90,
                R.mipmap.pizza6, "35 min",
                "- Sauce tomate du jardin\n- Confit de canard\n- Pommes de terre grenaille\n- Lard fumé\n- Champignons de Paris\n- Oignons nouveaux\n- Ail confit\n- Roquefort\n- Persillade",
                "La pizza du terroir, généreuse et authentique.",
                "STEP 1: Effilocher le confit de canard\nSTEP 2: Précuire les pommes de terre à l'eau\nSTEP 3: Étaler la sauce tomate maison\nSTEP 4: Disposer le canard et le lard\nSTEP 5: Ajouter les pommes de terre coupées\nSTEP 6: Répartir champignons et oignons\nSTEP 7: Émietter le roquefort\nSTEP 8: Cuire 30 min puis ajouter la persillade"));

        data.add(new Produit("PIZZA SUNRISE", 12.50,
                R.mipmap.pizza7, "20 min",
                "- Crème d'avocat\n- Saumon fumé\n- Œufs pochés\n- Avocat frais\n- Aneth\n- Ciboulette\n- Fromage frais\n- Jus de citron\n- Baies roses",
                "La pizza idéale pour un brunch chic et healthy.",
                "STEP 1: Préparer une crème d'avocat au citron\nSTEP 2: Étaler la crème sur la pâte\nSTEP 3: Disposer le saumon en rosace\nSTEP 4: Pocher les œufs séparément\nSTEP 5: Ajouter les œufs après cuisson\nSTEP 6: Parsemer d'avocat en dés\nSTEP 7: Ajouter fromage frais et herbes\nSTEP 8: Cuire 18 min puis ajouter baies roses"));

        data.add(new Produit("PIZZA TEXAS BBQ", 14.90,
                R.mipmap.pizza8, "30 min",
                "- Sauce barbecue texane\n- Boeuf effiloché (brisket)\n- Bacon crispy\n- Oignons frits\n- Cornichons sucrés\n- Cheddar fumé\n- Sauce ranch\n- Coriandre",
                "La pizza qui sent bon le rodéo et le grill !",
                "STEP 1: Faire confire le brisket 6h avant\nSTEP 2: Étaler généreusement la sauce BBQ\nSTEP 3: Ajouter le bœuf effiloché\nSTEP 4: Parsemer de bacon croustillant\nSTEP 5: Ajouter les oignons frits\nSTEP 6: Disposer les cornichons\nSTEP 7: Saupoudrer de cheddar fumé\nSTEP 8: Cuire 25 min puis arroser de ranch\nSTEP 9: Ajouter la coriandre fraîche"));

        data.add(new Produit("PIZZA ANDALOUSE", 13.90,
                R.mipmap.pizza9, "22 min",
                "- Sauce tomate épicée\n- Chorizo ibérique\n- Jamón serrano\n- Manchego\n- Poivrons grillés\n- Olives vertes\n- Oignon doux\n- Piment d'Espelette\n- Huile d'olive vierge",
                "Les saveurs ensoleillées de l'Espagne sur une pizza.",
                "STEP 1: Étaler la sauce tomate au piment\nSTEP 2: Disposer le chorizo en rondelles\nSTEP 3: Ajouter le jamón en fines lamelles\nSTEP 4: Répartir les poivrons grillés\nSTEP 5: Parsemer d'olives et oignons\nSTEP 6: Râper le manchego\nSTEP 7: Saupoudrer de piment d'Espelette\nSTEP 8: Cuire 22 min à 210°C\nSTEP 9: Ajouter un filet d'huile d'olive"));

        data.add(new Produit("PIZZA ALPINE", 15.50,
                R.mipmap.pizza10, "28 min",
                "- Crème montagnarde\n- Reblochon\n- Pommes de terre\n- Lardons fumés\n- Oignons confits\n- Poivre noir\n- Noix de muscade\n- Ciboulette",
                "Une pizza qui réchauffe le cœur comme un bon feu de cheminée.",
                "STEP 1: Précuire les pommes de terre en rondelles\nSTEP 2: Étaler la crème à la muscade\nSTEP 3: Disposer les pommes de terre\nSTEP 4: Ajouter les lardons et oignons confits\nSTEP 5: Déposer le reblochon en gros cubes\nSTEP 6: Poivrer généreusement\nSTEP 7: Cuire 25 min à 200°C\nSTEP 8: Ajouter la ciboulette ciselée avant de servir"));
    }


    @Override
    public Produit create(Produit p) {
        data.add(p);
        return p;
    }

    @Override
    public Produit update(Produit p) {
        for (int i = 0; i < data.size(); i++) {
            if (data.get(i).getId() == p.getId()) {
                data.set(i, p);
                return p;
            }
        }
        return null;
    }

    @Override
    public boolean delete(long id) {
        for (int i = 0; i < data.size(); i++) {
            if (data.get(i).getId() == id) {
                data.remove(i);
                return true;
            }
        }
        return false;
    }

    @Override
    public Produit findById(long id) {
        for (Produit p : data) if (p.getId() == id) return p;
        return null;
    }

    @Override
    public List<Produit> findAll() {
        return Collections.unmodifiableList(data);
    }
}