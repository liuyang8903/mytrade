package defpackage;

import android.util.SparseArray;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public enum b92 {
    DEFAULT(0),
    UNMETERED_ONLY(1),
    UNMETERED_OR_DAILY(2),
    FAST_IF_RADIO_AWAKE(3),
    NEVER(4),
    UNRECOGNIZED(-1);

    private static final SparseArray t;
    private final int m;

    static {
        b92 b92Var = DEFAULT;
        b92 b92Var2 = UNMETERED_ONLY;
        b92 b92Var3 = UNMETERED_OR_DAILY;
        b92 b92Var4 = FAST_IF_RADIO_AWAKE;
        b92 b92Var5 = NEVER;
        b92 b92Var6 = UNRECOGNIZED;
        SparseArray sparseArray = new SparseArray();
        t = sparseArray;
        sparseArray.put(0, b92Var);
        sparseArray.put(1, b92Var2);
        sparseArray.put(2, b92Var3);
        sparseArray.put(3, b92Var4);
        sparseArray.put(4, b92Var5);
        sparseArray.put(-1, b92Var6);
    }

    b92(int i) {
        this.m = i;
    }
}
