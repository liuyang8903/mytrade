package defpackage;

import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class q40 {
    public static Object a(r40 r40Var, c92 c92Var) {
        z72 f = r40Var.f(c92Var);
        if (f == null) {
            return null;
        }
        return f.get();
    }

    public static Object b(r40 r40Var, Class cls) {
        return r40Var.g(c92.b(cls));
    }

    public static z72 c(r40 r40Var, Class cls) {
        return r40Var.f(c92.b(cls));
    }

    public static Set d(r40 r40Var, c92 c92Var) {
        return (Set) r40Var.d(c92Var).get();
    }

    public static Set e(r40 r40Var, Class cls) {
        return r40Var.b(c92.b(cls));
    }
}
