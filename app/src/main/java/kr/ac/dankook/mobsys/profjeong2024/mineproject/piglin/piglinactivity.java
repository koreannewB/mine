package kr.ac.dankook.mobsys.profjeong2024.mineproject.piglin;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import kr.ac.dankook.mobsys.profjeong2024.mineproject.R;

public class piglinactivity extends AppCompatActivity {
    private EditText gold_take_num;
    private EditText gold_num;
    private EditText in;
    private Button gold_transaction;
    private Button btn_reset;
    private Map<String, Integer> inventory = new HashMap<>();

    class PiglinDrop {
        String name;
        int weight; // 가중치
        int minAmount;
        int maxAmount;

        PiglinDrop(String name, double percent, int min, int max) {
            this.name = name;
            this.weight = (int) (percent * 100);
            this.minAmount = min;
            this.maxAmount = max;
        }
    }


    private final List<PiglinDrop> dropTable = Arrays.asList(
            new PiglinDrop("마법이 부여된 책", 1.09, 1, 1),
            new PiglinDrop("마법이 부여된 철 부츠", 1.74, 1, 1),
            new PiglinDrop("투척용 화염 저항의 물약", 1.74, 1, 1),
            new PiglinDrop("화염 저항의 물약", 1.74, 1, 1),
            new PiglinDrop("물병", 2.18, 1, 1),
            new PiglinDrop("철 조각", 2.18, 10, 36),
            new PiglinDrop("엔더 진주", 2.18, 2, 4),
            new PiglinDrop("실", 4.36, 3, 19),
            new PiglinDrop("네더 석영", 4.36, 5, 12),
            new PiglinDrop("흑요석", 8.71, 1, 1),
            new PiglinDrop("우는 흑요석", 8.71, 1, 3),
            new PiglinDrop("화염구", 8.71, 1, 1),
            new PiglinDrop("가죽", 8.71, 2, 4),
            new PiglinDrop("영혼 모래", 8.71, 2, 8),
            new PiglinDrop("네더 벽돌", 8.71, 2, 8),
            new PiglinDrop("분광 화살", 8.71, 6, 12),
            new PiglinDrop("자갈", 8.71, 8, 16),
            new PiglinDrop("흑암", 8.71, 8, 16)
    );

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_piglin);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        in = findViewById(R.id.in);
        gold_num = findViewById(R.id.gold_num);
        gold_transaction = findViewById(R.id.gold_transaction);
        btn_reset = findViewById(R.id.btn_reset);

        gold_transaction.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String inputString = gold_num.getText().toString();

                if (inputString.isEmpty()) {
                    Toast.makeText(piglinactivity.this, "값을 입력해주세요.", Toast.LENGTH_SHORT).show();
                    return; // 함수 종료
                }


                int count = Integer.parseInt(inputString);
                simulateBartering(count); // 인벤토리에 아이템 추가
                updateDisplay();          // 'in' 텍스트뷰에 결과 표시

            }
        });


        if (btn_reset != null) {
            btn_reset.setOnClickListener(v -> {
                inventory.clear();
                in.setText("");
                Toast.makeText(this, "정리되었습니다.", Toast.LENGTH_SHORT).show();
            });
        }
    }
    private void simulateBartering(int goldCount) {
        Random random = new Random();

        // 전체 가중치 합 계산 (모든 확률의 합이 100%가 아닐 수도 있으므로 동적으로 계산)
        int totalWeight = 0;
        for (PiglinDrop drop : dropTable) {
            totalWeight += drop.weight;
        }

        for (int i = 0; i < goldCount; i++) {
            int r = random.nextInt(totalWeight); // 0 ~ totalWeight-1 사이 난수
            int currentWeight = 0;

            for (PiglinDrop drop : dropTable) {
                currentWeight += drop.weight;
                if (r < currentWeight) {
                    // 당첨! 수량 결정 후 인벤토리에 추가
                    int amount = random.nextInt(drop.maxAmount - drop.minAmount + 1) + drop.minAmount;
                    inventory.put(drop.name, inventory.getOrDefault(drop.name, 0) + amount);
                    break; // 다음 금괴로 이동
                }
            }
        }
    }


    private void updateDisplay() {
        StringBuilder sb = new StringBuilder();
        sb.append("--- 획득 아이템 목록 ---\n");
        for (String key : inventory.keySet()) {
            sb.append(key).append(" : ").append(inventory.get(key)).append("개\n");
        }
        in.setText(sb.toString());
    }

}

