package defpackage;

import defpackage.b52;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class j30 {
    public static final Object a(Object obj, n70 n70Var) {
        if (!(obj instanceof f30)) {
            return b52.a(obj);
        }
        b52.a aVar = b52.m;
        return b52.a(g52.a(((f30) obj).a));
    }

    public static final Object b(Object obj, wi wiVar) {
        Throwable b = b52.b(obj);
        return b == null ? obj : new f30(b, false, 2, null);
    }

    public static final Object c(Object obj, lr0 lr0Var) {
        Throwable b = b52.b(obj);
        return b == null ? lr0Var != null ? new g30(obj, lr0Var) : obj : new f30(b, false, 2, null);
    }

    public static /* synthetic */ Object d(Object obj, lr0 lr0Var, int i, Object obj2) {
        if ((i & 1) != 0) {
            lr0Var = null;
        }
        return c(obj, lr0Var);
    }
}
