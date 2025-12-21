package kr.ac.dankook.mobsys.profjeong2024.mineproject.potion;

public class Material {

    public final int imageResId; // drawable
    public final int tier;       // 1차 / 2차 / 3차
    public final String name;    // 재료 이름

    public Material(int imageResId, int tier, String name) {
        this.imageResId = imageResId;
        this.tier = tier;
        this.name = name;
    }
}