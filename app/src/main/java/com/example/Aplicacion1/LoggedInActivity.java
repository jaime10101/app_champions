package com.example.Aplicacion1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.SearchView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class LoggedInActivity extends AppCompatActivity {

    private ListView lista;
    private TextView texto;
    private Button botonSalir;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_logged_in);


        lista = findViewById(R.id.lista_principal);
        texto = findViewById(R.id.texto_info);
        botonSalir = findViewById(R.id.botonSalir);


        ArrayList<Encapsulador> datos = new ArrayList<Encapsulador>();

        datos.add(new Encapsulador(R.drawable.barca, "Barcelona FC", "El Fútbol Club Barcelona es uno de los clubes más exitosos del mundo, reconocido por su estilo de juego y una era moderna espectacular, destacando el equipo del \"Sextete\" de 2009.\n" +
                "\n" +
                "A nivel nacional, es el dominador histórico de la Copa del Rey, con 32 títulos (récord).\n" +
                "\n" +
                "Posee 28 campeonatos de LaLiga y es también el club con más Supercopas de España (15).\n" +
                "\n" +
                "En el ámbito internacional, el Barça ha ganado 5 Copas de Europa / UEFA Champions League.\n" +
                "\n" +
                "Su palmarés mundial se completa con 3 Mundiales de Clubes y 5 Supercopas de Europa", false));
        datos.add(new Encapsulador(R.drawable.real, "Real Madrid", "El Real Madrid Club de Fútbol es uno de los clubes más laureados de la historia. Su palmarés destaca por un dominio sin igual en las competiciones más prestigiosas:\n" +
                "\n" +
                "A nivel internacional, es el rey absoluto de Europa con 15 Copas de Europa / UEFA Champions League, un récord histórico.\n" +
                "\n" +
                "También ostenta el récord de 8 títulos de campeón del mundo (entre Mundiales de Clubes y Copas Intercontinentales) y 5 Supercopas de Europa.\n" +
                "\n" +
                "En España, lidera el palmarés de LaLiga con 36 campeonatos (récord).\n" +
                "\n" +
                "Su vitrina nacional se completa con 20 Copas del Rey, 13 Supercopas de España y 2 Copas de la UEFA, entre otros trofeos.", false));
        datos.add(new Encapsulador(R.drawable.bayer, "Bayern Munich", "El FC Bayern Múnich es el club más exitoso y dominante en la historia del fútbol alemán, además de ser una potencia constante en Europa.\n" +
                "\n" +
                "A nivel nacional, ostenta el récord absoluto de títulos de la Bundesliga con 34 campeonatos y también el récord de Copas de Alemania (DFB-Pokal) con 20.\n" +
                "\n" +
                "En el escenario internacional, el Bayern ha ganado 6 Copas de Europa / UEFA Champions League.\n" +
                "\n" +
                "Su palmarés global se completa con 4 títulos mundiales (2 Copas Intercontinentales y 2 Mundiales de Clubes), 2 Supercopas de Europa, 1 Copa de la UEFA y 1 Recopa de Europa.", false));
        datos.add(new Encapsulador(R.drawable.city, "Manchester City", "El Manchester City ha experimentado una transformación espectacular en las últimas décadas, consolidándose como una de las grandes potencias del fútbol inglés y europeo, especialmente bajo la era de Pep Guardiola.\n" +
                "\n" +
                "A nivel nacional, su dominio reciente es notable, sumando 10 Ligas inglesas (Premier League / First Division), 7 FA Cups y un récord de 8 Copas de la Liga (EFL Cup).\n" +
                "\n" +
                "En el ámbito internacional, el club alcanzó la cima en la temporada 2022-23 al ganar su primera UEFA Champions League, como parte de un histórico Triplete.\n" +
                "\n" +
                "Tras ese éxito, conquistó 1 Mundial de Clubes y 1 Supercopa de Europa.\n" +
                "\n" +
                "En su palmarés europeo también figura 1 Recopa de Europa (ganada en 1970).", false));
        datos.add(new Encapsulador(R.drawable.liver, "Liverpool", "El Liverpool Football Club es uno de los clubes más laureados y con más historia de Inglaterra, famoso por su exitosa tradición europea y la atmósfera de su estadio, Anfield.\n" +
                "\n" +
                "A nivel internacional, es el club inglés más exitoso en Europa, habiendo ganado 6 Copas de Europa / UEFA Champions League.\n" +
                "\n" +
                "Su palmarés europeo se complementa con 3 Copas de la UEFA (actual Europa League) y 4 Supercopas de Europa.\n" +
                "\n" +
                "En el escenario mundial, ha ganado 1 Mundial de Clubes.\n" +
                "\n" +
                "En Inglaterra, ha conquistado 19 Ligas inglesas (Premier League / First Division).\n" +
                "\n" +
                "Completa su palmarés nacional con 8 FA Cups y un récord de 10 Copas de la Liga (EFL Cup).", false));
        datos.add(new Encapsulador(R.drawable.psg, "PSG", "El Paris Saint-Germain se ha consolidado como la fuerza dominante del fútbol francés, especialmente en la última década, logrando una hegemonía casi total en las competiciones nacionales.\n" +
                "\n" +
                "A nivel nacional, el PSG ostenta el récord de títulos de la Ligue 1 (Liga Francesa) con 12.\n" +
                "\n" +
                "Es el \"rey de las copas\" en Francia, poseyendo el récord de 15 Copas de Francia (Coupe de France) y el récord de 9 Copas de la Liga (Coupe de la Ligue, un torneo ya extinto).\n" +
                "\n" +
                "También es el máximo ganador del Trophée des Champions (Supercopa de Francia) con 12.\n" +
                "\n" +
                "En el ámbito internacional, su principal logro es 1 Recopa de Europa (UEFA Cup Winners' Cup), ganada en la temporada 1995-96.", false));
        datos.add(new Encapsulador(R.drawable.arsenal, "Arsenal", "El Arsenal es uno de los clubes más grandes y con más historia de Inglaterra, conocido por su exitosa trayectoria nacional y por el memorable equipo de \"Los Invencibles\" de 2004.\n" +
                "\n" +
                "A nivel nacional, es el máximo ganador de la FA Cup (Copa de Inglaterra), con un récord de 14 títulos.\n" +
                "\n" +
                "Ha ganado la Liga inglesa (Premier League / First Division) en 13 ocasiones, destacando su famosa temporada 2003-04, donde la ganó sin perder un solo partido.\n" +
                "\n" +
                "Su palmarés nacional se completa con 2 Copas de la Liga y 17 Community Shields.\n" +
                "\n" +
                "En el ámbito europeo, ha ganado 1 Recopa de Europa (1994) y 1 Copa de Ferias (1970).", false));
        datos.add(new Encapsulador(R.drawable.atletico_madrid, "Atletico De Madrid", "El Club Atlético de Madrid es uno de los clubes más históricos de España, conocido por su espíritu competitivo y una exitosa era moderna bajo el mando de Diego Simeone.\n" +
                "\n" +
                "A nivel nacional, el Atlético ha ganado 11 títulos de LaLiga (Liga Española) y 10 Copas del Rey.\n" +
                "\n" +
                "En el escenario internacional, ha forjado una gran reputación en la UEFA Europa League, ganando el título en 3 ocasiones.\n" +
                "\n" +
                "Su palmarés europeo se completa con 3 Supercopas de Europa y 1 Recopa de Europa.\n" +
                "\n" +
                "A nivel mundial, ganó 1 Copa Intercontinental en 1974.", false));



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
            Intent intent = new Intent(LoggedInActivity.this, LoginActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });


        lista.setOnItemClickListener((parent, view, position, id) -> {

            Encapsulador itemSeleccionado = (Encapsulador) parent.getItemAtPosition(position);
            Intent intent = new Intent(LoggedInActivity.this, DetalleActivity.class);
            intent.putExtra("ITEM_DETALLE", itemSeleccionado);
            startActivity(intent);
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