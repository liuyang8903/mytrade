package defpackage;

import defpackage.we2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class kc0 {
    public static final String a(Object obj) {
        return obj.getClass().getSimpleName();
    }

    public static final String b(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final String c(s80 s80Var) {
        Object b;
        if (s80Var instanceof xf0) {
            return ((xf0) s80Var).toString();
        }
        try {
            we2.a aVar = we2.n;
            b = we2.b(s80Var + '@' + b(s80Var));
        } catch (Throwable th) {
            we2.a aVar2 = we2.n;
            b = we2.b(bf2.a(th));
        }
        if (we2.d(b) != null) {
            b = s80Var.getClass().getName() + '@' + b(s80Var);
        }
        return (String) b;
    }
}
