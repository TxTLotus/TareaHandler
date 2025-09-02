package com.example.tareahandler;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private ProgressBar progressBarDescarga;
    private ImageButton btnShirt, btnPants, btnShoes;
    private ImageView imgShirt, imgPants, imgLShoe, imgRShoe;
    private TextView tvEstadoDescarga;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private boolean descargando = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnShirt = findViewById(R.id.btnShirt);
        btnPants = findViewById(R.id.btnPants);
        btnShoes = findViewById(R.id.btnShoes);

        imgShirt = findViewById(R.id.imgShirt);
        imgPants = findViewById(R.id.imgPants);
        imgLShoe = findViewById(R.id.imgLShoe);
        imgRShoe = findViewById(R.id.imgRShoe);

        progressBarDescarga = findViewById(R.id.progressBarDescarga);

        tvEstadoDescarga = findViewById(R.id.tvEstadoDescarga);

        btnShirt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (descargando) return;
                descargando = true;
                progressBarDescarga.setProgress(0);
                Toast.makeText(MainActivity.this, "Iniciando la descarga en breve...", Toast.LENGTH_SHORT).show();
                Thread thread = new Thread(){
                    @Override
                    public void run() {
                        try {
                            for (int i = 1; i <= 100; i++) {
                                Thread.sleep(100);
                                int progress = i;

                                //Enivar actualizacion a la UI con el Handler
                                handler.post(new Runnable() {
                                    @Override
                                    public void run() {
                                        progressBarDescarga.setProgress(progress);
                                        tvEstadoDescarga.setText("Descargando... " + progress + "%");
                                    }
                                });
                            }
                            handler.post(new Runnable() {
                                @Override
                                public void run() {
                                    progressBarDescarga.setProgress(100);
                                    descargando = false;
                                    imgShirt.setVisibility(View.VISIBLE);
                                }
                            });
                            // cuando termina la descarga
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                };
                thread.start();
            }
        });

        btnPants.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (descargando) return;
                descargando = true;
                progressBarDescarga.setProgress(0);
                Toast.makeText(MainActivity.this, "Iniciando la descarga en breve...", Toast.LENGTH_SHORT).show();
                Thread thread = new Thread(){
                    @Override
                    public void run() {
                        try {
                            for (int i = 1; i <= 100; i++) {
                                Thread.sleep(100);
                                int progress = i;

                                //Enivar actualizacion a la UI con el Handler
                                handler.post(new Runnable() {
                                    @Override
                                    public void run() {
                                        progressBarDescarga.setProgress(progress);
                                        tvEstadoDescarga.setText("Descargando... " + progress + "%");
                                    }
                                });
                            }
                            handler.post(new Runnable() {
                                @Override
                                public void run() {
                                    progressBarDescarga.setProgress(100);
                                    descargando = false;
                                    imgPants.setVisibility(View.VISIBLE);
                                }
                            });
                            // cuando termina la descarga
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                };
                thread.start();
            }
        });

        btnShoes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (descargando) return;
                descargando = true;
                progressBarDescarga.setProgress(0);
                Toast.makeText(MainActivity.this, "Iniciando la descarga en breve...", Toast.LENGTH_SHORT).show();
                Thread thread = new Thread(){
                    @Override
                    public void run() {
                        try {
                            for (int i = 1; i <= 100; i++) {
                                Thread.sleep(100);
                                int progress = i;

                                //Enivar actualizacion a la UI con el Handler
                                handler.post(new Runnable() {
                                    @Override
                                    public void run() {
                                        progressBarDescarga.setProgress(progress);
                                        tvEstadoDescarga.setText("Descargando... " + progress + "%");
                                    }
                                });
                            }
                            handler.post(new Runnable() {
                                @Override
                                public void run() {
                                    progressBarDescarga.setProgress(100);
                                    descargando = false;
                                    imgLShoe.setVisibility(View.VISIBLE);
                                    imgRShoe.setVisibility(View.VISIBLE);
                                }
                            });
                            // cuando termina la descarga
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                };
                thread.start();
            }
        });

    }
}