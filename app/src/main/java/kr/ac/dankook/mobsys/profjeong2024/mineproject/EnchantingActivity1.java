package kr.ac.dankook.mobsys.profjeong2024.mineproject;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class EnchantingActivity1 extends AppCompatActivity {
    private ImageButton enchantItemButton; // 인첸트 슬롯 이미지뷰
    private FrameLayout itemListContainer; // 아이템 목록을 담고 있는 팝업 FrameLayout
    private ImageButton[] itemButtons = new ImageButton[10];
    private final String[] itemNames = {
              "신발",
            "레깅스",
            "갑옷",
            "도끼",
            "활",
            "투구",
            "괭이",
            "곡괭이",
            "삽",
            "검"
    };

    private final int [] itemimages = {

            R.drawable.boots,
            R.drawable.trousers,
            R.drawable.tunic,
            R.drawable.axe,
            R.drawable.bow,
            R.drawable.cap,
            R.drawable.hoe,
            R.drawable.pickaxe,
            R.drawable.shovel,
            R.drawable.sword,


    };



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_enchanting1);

        enchantItemButton = findViewById(R.id.item_slot_button);
        // 아이템 목록 컨테이너 ID는 XML의 ID로 변경하세요.
        itemListContainer = findViewById(R.id.item_list_container);
        initializeItemButtons();
        enchantItemButton.setOnClickListener(v -> {
            itemListContainer.setVisibility(View.VISIBLE);
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


    }
    private void initializeItemButtons() {
        for (int i = 0; i < itemButtons.length; i++) {
            // R.id.item_btn_0, R.id.item_btn_1 등을 동적으로 찾아 연결
            // getIdentifier를 사용하면 XML에 정의된 ID를 문자열로 찾아올 수 있습니다.
            int resId = getResources().getIdentifier("item_btn_" + i, "id", getPackageName());
            ImageButton currentButton = findViewById(resId);

            if (currentButton != null) {
                itemButtons[i] = currentButton;
                // 각 버튼에 해당 아이템의 인덱스(순서)를 Tag로 설정하여 클릭 리스너에서 사용
                itemButtons[i].setTag(i);
                itemButtons[i].setOnClickListener(itemSelectionClickListener);
            }
        }
    }
    private View.OnClickListener itemSelectionClickListener = new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            // 1. 클릭된 버튼에 설정된 Tag(인덱스)를 가져옴
            int selectedIndex = (int) v.getTag();

            // 2. 메인 슬롯의 이미지를 선택된 아이템 이미지로 변경
            int selectedImageResId = itemimages[selectedIndex];
            enchantItemButton.setImageResource(selectedImageResId);

            // 3. 팝업 FrameLayout 숨기기
            itemListContainer.setVisibility(View.GONE);

            // 4. 선택 확인 메시지 출력
            Toast.makeText(EnchantingActivity1.this, itemNames[selectedIndex] + "이(가) 선택되었습니다.", Toast.LENGTH_SHORT).show();
        }
    };
}
