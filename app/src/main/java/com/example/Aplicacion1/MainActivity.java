package com.example.Aplicacion1;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.RadioButton;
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
    private RadioButton radioButton_pulsado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        lista = findViewById(R.id.lista_principal);
        texto = findViewById(R.id.texto_info);

        ArrayList<Encapsulador> datos = new ArrayList<Encapsulador>();
        datos.add(new Encapsulador(R.drawable.barcelona, "Barcelona FC", "Hijo del Real Madrid", false));
        datos.add(new Encapsulador(R.drawable.real_madrid, "Real Madrid", "MR Champions", false));
        datos.add(new Encapsulador(R.drawable.bayern, "Bayern Munich", "Famoso por la aspirina", false));
        datos.add(new Encapsulador(R.drawable.city, "Manchester City", "Los petrodolares", false));
        datos.add(new Encapsulador(R.drawable.liverpool, "Liverpool", "Nunca caminaras solo", false));

        lista.setAdapter(new Adaptador(this, R.layout.entradas, datos) {
            @Override
            public void onEntrada(Object entradas, View view) {
                //  Enlazamos los objetos del layout entrada.xml
                TextView texto_superior_entrada = view.findViewById(R.id.texto_titulo);
                TextView texto_inferior_entrada = view.findViewById(R.id.texto_datos);
                ImageView imagen_entrada = view.findViewById(R.id.imagen);
                RadioButton miRadio = view.findViewById(R.id.boton);

                //  Seteamos estos objetos con lo que ofrece el POJO
                texto_superior_entrada.setText(((Encapsulador) entradas).get_textoTitulo());
                texto_inferior_entrada.setText(((Encapsulador) entradas).get_textoContenido());
                imagen_entrada.setImageResource(((Encapsulador) entradas).get_idimagen());

                // Al RadioButton le ponemos un escuchador
                miRadio.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        // Gestiona que solo un RadioButton esté seleccionado
                        if (radioButton_pulsado != null) {
                            radioButton_pulsado.setChecked(false);
                        }
                        radioButton_pulsado = (RadioButton) v; // Guarda el nuevo RadioButton pulsado
                        radioButton_pulsado.setChecked(true);

                        // Actualiza el texto inferior de la pantalla principal
                        texto.setText("MARCA UNA OPCIÓN");
                    }
                });
            }
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    // EI POJO encapsulador de datos
    public class Encapsulador {
        //  Atributos de la clase
        private int imagen;
        private String titulo;
        private String texto;
        private boolean datol;

        //Constructor de la clase
        public Encapsulador(int idimagen, String textoTitulo, String textoContenido, boolean favorito) {
            this.imagen = idimagen;
            this.titulo = textoTitulo;
            this.texto = textoContenido;
            this.datol = favorito;
        }

        // Métodos "get" para cada atributo
        public String get_textoTitulo() {
            return titulo;
        }

        public String get_textoContenido() {
            return texto;
        }

        public int get_idimagen() {
            return imagen;
        }

        public boolean get_checkBooleano() {
            return datol;
        }
    }
}