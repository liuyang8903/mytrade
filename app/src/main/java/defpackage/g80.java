package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class g80 {
    public static final void a(z70 z70Var, Throwable th) {
        try {
            d80 d80Var = (d80) z70Var.b(d80.c);
            if (d80Var != null) {
                d80Var.q(z70Var, th);
            } else {
                f80.a(z70Var, th);
            }
        } catch (Throwable th2) {
            f80.a(z70Var, b(th, th2));
        }
    }

    public static final Throwable b(Throwable th, Throwable th2) {
        if (th == th2) {
            return th;
        }
        RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
        ak0.a(runtimeException, th);
        return runtimeException;
    }
}
