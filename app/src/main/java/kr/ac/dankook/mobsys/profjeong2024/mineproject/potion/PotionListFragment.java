package kr.ac.dankook.mobsys.profjeong2024.mineproject.potion;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import kr.ac.dankook.mobsys.profjeong2024.mineproject.R;
import kr.ac.dankook.mobsys.profjeong2024.mineproject.potion.Potion;
public class PotionListFragment extends DialogFragment{



    private final List<Potion> potionList = Arrays.asList(
            new Potion("신속 포션",
                    R.drawable.potion_of_swiftness,
                    Arrays.asList(
                            new Material(R.drawable.material_nether_wart,1,"네더 와트"),
                            new Material(R.drawable.material_sugar,2,"설탕"))
                    ),
            new Potion("신속 포션II", R.drawable.potion_of_swiftness,
                    Arrays.asList(
                            new Material(R.drawable.material_nether_wart,1,"네더 와트"),
                            new Material(R.drawable.material_sugar,2,"설탕"),
                            new Material(R.drawable.material_glowstone_dust,3,"발광석 가루"))
                    ),
            new Potion("신속 포션+", R.drawable.potion_of_swiftness,
                    Arrays.asList(
                            new Material(R.drawable.material_nether_wart,1,"네더 와트"),
                            new Material(R.drawable.material_sugar,2,"설탕"),
                            new Material(R.drawable.material_redstone_dust,3,"레드스톤 가루"))
                    ),
            new Potion("감속 포션", R.drawable.potion_of_slowness,
                    Arrays.asList(
                            new Material(R.drawable.material_nether_wart,1,"네더 와트"),
                            new Material(R.drawable.material_sugar,2,"설탕"),
                            new Material(R.drawable.material_fermented_spider_eye,3,"발효된 거미 눈"))
            ),

            new Potion("감속 포션+", R.drawable.potion_of_slowness,
                    Arrays.asList(
                            new Material(R.drawable.material_nether_wart,1,"네더 와트"),
                            new Material(R.drawable.material_sugar,2,"설탕"),
                            new Material(R.drawable.material_fermented_spider_eye,3,"발효된 거미 눈"),
                            new Material(R.drawable.material_redstone_dust,4,"레드스톤 가루"))
            ),

            new Potion("감속 포션IV", R.drawable.potion_of_slowness,
                    Arrays.asList(
                            new Material(R.drawable.material_nether_wart,1,"네더 와트"),
                            new Material(R.drawable.material_sugar,2,"설탕"),
                            new Material(R.drawable.material_fermented_spider_eye,3,"발효된 거미 눈"),
                            new Material(R.drawable.material_glowstone_dust,4,"발광석 가루"))
            ),

// ----------------------------

            new Potion("점프강화 포션", R.drawable.potion_of_leaping,
                    Arrays.asList(
                            new Material(R.drawable.material_nether_wart,1,"네더 와트"),
                            new Material(R.drawable.material_rabbits_foot,2,"토끼의 발"))
            ),

            new Potion("점프강화 포션+", R.drawable.potion_of_leaping,
                    Arrays.asList(
                            new Material(R.drawable.material_nether_wart,1,"네더 와트"),
                            new Material(R.drawable.material_rabbits_foot,2,"토끼의 발"),
                            new Material(R.drawable.material_redstone_dust,3,"레드스톤 가루"))
            ),

            new Potion("점프강화 포션II", R.drawable.potion_of_leaping,
                    Arrays.asList(
                            new Material(R.drawable.material_nether_wart,1,"네더 와트"),
                            new Material(R.drawable.material_rabbits_foot,2,"토끼의 발"),
                            new Material(R.drawable.material_glowstone_dust,3,"발광석 가루"))
            ),

// ----------------------------

            new Potion("힘의 포션", R.drawable.potion_of_strength,
                    Arrays.asList(
                            new Material(R.drawable.material_nether_wart,1,"네더 와트"),
                            new Material(R.drawable.material_blaze_powder,2,"블레이즈 가루"))
            ),

            new Potion("힘의 포션+", R.drawable.potion_of_strength,
                    Arrays.asList(
                            new Material(R.drawable.material_nether_wart,1,"네더 와트"),
                            new Material(R.drawable.material_blaze_powder,2,"블레이즈 가루"),
                            new Material(R.drawable.material_redstone_dust,3,"레드스톤 가루"))
            ),

            new Potion("힘의 포션II", R.drawable.potion_of_strength,
                    Arrays.asList(
                            new Material(R.drawable.material_nether_wart,1,"네더 와트"),
                            new Material(R.drawable.material_blaze_powder,2,"블레이즈 가루"),
                            new Material(R.drawable.material_glowstone_dust,3,"발광석 가루"))
            ),

// ----------------------------

            new Potion("치유의 포션II", R.drawable.potion_of_healing,
                    Arrays.asList(
                            new Material(R.drawable.material_nether_wart,1,"네더 와트"),
                            new Material(R.drawable.material_glistering_melon_slice,2,"반짝이는 수박 조각"))
            ),

            new Potion("고통의 포션", R.drawable.potion_of_harming,
                    Arrays.asList(
                            new Material(R.drawable.material_nether_wart,1,"네더 와트"),
                            new Material(R.drawable.material_glistering_melon_slice,2,"반짝이는 수박 조각"),
                            new Material(R.drawable.material_fermented_spider_eye,3,"발효된 거미 눈"))
            ),

            new Potion("고통의 포션II", R.drawable.potion_of_harming,
                    Arrays.asList(
                            new Material(R.drawable.material_nether_wart,1,"네더 와트"),
                            new Material(R.drawable.material_glistering_melon_slice,2,"반짝이는 수박 조각"),
                            new Material(R.drawable.material_fermented_spider_eye,3,"발효된 거미 눈"),
                            new Material(R.drawable.material_glowstone_dust,4,"발광석 가루"))
            ),

// ----------------------------

            new Potion("독의 포션", R.drawable.potion_of_poison,
                    Arrays.asList(
                            new Material(R.drawable.material_nether_wart,1,"네더 와트"),
                            new Material(R.drawable.material_spider_eye,2,"거미 눈"))
            ),

            new Potion("독의 포션+", R.drawable.potion_of_poison,
                    Arrays.asList(
                            new Material(R.drawable.material_nether_wart,1,"네더 와트"),
                            new Material(R.drawable.material_spider_eye,2,"거미 눈"),
                            new Material(R.drawable.material_redstone_dust,3,"레드스톤 가루"))
            ),

            new Potion("독의 포션II", R.drawable.potion_of_poison,
                    Arrays.asList(
                            new Material(R.drawable.material_nether_wart,1,"네더 와트"),
                            new Material(R.drawable.material_spider_eye,2,"거미 눈"),
                            new Material(R.drawable.material_glowstone_dust,3,"발광석 가루"))
            ),

// ----------------------------

            new Potion("재생의 포션", R.drawable.potion_of_regeneration,
                    Arrays.asList(
                            new Material(R.drawable.material_nether_wart,1,"네더 와트"),
                            new Material(R.drawable.material_ghast_tear,2,"가스트의 눈물"))
            ),

            new Potion("재생의 포션+", R.drawable.potion_of_regeneration,
                    Arrays.asList(
                            new Material(R.drawable.material_nether_wart,1,"네더 와트"),
                            new Material(R.drawable.material_ghast_tear,2,"가스트의 눈물"),
                            new Material(R.drawable.material_redstone_dust,3,"레드스톤 가루"))
            ),

            new Potion("재생의 포션II", R.drawable.potion_of_regeneration,
                    Arrays.asList(
                            new Material(R.drawable.material_nether_wart,1,"네더 와트"),
                            new Material(R.drawable.material_ghast_tear,2,"가스트의 눈물"),
                            new Material(R.drawable.material_glowstone_dust,3,"발광석 가루"))
            ),

// ----------------------------

            new Potion("화염 저항의 포션", R.drawable.potion_of_fire_resistance,
                    Arrays.asList(
                            new Material(R.drawable.material_nether_wart,1,"네더 와트"),
                            new Material(R.drawable.material_magma_cream,2,"마그마 크림"))
            ),

            new Potion("화염 저항의 포션+", R.drawable.potion_of_fire_resistance,
                    Arrays.asList(
                            new Material(R.drawable.material_nether_wart,1,"네더 와트"),
                            new Material(R.drawable.material_magma_cream,2,"마그마 크림"),
                            new Material(R.drawable.material_redstone_dust,3,"레드스톤 가루"))
            ),

// ----------------------------

            new Potion("수중 호흡의 포션", R.drawable.potion_of_water_breathing,
                    Arrays.asList(
                            new Material(R.drawable.material_nether_wart,1,"네더 와트"),
                            new Material(R.drawable.material_pufferfish,2,"복어"))
            ),

            new Potion("수중 호흡의 포션+", R.drawable.potion_of_water_breathing,
                    Arrays.asList(
                            new Material(R.drawable.material_nether_wart,1,"네더 와트"),
                            new Material(R.drawable.material_pufferfish,2,"복어"),
                            new Material(R.drawable.material_redstone_dust,3,"레드스톤 가루"))
            ),

// ----------------------------

            new Potion("야간 투시의 포션", R.drawable.potion_of_night_vision,
                    Arrays.asList(
                            new Material(R.drawable.material_nether_wart,1,"네더 와트"),
                            new Material(R.drawable.material_golden_carrot,2,"황금 당근"))
            ),

            new Potion("야간 투시의 포션+", R.drawable.potion_of_night_vision,
                    Arrays.asList(
                            new Material(R.drawable.material_nether_wart,1,"네더 와트"),
                            new Material(R.drawable.material_golden_carrot,2,"황금 당근"),
                            new Material(R.drawable.material_redstone_dust,3,"레드스톤 가루"))
            ),

// ----------------------------

            new Potion("투명화 포션", R.drawable.potion_of_invisibility,
                    Arrays.asList(
                            new Material(R.drawable.material_nether_wart,1,"네더 와트"),
                            new Material(R.drawable.material_golden_carrot,2,"황금 당근"),
                            new Material(R.drawable.material_fermented_spider_eye,3,"발효된 거미 눈"))
            ),

            new Potion("투명화 포션+", R.drawable.potion_of_invisibility,
                    Arrays.asList(
                            new Material(R.drawable.material_nether_wart,1,"네더 와트"),
                            new Material(R.drawable.material_golden_carrot,2,"황금 당근"),
                            new Material(R.drawable.material_fermented_spider_eye,3,"발효된 거미 눈"),
                            new Material(R.drawable.material_redstone_dust,4,"레드스톤 가루"))
            ),

// ----------------------------

            new Potion("거북 도사의 포션", R.drawable.potion_of_turtle_master,
                    Arrays.asList(
                            new Material(R.drawable.material_nether_wart,1,"네더 와트"),
                            new Material(R.drawable.material_turtle_shell,2,"거북 등껍질"))
            ),

            new Potion("거북 도사의 포션+", R.drawable.potion_of_turtle_master,
                    Arrays.asList(
                            new Material(R.drawable.material_nether_wart,1,"네더 와트"),
                            new Material(R.drawable.material_turtle_shell,2,"거북 등껍질"),
                            new Material(R.drawable.material_redstone_dust,3,"레드스톤 가루"))
            ),

            new Potion("거북 도사의 포션II", R.drawable.potion_of_turtle_master,
                    Arrays.asList(
                            new Material(R.drawable.material_nether_wart,1,"네더 와트"),
                            new Material(R.drawable.material_turtle_shell,2,"거북 등껍질"),
                            new Material(R.drawable.material_glowstone_dust,3,"발광석 가루"))
            ),

// ----------------------------

            new Potion("느린 낙화의 포션", R.drawable.potion_of_slow_falling,
                    Arrays.asList(
                            new Material(R.drawable.material_nether_wart,1,"네더 와트"),
                            new Material(R.drawable.material_phantom_membrane,2,"팬텀 막"))
            ),

            new Potion("느린 낙화의 포션+", R.drawable.potion_of_slow_falling,
                    Arrays.asList(
                            new Material(R.drawable.material_nether_wart,1,"네더 와트"),
                            new Material(R.drawable.material_phantom_membrane,2,"팬텀 막"),
                            new Material(R.drawable.material_redstone_dust,3,"레드스톤 가루"))
            ),

// ----------------------------

            new Potion("나약함의 포션", R.drawable.potion_of_weakness,
                    Arrays.asList(
                            new Material(R.drawable.material_fermented_spider_eye,1,"발효된 거미 눈"))
            ),

            new Potion("나약함의 포션+", R.drawable.potion_of_weakness,
                    Arrays.asList(
                            new Material(R.drawable.material_fermented_spider_eye,1,"발효된 거미 눈"),
                            new Material(R.drawable.material_redstone_dust,2,"레드스톤 가루"))
            ),

            new Potion("4. 빈 병으로",R.drawable.potion_waterbottle ,Collections.emptyList())
    );


    @NonNull
    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {

        // 다이얼 로그 진입 코드
        View view = LayoutInflater.from(getContext())
                .inflate(R.layout.dialog_potion_list, null);

        // 2다이얼 로그 list뷰 연결 코드
        ListView listView = view.findViewById(R.id.potion_list_view);

        // 이미지 + 이름 + 재료 리스트 어댑터 연결코드
        PotionAdapter adapter = new PotionAdapter(requireContext(),potionList);
        listView.setAdapter(adapter);

        //
        listView.setOnItemClickListener((parent, itemView, position, id) -> {

            Potion selectedPotion = potionList.get(position);

            // Activity로 Potion 전체 전달
            if (getActivity() instanceof PotionActivity2) {
                ((PotionActivity2) getActivity()).onPotionSelected(selectedPotion);
            }

            dismiss();
        });

        // AlertDialog.Builder를 사용하여 다이얼로그 객체 생성 및 View 설정
        return new AlertDialog.Builder(requireContext())
                .setTitle("포션 종류 선택")
                .setView(view)
                .create();
    }



}

