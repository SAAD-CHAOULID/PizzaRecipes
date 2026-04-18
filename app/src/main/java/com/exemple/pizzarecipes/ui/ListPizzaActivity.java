package com.exemple.pizzarecipes.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.exemple.pizzarecipes.R;
import com.exemple.pizzarecipes.adapter.PizzaAdapter;
import com.exemple.pizzarecipes.classes.Produit;
import com.exemple.pizzarecipes.service.ProduitService;
import com.exemple.pizzarecipes.ui.PizzaDetailActivity;

import java.util.List;

public class ListPizzaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);

        ListView lv = findViewById(R.id.maListeDePizzas);
        List<Produit> pizzas = ProduitService.getInstance().findAll();

        lv.setAdapter(new PizzaAdapter(this, pizzas));

        lv.setOnItemClickListener((parent, view, pos, id) -> {
            Intent it = new Intent(this, PizzaDetailActivity.class);
            it.putExtra("pizza_id", id);
            startActivity(it);
        });
    }
}