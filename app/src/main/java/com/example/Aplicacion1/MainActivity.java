package com.example.Aplicacion1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.SearchView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ListView lista;
    private TextView texto;
    private Button botonSalir;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        lista = findViewById(R.id.lista_principal);
        texto = findViewById(R.id.texto_info);
        botonSalir = findViewById(R.id.botonSalir);


        ArrayList<Encapsulador> datos = new ArrayList<Encapsulador>();
        datos.add(new Encapsulador(R.drawable.barca, "Barcelona FC", "", false));
        datos.add(new Encapsulador(R.drawable.real, "Real Madrid", "", false));
        datos.add(new Encapsulador(R.drawable.bayer, "Bayern Munich", "", false));
        datos.add(new Encapsulador(R.drawable.city, "Manchester City", "", false));
        datos.add(new Encapsulador(R.drawable.liver, "Liverpool", "", false));
        datos.add(new Encapsulador(R.drawable.psg, "PSG", "", false));
        datos.add(new Encapsulador(R.drawable.arsenal, "Arsenal", "", false));
        datos.add(new Encapsulador(R.drawable.atletico_madrid, "Atletico De Madrid", "", false));

        lista.setAdapter(new Adaptador(this, R.layout.entradas, datos) {
            @Override
            public void onEntrada(Object entradas, View view) {
                TextView texto_superior_entrada = view.findViewById(R.id.texto_titulo);
                TextView texto_inferior_entrada = view.findViewById(R.id.texto_datos);
                ImageView imagen_entrada = view.findViewById(R.id.imagen);

                texto_superior_entrada.setText(((Encapsulador) entradas).get_textoTitulo());
                texto_inferior_entrada.setText(((Encapsulador) entradas).get_textoContenido());
                imagen_entrada.setImageResource(((Encapsulador) entradas).get_idimagen());
            }
        });


        botonSalir.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, LoginActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });


        SearchView buscador = findViewById(R.id.buscador);
        final Adaptador miAdaptador = (Adaptador) lista.getAdapter();

        buscador.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                if (miAdaptador != null) {
                    miAdaptador.getFilter().filter(newText);
                }
                return true;
            }
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}