package defpackage;

import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract /* synthetic */ class s30 {
    public static Object a(t30 t30Var, sz1 sz1Var) {
        oy1 f = t30Var.f(sz1Var);
        if (f == null) {
            return null;
        }
        return f.get();
    }

    public static Object b(t30 t30Var, Class cls) {
        return t30Var.g(sz1.b(cls));
    }

    public static oy1 c(t30 t30Var, Class cls) {
        return t30Var.f(sz1.b(cls));
    }

    public static Set d(t30 t30Var, sz1 sz1Var) {
        return (Set) t30Var.d(sz1Var).get();
    }

    public static Set e(t30 t30Var, Class cls) {
        return t30Var.b(sz1.b(cls));
    }
}
