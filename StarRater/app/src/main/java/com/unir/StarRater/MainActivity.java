package com.unir.StarRater;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;

import java.util.Random;


        public class MainActivity extends AppCompatActivity {

            private ImageView imageView;
            private int[] imagens = {R.drawable.a1, R.drawable.a2, R.drawable.a3, R.drawable.a4, R.drawable.a5, R.drawable.a6};

            @Override
            protected void onCreate(Bundle savedInstanceState) {
                super.onCreate(savedInstanceState);
                EdgeToEdge.enable(this);
                setContentView(R.layout.activity_main);

                // Configuração do sistema de insets
                ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
                    Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                    v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                    return insets;
                });

                // Inicialização dos componentes
                imageView = findViewById(R.id.imageView2);
                Button button = findViewById(R.id.button);
                RatingBar ratingBar = findViewById(R.id.ratingBar);
                TextInputEditText textInputEditText = findViewById(R.id.textInputEditText);
                Button btnTextInputEditText = findViewById(R.id.btn_textInputEditText);

                // Configuração do botão para trocar a imagem
                button.setOnClickListener(view -> {
                    Random random = new Random();
                    int numero = random.nextInt(imagens.length);
                    imageView.setImageResource(imagens[numero]);
                });

                // Configuração do RatingBar
                ratingBar.setNumStars(5);
                ratingBar.setMax(10);
                ratingBar.setOnRatingBarChangeListener((ratingBar1, rating, fromUser) ->
                        Toast.makeText(MainActivity.this, "Nota selecionada: " + rating, Toast.LENGTH_SHORT).show()
                );

                // Configuração do botão para exibir texto do EditText
                btnTextInputEditText.setOnClickListener(view ->
                        Toast.makeText(MainActivity.this, "Texto informado: " + textInputEditText.getText().toString(), Toast.LENGTH_SHORT).show()
                );
            }
        }