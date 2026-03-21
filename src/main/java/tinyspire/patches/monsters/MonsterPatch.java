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

    public static boolean LastMove(AbstractMonster target, byte move) {
        if (target.moveHistory.isEmpty()) {
            return false;
        } else {
            return (Byte)target.moveHistory.get(target.moveHistory.size() - 1) == move;
        }
    }

    public static boolean LastTwoMoves(AbstractMonster target, byte move) {
        if (target.moveHistory.size() < 2) {
            return false;
        } else {
            return (Byte) target.moveHistory.get(target.moveHistory.size() - 1) == move && (Byte) target.moveHistory.get(target.moveHistory.size() - 2) == move;
        }
    }
}
