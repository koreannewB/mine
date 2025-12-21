package kr.ac.dankook.mobsys.profjeong2024.mineproject.potion;

import java.util.ArrayList;
import java.util.List;

public class Potion {

    public final String name;
    public final int potionImageResId;
    public final List<Material> materials;

    public Potion(String name, int potionImageResId, List<Material> materials) {
        this.name = name;
        this.potionImageResId = potionImageResId;
        this.materials = (materials == null) ? new ArrayList<>() : materials;
    }
}
