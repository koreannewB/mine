package kr.ac.dankook.mobsys.profjeong2024.mineproject;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import kr.ac.dankook.mobsys.profjeong2024.mineproject.piglin.piglinactivity;
import kr.ac.dankook.mobsys.profjeong2024.mineproject.potion.PotionActivity2;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Button btnFeature1 = findViewById(R.id.btn_Enchanting);
        Button btnFeature2 = findViewById(R.id.btn_potion);
        Button btnFeature3 = findViewById(R.id.btn_exp);
        Button btnFeature4 = findViewById(R.id.btn_monster);
        Button btnFeature5 = findViewById(R.id.btn_piglin);

        btnFeature1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //레이아웃 이동하기
                Intent intent = new Intent(MainActivity.this, EnchantingActivity1.class);
                startActivity(intent);
            }
        });
        btnFeature2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //레이아웃 이동하기
                Intent intent = new Intent(MainActivity.this, PotionActivity2.class);
                startActivity(intent);
            }
        });
        btnFeature3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //레이아웃 이동하기
                Intent intent = new Intent(MainActivity.this, ExpActivity3.class);
                startActivity(intent);
            }
        });
        btnFeature4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //레이아웃 이동하기
                Intent intent = new Intent(MainActivity.this, MonsterActivity4.class);
                startActivity(intent);
            }
        });
        btnFeature5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //레이아웃 이동하기
                Intent intent = new Intent(MainActivity.this, piglinactivity.class);
                startActivity(intent);
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
