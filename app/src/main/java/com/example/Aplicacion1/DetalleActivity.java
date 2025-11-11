package com.example.Aplicacion1;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetalleActivity extends AppCompatActivity {

    ImageView imagenDetalle;
    TextView tituloDetalle;
    TextView contenidoDetalle;
    Button botonVolver;


    private MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle);


        imagenDetalle = findViewById(R.id.imagenDetalle);
        tituloDetalle = findViewById(R.id.tituloDetalle);
        contenidoDetalle = findViewById(R.id.contenidoDetalle);
        botonVolver = findViewById(R.id.botonVolver);


        mediaPlayer = MediaPlayer.create(this, R.raw.uefa_musica);
        if (mediaPlayer != null) {
            mediaPlayer.setLooping(true);
            mediaPlayer.start();
        }

        Encapsulador itemRecibido = (Encapsulador) getIntent().getSerializableExtra("ITEM_DETALLE");


        if (itemRecibido != null) {
            imagenDetalle.setImageResource(itemRecibido.get_idimagen());
            tituloDetalle.setText(itemRecibido.get_textoTitulo());
            contenidoDetalle.setText(itemRecibido.get_textoContenido());
        }


        botonVolver.setOnClickListener(v -> {
            finish();
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
        }
    }
}