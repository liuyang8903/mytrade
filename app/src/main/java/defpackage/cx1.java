package defpackage;

import android.util.SparseArray;
import java.util.HashMap;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class cx1 {
    private static SparseArray a = new SparseArray();
    private static HashMap b;

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        hashMap.put(ax1.DEFAULT, 0);
        b.put(ax1.VERY_LOW, 1);
        b.put(ax1.HIGHEST, 2);
        for (ax1 ax1Var : b.keySet()) {
            a.append(((Integer) b.get(ax1Var)).intValue(), ax1Var);
        }
    }

    public static int a(ax1 ax1Var) {
        Integer num = (Integer) b.get(ax1Var);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + ax1Var);
    }

    public static ax1 b(int i) {
        ax1 ax1Var = (ax1) a.get(i);
        if (ax1Var != null) {
            return ax1Var;
        }
        throw new IllegalArgumentException("Unknown Priority for value " + i);
    }
}
