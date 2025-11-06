package com.jarak.myapplicationjarak;

import androidx.appcompat.app.AppCompatActivity;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.view.View;
import android.widget.Toast;
import java.util.Collections;
import java.util.ArrayList;

public class JuegoRompecabezas extends AppCompatActivity {

    private GridLayout grid;
    private ArrayList<Integer> piezas;
    private MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rompecabezas);

        grid = findViewById(R.id.gridRompecabezas);
        mediaPlayer = MediaPlayer.create(this, R.raw.win_sound);

        cargarPiezas();
        mostrarPiezas();
    }

    private void cargarPiezas() {
        piezas = new ArrayList<>();
        piezas.add(R.drawable.canguro);
        piezas.add(R.drawable.cerezas);
        piezas.add(R.drawable.blue);
        piezas.add(R.drawable.cero);
        Collections.shuffle(piezas);
    }

    private void mostrarPiezas() {
        grid.removeAllViews();
        for (int i = 0; i < piezas.size(); i++) {
            ImageView image = new ImageView(this);
            image.setImageResource(piezas.get(i));
            image.setPadding(8,8,8,8);
            image.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Toast.makeText(JuegoRompecabezas.this, "¡Buen trabajo!", Toast.LENGTH_SHORT).show();
                    mediaPlayer.start();
                }
            });
            grid.addView(image);
        }
    }
}
