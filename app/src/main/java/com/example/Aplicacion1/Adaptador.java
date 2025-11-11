package com.example.Aplicacion1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;


import java.util.ArrayList;

public abstract class Adaptador extends BaseAdapter implements Filterable {



    private ArrayList<Encapsulador> listaOriginal;
    private ArrayList<Encapsulador> listaFiltrada;

    private int R_layout_IdView;
    private Context contexto;
    private LayoutInflater inflater;

    public Adaptador(Context contexto, int R_layout_IdView, ArrayList<Encapsulador> entradas) {
        super();
        this.contexto = contexto;
        this.R_layout_IdView = R_layout_IdView;
        this.listaOriginal = entradas;
        this.listaFiltrada = new ArrayList<>(entradas);
        this.inflater = LayoutInflater.from(contexto);
    }

    public abstract void onEntrada(Object entrada, View view);

    @Override
    public int getCount() { return listaFiltrada.size(); }

    @Override
    public Object getItem(int posicion) { return listaFiltrada.get(posicion); }

    @Override
    public long getItemId(int posicion) { return posicion; }

    @Override
    public View getView(int posicion, View view, ViewGroup pariente) {
        View v = view;
        if (v == null) {
            v = inflater.inflate(R_layout_IdView, null);
        }

        final Encapsulador item = (Encapsulador) getItem(posicion);

        onEntrada(item, v);

        return v;
    }

    @Override
    public Filter getFilter() {
        return new Filter() {
            @Override
            protected FilterResults performFiltering(CharSequence constraint) {
                String charString = constraint.toString().toLowerCase();

                if (charString.isEmpty()) {
                    listaFiltrada = new ArrayList<>(listaOriginal);
                } else {
                    ArrayList<Encapsulador> filteredList = new ArrayList<>();
                    for (Encapsulador item : listaOriginal) {
                        if (item.get_textoTitulo().toLowerCase().contains(charString)) {
                            filteredList.add(item);
                        }
                    }
                    listaFiltrada = filteredList;
                }

                FilterResults filterResults = new FilterResults();
                filterResults.values = listaFiltrada;
                return filterResults;
            }

            @Override
            protected void publishResults(CharSequence constraint, FilterResults results) {
                listaFiltrada = (ArrayList<Encapsulador>) results.values;
                notifyDataSetChanged();
            }
        };
    }
}