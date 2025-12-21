package kr.ac.dankook.mobsys.profjeong2024.mineproject.potion;
import kr.ac.dankook.mobsys.profjeong2024.mineproject.potion.Potion;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

import kr.ac.dankook.mobsys.profjeong2024.mineproject.R;

public class PotionActivity2 extends AppCompatActivity {

    private ImageView potionImageView;
    private ImageView primary_material_View;
    private ImageView secondary_material_View;
    private ImageView tertiary_material_View;
    private ImageView fo_material_View;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_potion2);

        potionImageView = findViewById(R.id.potion_image_view);
        primary_material_View = findViewById(R.id.primary_material);
        secondary_material_View = findViewById(R.id.secondary_material);
        tertiary_material_View = findViewById(R.id.tertiary_material);
        fo_material_View = findViewById(R.id.fo_material);

        // A 버튼/슬롯(ImageView) 클릭 리스너 설정
        potionImageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // PotionListDialogFragment 인스턴스 생성 및 표시
                PotionListFragment dialog = new PotionListFragment();

                // DialogFragment를 FragmentManager를 사용하여 표시
                dialog.show(getSupportFragmentManager(), "PotionListDialog");
            }
        });
        potionImageView.setImageResource(R.drawable.potion_waterbottle);

    }

    //포션 선택시 이미지 변경
    public void onPotionSelected(Potion potion) {

        // 포션 이미지
        potionImageView.setImageResource(potion.potionImageResId);
        ImageView[] materialViews = {
                primary_material_View,
                secondary_material_View,
                tertiary_material_View,
                fo_material_View
        };
        // 일단 전부 숨김
        primary_material_View.setVisibility(View.GONE);
        secondary_material_View.setVisibility(View.GONE);
        tertiary_material_View.setVisibility(View.GONE);
        fo_material_View.setVisibility(View.GONE);

        findViewById(R.id.primary_material_name).setVisibility(View.GONE);
        findViewById(R.id.secondary_material_name).setVisibility(View.GONE);
        findViewById(R.id.tertiary_material_name).setVisibility(View.GONE);
        findViewById(R.id.fo_material_name).setVisibility(View.GONE);

        List<Material> materials = potion.materials;
        // 재료 리스트
        if (materials.size() >= 1) {
            primary_material_View.setImageResource(materials.get(0).imageResId);
            primary_material_View.setVisibility(View.VISIBLE);

            TextView name1 = findViewById(R.id.primary_material_name);
            name1.setText(materials.get(0).name);
            name1.setVisibility(View.VISIBLE);
        }

        if (materials.size() >= 2) {
            secondary_material_View.setImageResource(materials.get(1).imageResId);
            secondary_material_View.setVisibility(View.VISIBLE);

            TextView name2 = findViewById(R.id.secondary_material_name);
            name2.setText(materials.get(1).name);
            name2.setVisibility(View.VISIBLE);
        }

        if (materials.size() >= 3) {
            tertiary_material_View.setImageResource(materials.get(2).imageResId);
            tertiary_material_View.setVisibility(View.VISIBLE);

            TextView name3 = findViewById(R.id.tertiary_material_name);
            name3.setText(materials.get(2).name);
            name3.setVisibility(View.VISIBLE);
        }

        if (materials.size() >= 4) {
            fo_material_View.setImageResource(materials.get(3).imageResId);
            fo_material_View.setVisibility(View.VISIBLE);

            TextView name3 = findViewById(R.id.fo_material_name);
            name3.setText(materials.get(3).name);
            name3.setVisibility(View.VISIBLE);
        }
    }
};
