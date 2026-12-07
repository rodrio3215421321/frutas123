package com.onepiece.fruits.ability;

import com.onepiece.fruits.ability.gomu.*;
import com.onepiece.fruits.ability.mera.*;
import com.onepiece.fruits.ability.goro.*;
import com.onepiece.fruits.ability.hie.*;
import com.onepiece.fruits.ability.yami.*;
import java.util.*;

public class AbilityRegistry {
    private static final Map<FruitType, List<FruitAbility>> ABILITIES = new EnumMap<>(FruitType.class);
    private static final Map<String, FruitAbility> BY_ID = new HashMap<>();

    public static void registerAbilities() {
        // Gomu Gomu
        register(new GumGumPistol()); register(new GumGumPistolWhip()); register(new GumGumBazooka());
        register(new GumGumGatling()); register(new GumGumRocket()); register(new GumGumBalloon());
        register(new GumGumGearSecond()); register(new GumGumGearThird()); register(new GumGumGearFourth());
        register(new GumGumRedHawk()); register(new GumGumKingKongGun());
        // Mera Mera
        register(new FireFist()); register(new FireGun()); register(new FirePillar());
        register(new FireFly()); register(new FireWall()); register(new FlamingFist());
        register(new FireEmperor()); register(new CrossFire()); register(new GreatFlameCommand()); register(new FireAwakening());
        // Goro Goro
        register(new LightningBolt()); register(new ElThor()); register(new Kiten()); register(new Sango());
        // Hie Hie
        register(new IceBlock()); register(new IceSword()); register(new IceTime());
        register(new IceAge()); register(new IceBall()); register(new IceFloor());
        register(new IceClone()); register(new PheasantBeak()); register(new IceSpear()); register(new IceAwakening());
        // Yami Yami
        register(new BlackHole()); register(new Liberation()); register(new DarkWater());
        register(new Kurouzu()); register(new DarkMatter()); register(new GravityCrush());
        register(new Nullify()); register(new DarknessForm()); register(new EndlessDarkness()); register(new DarknessAwakening());
        System.out.println("[OnePieceFruits] Registered " + BY_ID.size() + " abilities");
    }
    private static void register(FruitAbility a) { BY_ID.put(a.getAbilityId(), a); ABILITIES.computeIfAbsent(a.getFruitType(), k->new ArrayList<>()).add(a); }
    public static List<FruitAbility> getAbilities(FruitType ft) { return ABILITIES.getOrDefault(ft, Collections.emptyList()); }
    public static FruitAbility getAbility(String id) { return BY_ID.get(id); }
    public static List<FruitAbility> getByType(FruitType ft, AbilityType t) { return getAbilities(ft).stream().filter(a->a.getType()==t).toList(); }
}
