package com.exemple.pizzarecipes.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.exemple.pizzarecipes.R;
import com.exemple.pizzarecipes.classes.Produit;

import java.util.List;

public class PizzaAdapter extends BaseAdapter {

    private final Context context;
    private final List<Produit> pizzaList;

    public PizzaAdapter(Context context, List<Produit> pizzaList) {
        this.context = context;
        this.pizzaList = pizzaList;
    }

    @Override
    public int getCount() {
        return pizzaList.size();
    }

    @Override
    public Object getItem(int position) {
        return pizzaList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return pizzaList.get(position).getId();
    }

    @Override
    public View getView(int position, View recycledView, ViewGroup parent) {

        if (recycledView == null) {
            recycledView = LayoutInflater.from(context)
                    .inflate(R.layout.item_pizza, parent, false);
        }

        Produit currentPizza = pizzaList.get(position);

        ImageView pizzaImage = recycledView.findViewById(R.id.imagePizza);
        TextView pizzaName = recycledView.findViewById(R.id.nomPizza);
        TextView pizzaInfo = recycledView.findViewById(R.id.tempsPizza);

        pizzaImage.setImageResource(currentPizza.getImageRes());
        pizzaName.setText(currentPizza.getNom());
        pizzaInfo.setText(currentPizza.getDuree() + " • " + currentPizza.getPrix() + " €");

        return recycledView;
    }
}