package defpackage;

import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class mb1 {
    private static final ig1 a(Throwable th, String str) {
        if (th != null) {
            throw th;
        }
        d();
        throw new u41();
    }

    static /* synthetic */ ig1 b(Throwable th, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            th = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        return a(th, str);
    }

    public static final boolean c(jb1 jb1Var) {
        return jb1Var.j0() instanceof ig1;
    }

    public static final Void d() {
        throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
    }

    public static final jb1 e(kb1 kb1Var, List list) {
        try {
            return kb1Var.b(list);
        } catch (Throwable th) {
            return a(th, kb1Var.a());
        }
    }
}
