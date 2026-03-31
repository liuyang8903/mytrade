package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class q90 {
    public static final void a(f90 f90Var, Throwable th) {
        try {
            n90 n90Var = (n90) f90Var.c(n90.c);
            if (n90Var != null) {
                n90Var.u(f90Var, th);
            } else {
                p90.a(f90Var, th);
            }
        } catch (Throwable th2) {
            p90.a(f90Var, b(th, th2));
        }
    }

    public static final Throwable b(Throwable th, Throwable th2) {
        if (th == th2) {
            return th;
        }
        RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
        nm0.a(runtimeException, th);
        return runtimeException;
    }
}
