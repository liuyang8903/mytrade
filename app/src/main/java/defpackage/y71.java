package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class y71 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    /* synthetic */ class a extends ow0 implements nv0 {
        a(Object obj) {
            super(1, obj, z71.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0);
        }

        @Override // defpackage.nv0
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            k((Throwable) obj);
            return b83.a;
        }

        public final void k(Throwable th) {
            ((z71) this.n).x(th);
        }
    }

    public static final c40 a(p71 p71Var) {
        return new r71(p71Var);
    }

    public static /* synthetic */ c40 b(p71 p71Var, int i, Object obj) {
        if ((i & 1) != 0) {
            p71Var = null;
        }
        return x71.a(p71Var);
    }

    public static final void c(f90 f90Var, CancellationException cancellationException) {
        p71 p71Var = (p71) f90Var.c(p71.d);
        if (p71Var != null) {
            p71Var.e(cancellationException);
        }
    }

    public static /* synthetic */ void d(f90 f90Var, CancellationException cancellationException, int i, Object obj) {
        if ((i & 1) != 0) {
            cancellationException = null;
        }
        x71.c(f90Var, cancellationException);
    }

    public static final og0 e(p71 p71Var, og0 og0Var) {
        return i(p71Var, false, new qg0(og0Var), 1, null);
    }

    public static final void f(f90 f90Var) {
        p71 p71Var = (p71) f90Var.c(p71.d);
        if (p71Var != null) {
            x71.g(p71Var);
        }
    }

    public static final void g(p71 p71Var) {
        if (!p71Var.b()) {
            throw p71Var.v();
        }
    }

    public static final og0 h(p71 p71Var, boolean z, z71 z71Var) {
        return p71Var instanceof e81 ? ((e81) p71Var).t0(z, z71Var) : p71Var.l(z71Var.w(), z, new a(z71Var));
    }

    public static /* synthetic */ og0 i(p71 p71Var, boolean z, z71 z71Var, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return x71.h(p71Var, z, z71Var);
    }
}
