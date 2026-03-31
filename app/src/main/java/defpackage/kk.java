package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class kk {
    public static final Object b(f90 f90Var, Object obj, Object obj2, bw0 bw0Var, s80 s80Var) {
        Object i = g13.i(f90Var, obj2);
        try {
            ms2 ms2Var = new ms2(s80Var, f90Var);
            Object d = !(bw0Var instanceof hc) ? l61.d(bw0Var, obj, ms2Var) : ((bw0) j53.d(bw0Var, 2)).invoke(obj, ms2Var);
            g13.f(f90Var, i);
            if (d == l61.e()) {
                jc0.c(s80Var);
            }
            return d;
        } catch (Throwable th) {
            g13.f(f90Var, i);
            throw th;
        }
    }

    public static /* synthetic */ Object c(f90 f90Var, Object obj, Object obj2, bw0 bw0Var, s80 s80Var, int i, Object obj3) {
        if ((i & 4) != 0) {
            obj2 = g13.g(f90Var);
        }
        return b(f90Var, obj, obj2, bw0Var, s80Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final or0 d(or0 or0Var, f90 f90Var) {
        return !(or0Var instanceof sm2) ? or0Var instanceof dw1 ? or0Var : new q73(or0Var, f90Var) : or0Var;
    }
}
