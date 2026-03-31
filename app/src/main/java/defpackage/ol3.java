package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ol3 {
    public static final Object a(s80 s80Var) {
        Object e;
        f90 context = s80Var.getContext();
        x71.f(context);
        s80 c = l61.c(s80Var);
        xf0 xf0Var = c instanceof xf0 ? (xf0) c : null;
        if (xf0Var == null) {
            e = b83.a;
        } else {
            if (xf0Var.p.o0(context)) {
                xf0Var.m(context, b83.a);
            } else {
                nl3 nl3Var = new nl3();
                f90 U = context.U(nl3Var);
                b83 b83Var = b83.a;
                xf0Var.m(U, b83Var);
                if (nl3Var.n) {
                    e = yf0.c(xf0Var) ? l61.e() : b83Var;
                }
            }
            e = l61.e();
        }
        if (e == l61.e()) {
            jc0.c(s80Var);
        }
        return e == l61.e() ? e : b83.a;
    }
}
