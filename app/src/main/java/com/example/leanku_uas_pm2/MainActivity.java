package com.example.leanku_uas_pm2;




import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    LinearLayout listBab;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listBab = findViewById(R.id.listBab);

        // Tambahkan item bab satu per satu
        addBab("1 Sub-bab Gratis", "Fungsi dan invers", R.drawable.gambar_observasi);
        addBab("1 Sub-bab Gratis", "Statistika Terapan", R.drawable.gambar_eksposisi);
        addBab("2 Sub-bab", "Fungsi", R.drawable.gambar_fungsi);
        addBab("3 Sub-bab", "Bilangan Pecahan", R.drawable.gambar_bilangan_pecahan);
    }

    private void addBab(String subBab, String judul, int imgRes) {
        View itemView = LayoutInflater.from(this).inflate(R.layout.item_bab, listBab, false);

        TextView txtSubBab = itemView.findViewById(R.id.txtSubBab);
        TextView txtJudul = itemView.findViewById(R.id.txtJudul);
        ImageView imgBab = itemView.findViewById(R.id.imgBab);

        txtSubBab.setText(subBab);
        txtJudul.setText(judul);
        imgBab.setImageResource(imgRes);

        listBab.addView(itemView);
    }
}
