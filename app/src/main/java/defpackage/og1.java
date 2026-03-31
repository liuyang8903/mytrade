package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class og1 {
    private static final hm1 a(Throwable th, String str) {
        if (th != null) {
            throw th;
        }
        d();
        throw new r91();
    }

    static /* synthetic */ hm1 b(Throwable th, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            th = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        return a(th, str);
    }

    public static final boolean c(lg1 lg1Var) {
        return lg1Var.s0() instanceof hm1;
    }

    public static final Void d() {
        throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
    }

    public static final lg1 e(mg1 mg1Var, List list) {
        try {
            return mg1Var.b(list);
        } catch (Throwable th) {
            return a(th, mg1Var.a());
        }
    }
}
