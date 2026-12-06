
package com.filmszon.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.*;

public class MainActivity extends Activity {

    int azul = Color.rgb(8, 22, 48);
    int dorado = Color.rgb(230, 184, 74);

    LinearLayout lista;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(azul);
        getWindow().setNavigationBarColor(azul);

        ScrollView scroll = new ScrollView(this);
        LinearLayout pantalla = new LinearLayout(this);
        pantalla.setOrientation(LinearLayout.VERTICAL);
        pantalla.setPadding(20, 25, 20, 25);
        pantalla.setBackgroundColor(azul);
        scroll.addView(pantalla);

        TextView titulo = new TextView(this);
        titulo.setText("FILMS ZON");
        titulo.setTextColor(dorado);
        titulo.setTextSize(30);
        titulo.setTypeface(null, Typeface.BOLD);
        titulo.setGravity(Gravity.CENTER);
        pantalla.addView(titulo);

        TextView subtitulo = new TextView(this);
        subtitulo.setText("TU CINE, EN UN SOLO LUGAR");
        subtitulo.setTextColor(Color.WHITE);
        subtitulo.setTextSize(12);
        subtitulo.setGravity(Gravity.CENTER);
        pantalla.addView(subtitulo);

        EditText buscar = new EditText(this);
        buscar.setSingleLine(true);
        buscar.setHint("Buscar películas...");
        buscar.setHintTextColor(Color.LTGRAY);
        buscar.setTextColor(Color.WHITE);
        buscar.setPadding(15, 5, 15, 5);
        buscar.setBackgroundColor(Color.rgb(27, 43, 70));
        LinearLayout.LayoutParams bp = new LinearLayout.LayoutParams(
            -1, 55);
        bp.setMargins(0, 25, 0, 20);
        pantalla.addView(buscar, bp);

        TextView encabezado = new TextView(this);
        encabezado.setText("PELÍCULAS DESTACADAS");
        encabezado.setTextColor(dorado);
        encabezado.setTextSize(19);
        encabezado.setTypeface(null, Typeface.BOLD);
        pantalla.addView(encabezado);

        lista = new LinearLayout(this);
        lista.setOrientation(LinearLayout.VERTICAL);
        pantalla.addView(lista);

        String[] peliculas = {
            "La aventura comienza",
            "Misterio en la ciudad",
            "El último viaje",
            "Historias del espacio",
            "La gran misión"
        };

        for (String pelicula : peliculas) {
            agregarPelicula(pelicula);
        }

        buscar.addTextChangedListener(new android.text.TextWatcher() {
            public void beforeTextChanged(CharSequence s, int st, int c, int a) {}
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                for (int i = 0; i < lista.getChildCount(); i++) {
                    android.view.View v = lista.getChildAt(i);
                    v.setVisibility(
                        ((String) v.getTag()).toLowerCase()
                        .contains(s.toString().toLowerCase())
                        ? android.view.View.VISIBLE
                        : android.view.View.GONE
                    );
                }
            }
            public void afterTextChanged(android.text.Editable e) {}
        });

        setContentView(scroll);
    }

    void agregarPelicula(String nombre) {
        TextView tarjeta = new TextView(this);
        tarjeta.setTag(nombre);
        tarjeta.setText("🎬   " + nombre + "\n       Ver información");
        tarjeta.setTextColor(Color.WHITE);
        tarjeta.setTextSize(17);
        tarjeta.setPadding(18, 22, 18, 22);
        tarjeta.setBackgroundColor(Color.rgb(27, 43, 70));

        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(
            -1, -2);
        p.setMargins(0, 12, 0, 5);
        lista.addView(tarjeta, p);
    }
}
