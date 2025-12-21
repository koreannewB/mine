package kr.ac.dankook.mobsys.profjeong2024.mineproject.potion;
//포션 다이얼 로그 이미지 이어 주는 어댑터 입니다.
import kr.ac.dankook.mobsys.profjeong2024.mineproject.R;
import java.util.List;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import kr.ac.dankook.mobsys.profjeong2024.mineproject.R;
import kr.ac.dankook.mobsys.profjeong2024.mineproject.potion.Material;
public class PotionAdapter extends ArrayAdapter<Potion> {

    public PotionAdapter(@NonNull Context context, List<Potion> potions) {
        super(context, 0, potions);
    }
    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_potion_row, parent, false);
        }

        Potion potion = getItem(position);
        if (potion == null) return convertView;


        // 포션 기본 정보
        ImageView potionIcon = convertView.findViewById(R.id.potion_icon);
        TextView potionName = convertView.findViewById(R.id.potion_name);

        potionIcon.setImageResource(potion.potionImageResId);
        potionName.setText(potion.name);





        return convertView;
    }
}
