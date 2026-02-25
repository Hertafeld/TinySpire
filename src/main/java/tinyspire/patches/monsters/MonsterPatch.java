package tinyspire.patches.monsters;

import com.megacrit.cardcrawl.monsters.AbstractMonster;

import java.lang.reflect.Method;

public class MonsterPatch {
    public static void TweakHp(AbstractMonster target, int min, int max) {
        try {
            Method setHp = AbstractMonster.class.getDeclaredMethod("setHp", int.class, int.class);
            setHp.setAccessible(true);
            setHp.invoke(target, min, max);
        } catch (Exception e) {
            throw new RuntimeException("MonsterPatch: setHp failed", e);
        }
    }
}
