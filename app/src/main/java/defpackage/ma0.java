package defpackage;

import defpackage.b52;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class ma0 {
    public static final String a(Object obj) {
        return obj.getClass().getSimpleName();
    }

    public static final String b(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final String c(n70 n70Var) {
        Object a;
        if (n70Var instanceof ud0) {
            return n70Var.toString();
        }
        try {
            b52.a aVar = b52.m;
            a = b52.a(n70Var + '@' + b(n70Var));
        } catch (Throwable th) {
            b52.a aVar2 = b52.m;
            a = b52.a(g52.a(th));
        }
        if (b52.b(a) != null) {
            a = n70Var.getClass().getName() + '@' + b(n70Var);
        }
        return (String) a;
    }
}
