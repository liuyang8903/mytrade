package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class xj {
    public static final mj a(int i, jh jhVar, lr0 lr0Var) {
        if (i == -2) {
            return jhVar == jh.SUSPEND ? new kh(mj.a.a(), lr0Var) : new z40(1, jhVar, lr0Var);
        }
        if (i != -1) {
            return i != 0 ? i != Integer.MAX_VALUE ? jhVar == jh.SUSPEND ? new kh(i, lr0Var) : new z40(i, jhVar, lr0Var) : new kh(Integer.MAX_VALUE, lr0Var) : jhVar == jh.SUSPEND ? new kh(0, lr0Var) : new z40(1, jhVar, lr0Var);
        }
        if (jhVar == jh.SUSPEND) {
            return new z40(1, jh.DROP_OLDEST, lr0Var);
        }
        throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
    }

    public static /* synthetic */ mj b(int i, jh jhVar, lr0 lr0Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            jhVar = jh.SUSPEND;
        }
        if ((i2 & 4) != 0) {
            lr0Var = null;
        }
        return a(i, jhVar, lr0Var);
    }
}
