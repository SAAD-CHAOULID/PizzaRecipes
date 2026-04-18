package com.exemple.pizzarecipes.ui;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.exemple.pizzarecipes.R;
import com.exemple.pizzarecipes.classes.Produit;
import com.exemple.pizzarecipes.service.ProduitService;

public class PizzaDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pizza_detail);

        long pizzaId = getIntent().getLongExtra("pizza_id", -1);
        Produit pizza = ProduitService.getInstance().findById(pizzaId);

        ImageView img = findViewById(R.id.image);
        TextView title = findViewById(R.id.titre);
        TextView meta = findViewById(R.id.meta);
        TextView ingredients = findViewById(R.id.ingredients);
        TextView desc = findViewById(R.id.desc);
        TextView steps = findViewById(R.id.steps);

        if (pizza != null) {
            img.setImageResource(pizza.getImageRes());
            title.setText(pizza.getNom());
            meta.setText(pizza.getDuree() + " • " + pizza.getPrix() + " €");
            ingredients.setText(pizza.getIngredients());
            desc.setText(pizza.getDescription());
            steps.setText(pizza.getEtapes());
        } else {
            title.setText("Pizza introuvable !");
        }
    }
}