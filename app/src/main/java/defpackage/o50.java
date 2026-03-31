package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class o50 {
    private static final sw2 a = new sw2("CLOSED");

    public static final p50 b(p50 p50Var) {
        while (true) {
            Object g = p50Var.g();
            if (g == a) {
                return p50Var;
            }
            p50 p50Var2 = (p50) g;
            if (p50Var2 != null) {
                p50Var = p50Var2;
            } else if (p50Var.m()) {
                return p50Var;
            }
        }
    }

    public static final Object c(ql2 ql2Var, long j, bw0 bw0Var) {
        while (true) {
            if (ql2Var.c >= j && !ql2Var.k()) {
                return rl2.a(ql2Var);
            }
            Object g = ql2Var.g();
            if (g == a) {
                return rl2.a(a);
            }
            ql2 ql2Var2 = (ql2) ((p50) g);
            if (ql2Var2 == null) {
                ql2Var2 = (ql2) bw0Var.invoke(Long.valueOf(ql2Var.c + 1), ql2Var);
                if (ql2Var.o(ql2Var2)) {
                    if (ql2Var.k()) {
                        ql2Var.n();
                    }
                }
            }
            ql2Var = ql2Var2;
        }
    }
}
