package kr.ac.dankook.mobsys.profjeong2024.mineproject;

import android.os.Bundle;
import android.os.Handler;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONObject;
import okhttp3.*;

import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class Server extends AppCompatActivity {

    private static final String SERVER_URL = "http://34.64.254.159:8080/players";

    private LinearLayout playerListLayout; // 현재 위치
    private LinearLayout savedListLayout;  // 저장된 좌표

    private OkHttpClient client = new OkHttpClient();
    private Handler handler = new Handler();

    // 사망 자동 저장 중복 방지
    private Set<String> deathSavedPlayers = new HashSet<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_server);

        playerListLayout = findViewById(R.id.playerList);
        savedListLayout  = findViewById(R.id.savedList);

        startAutoRefresh();
    }

    /* 🔁 5초마다 자동 갱신 */
    private void startAutoRefresh() {
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                fetchPlayers();
                handler.postDelayed(this, 5000);
            }
        }, 0);
    }

    /* 🌐 서버에서 플레이어 정보 가져오기 */
    private void fetchPlayers() {
        Request request = new Request.Builder()
                .url(SERVER_URL)
                .build();

        client.newCall(request).enqueue(new Callback() {

            @Override
            public void onFailure(Call call, IOException e) {
                runOnUiThread(() ->
                        Toast.makeText(Server.this,
                                "서버 연결 실패", Toast.LENGTH_SHORT).show()
                );
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                if (!response.isSuccessful()) return;

                String json = response.body().string();

                try {
                    JSONObject obj = new JSONObject(json);

                    runOnUiThread(() -> {
                        playerListLayout.removeAllViews();

                        Iterator<String> keys = obj.keys();
                        while (keys.hasNext()) {
                            String name = keys.next();
                            JSONObject c = obj.optJSONObject(name);
                            if (c == null) continue;

                            int x = c.optInt("x");
                            int y = c.optInt("y");
                            int z = c.optInt("z");
                            boolean isDead = c.optBoolean("dead", false);

                            addPlayerRow(name, x, y, z, isDead);

                            // ☠ 사망 시 자동 저장 (1회)
                            if (isDead && !deathSavedPlayers.contains(name)) {
                                addSavedCoord("[사망]", name, x, y, z);
                                deathSavedPlayers.add(name);
                            }
                        }
                    });

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /* 👤 현재 플레이어 행 */
    private void addPlayerRow(String name, int x, int y, int z, boolean isDead) {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.VERTICAL);
        row.setPadding(12, 12, 12, 12);

        TextView info = new TextView(this);
        info.setText(
                "플레이어: " + name +
                        (isDead ? " ☠" : "") +
                        "\nX=" + x + " Y=" + y + " Z=" + z
        );

        Button saveBtn = new Button(this);
        saveBtn.setText("좌표 저장");
        saveBtn.setOnClickListener(v -> {
            addSavedCoord("[저장]", name, x, y, z);
            Toast.makeText(this,
                    name + " 좌표 저장됨",
                    Toast.LENGTH_SHORT).show();
        });

        row.addView(info);
        row.addView(saveBtn);
        playerListLayout.addView(row);
    }

    /* 💾 저장된 좌표 추가 (아래 리스트) */
    private void addSavedCoord(String type, String name, int x, int y, int z) {
        TextView saved = new TextView(this);
        saved.setPadding(8, 8, 8, 8);
        saved.setText(
                type + " " + name +
                        "  X=" + x + " Y=" + y + " Z=" + z
        );

        savedListLayout.addView(saved);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacksAndMessages(null);
    }
}
