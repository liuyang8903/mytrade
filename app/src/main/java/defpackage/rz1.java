package defpackage;

import android.util.SparseArray;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public enum rz1 {
    DEFAULT(0),
    UNMETERED_ONLY(1),
    UNMETERED_OR_DAILY(2),
    FAST_IF_RADIO_AWAKE(3),
    NEVER(4),
    UNRECOGNIZED(-1);

    private static final SparseArray t;
    private final int m;

    static {
        rz1 rz1Var = DEFAULT;
        rz1 rz1Var2 = UNMETERED_ONLY;
        rz1 rz1Var3 = UNMETERED_OR_DAILY;
        rz1 rz1Var4 = FAST_IF_RADIO_AWAKE;
        rz1 rz1Var5 = NEVER;
        rz1 rz1Var6 = UNRECOGNIZED;
        SparseArray sparseArray = new SparseArray();
        t = sparseArray;
        sparseArray.put(0, rz1Var);
        sparseArray.put(1, rz1Var2);
        sparseArray.put(2, rz1Var3);
        sparseArray.put(3, rz1Var4);
        sparseArray.put(4, rz1Var5);
        sparseArray.put(-1, rz1Var6);
    }

    rz1(int i) {
        this.m = i;
    }
}
