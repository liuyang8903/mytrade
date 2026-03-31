package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class pk {
    public static final ek a(int i, th thVar, nv0 nv0Var) {
        if (i == -2) {
            return thVar == th.m ? new xh(ek.a.a(), nv0Var) : new x50(1, thVar, nv0Var);
        }
        if (i != -1) {
            return i != 0 ? i != Integer.MAX_VALUE ? thVar == th.m ? new xh(i, nv0Var) : new x50(i, thVar, nv0Var) : new xh(Integer.MAX_VALUE, nv0Var) : thVar == th.m ? new xh(0, nv0Var) : new x50(1, thVar, nv0Var);
        }
        if (thVar == th.m) {
            return new x50(1, th.n, nv0Var);
        }
        throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
    }

    public static /* synthetic */ ek b(int i, th thVar, nv0 nv0Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            thVar = th.m;
        }
        if ((i2 & 4) != 0) {
            nv0Var = null;
        }
        return a(i, thVar, nv0Var);
    }
}
