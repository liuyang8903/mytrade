package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class k53 {
    public static final Object a(n70 n70Var) {
        Object c;
        z70 e = n70Var.e();
        c31.f(e);
        n70 b = w11.b(n70Var);
        ud0 ud0Var = b instanceof ud0 ? (ud0) b : null;
        if (ud0Var == null) {
            c = qu2.a;
        } else {
            if (ud0Var.p.h0(e)) {
                ud0Var.n(e, qu2.a);
            } else {
                j53 j53Var = new j53();
                z70 N = e.N(j53Var);
                qu2 qu2Var = qu2.a;
                ud0Var.n(N, qu2Var);
                if (j53Var.n) {
                    c = vd0.d(ud0Var) ? w11.c() : qu2Var;
                }
            }
            c = w11.c();
        }
        if (c == w11.c()) {
            la0.c(n70Var);
        }
        return c == w11.c() ? c : qu2.a;
    }
}
