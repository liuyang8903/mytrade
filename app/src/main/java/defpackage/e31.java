package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract /* synthetic */ class e31 {
    public static final c30 a(t21 t21Var) {
        return new w21(t21Var);
    }

    public static /* synthetic */ c30 b(t21 t21Var, int i, Object obj) {
        if ((i & 1) != 0) {
            t21Var = null;
        }
        return c31.a(t21Var);
    }

    public static final void c(z70 z70Var, CancellationException cancellationException) {
        t21 t21Var = (t21) z70Var.b(t21.d);
        if (t21Var != null) {
            t21Var.c(cancellationException);
        }
    }

    public static /* synthetic */ void d(z70 z70Var, CancellationException cancellationException, int i, Object obj) {
        if ((i & 1) != 0) {
            cancellationException = null;
        }
        c31.c(z70Var, cancellationException);
    }

    public static final void e(z70 z70Var) {
        t21 t21Var = (t21) z70Var.b(t21.d);
        if (t21Var != null) {
            c31.g(t21Var);
        }
    }

    public static final void f(t21 t21Var) {
        if (!t21Var.a()) {
            throw t21Var.r();
        }
    }
}
