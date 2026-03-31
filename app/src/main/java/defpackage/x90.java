package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class x90 {
    public static final w90 a(f90 f90Var) {
        c40 b;
        if (f90Var.c(p71.d) == null) {
            b = y71.b(null, 1, null);
            f90Var = f90Var.U(b);
        }
        return new o80(f90Var);
    }

    public static final void b(w90 w90Var, CancellationException cancellationException) {
        p71 p71Var = (p71) w90Var.E().c(p71.d);
        if (p71Var != null) {
            p71Var.e(cancellationException);
            return;
        }
        throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + w90Var).toString());
    }

    public static /* synthetic */ void c(w90 w90Var, CancellationException cancellationException, int i, Object obj) {
        if ((i & 1) != 0) {
            cancellationException = null;
        }
        b(w90Var, cancellationException);
    }

    public static final Object d(bw0 bw0Var, s80 s80Var) {
        ok2 ok2Var = new ok2(s80Var.getContext(), s80Var);
        Object b = s73.b(ok2Var, ok2Var, bw0Var);
        if (b == l61.e()) {
            jc0.c(s80Var);
        }
        return b;
    }

    public static final void e(w90 w90Var) {
        x71.f(w90Var.E());
    }

    public static final boolean f(w90 w90Var) {
        p71 p71Var = (p71) w90Var.E().c(p71.d);
        if (p71Var != null) {
            return p71Var.b();
        }
        return true;
    }
}
