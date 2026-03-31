package defpackage;

import android.util.SparseArray;
import java.util.HashMap;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class g62 {
    private static SparseArray a = new SparseArray();
    private static HashMap b;

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        hashMap.put(e62.DEFAULT, 0);
        b.put(e62.VERY_LOW, 1);
        b.put(e62.HIGHEST, 2);
        for (e62 e62Var : b.keySet()) {
            a.append(((Integer) b.get(e62Var)).intValue(), e62Var);
        }
    }

    public static int a(e62 e62Var) {
        Integer num = (Integer) b.get(e62Var);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + e62Var);
    }

    public static e62 b(int i) {
        e62 e62Var = (e62) a.get(i);
        if (e62Var != null) {
            return e62Var;
        }
        throw new IllegalArgumentException("Unknown Priority for value " + i);
    }
}
