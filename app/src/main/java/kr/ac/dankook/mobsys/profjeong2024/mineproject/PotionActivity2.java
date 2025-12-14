package kr.ac.dankook.mobsys.profjeong2024.mineproject;

import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PotionActivity2 extends AppCompatActivity {

    ImageButton btnPotion;        // 슬롯 안 포션 병
    LinearLayout potionMenu;
    View potionMenuContainer;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_potion2);
    // 뷰 연결
        btnPotion = findViewById(R.id.potion_waterbottle);
        potionMenuContainer = findViewById(R.id.potion_menu_container);
        potionMenu = findViewById(R.id.potion_menu);
        // 포션 창 누르면 메뉴 가시성 변경 코드
        btnPotion.setOnClickListener(v -> {
            if (potionMenuContainer.getVisibility() == View.VISIBLE) {
                potionMenuContainer.setVisibility(View.GONE);
            } else {
                potionMenuContainer.setVisibility(View.VISIBLE);
                Animation anim = AnimationUtils.loadAnimation(this, R.anim.potion_open);
                potionMenuContainer.startAnimation(anim);
            }
        });


        findViewById(R.id.item_healing).setOnClickListener(v ->
                selectPotion(R.drawable.potion_of_healing));


        findViewById(R.id.item_swiftness).setOnClickListener(v ->
                selectPotion(R.drawable.potion_of_swiftness));
        findViewById(R.id.item_swiftness2).setOnClickListener(v ->
                selectPotion(R.drawable.potion_of_swiftness));
        findViewById(R.id.item_swiftness3).setOnClickListener(v ->
                selectPotion(R.drawable.potion_of_swiftness));

    }
    //포션 선택시 이미지 변경
    private void selectPotion(int potionDrawable) {
        btnPotion.setImageResource(potionDrawable);

        potionMenuContainer.setVisibility(View.GONE);
    }
}