package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class az1 {
    public static final void a(nv0 nv0Var, Object obj, f90 f90Var) {
        p73 b = b(nv0Var, obj, null);
        if (b != null) {
            q90.a(f90Var, b);
        }
    }

    public static final p73 b(nv0 nv0Var, Object obj, p73 p73Var) {
        try {
            nv0Var.invoke(obj);
            return p73Var;
        } catch (Throwable th) {
            if (p73Var != null && p73Var.getCause() != th) {
                nm0.a(p73Var, th);
                return p73Var;
            }
            return new p73("Exception in undelivered element handler for " + obj, th);
        }
    }

    public static /* synthetic */ p73 c(nv0 nv0Var, Object obj, p73 p73Var, int i, Object obj2) {
        if ((i & 2) != 0) {
            p73Var = null;
        }
        return b(nv0Var, obj, p73Var);
    }
}
