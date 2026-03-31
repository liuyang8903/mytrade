package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract /* synthetic */ class bi {
    public static final Object a(f90 f90Var, bw0 bw0Var) {
        yl0 a;
        f90 k;
        Thread currentThread = Thread.currentThread();
        v80 v80Var = (v80) f90Var.c(v80.b);
        if (v80Var == null) {
            a = i13.a.b();
            k = j90.k(ox0.m, f90Var.U(a));
        } else {
            yl0 yl0Var = v80Var instanceof yl0 ? (yl0) v80Var : null;
            if (yl0Var != null) {
                yl0 yl0Var2 = yl0Var.D0() ? yl0Var : null;
                if (yl0Var2 != null) {
                    a = yl0Var2;
                    k = j90.k(ox0.m, f90Var);
                }
            }
            a = i13.a.a();
            k = j90.k(ox0.m, f90Var);
        }
        qf qfVar = new qf(k, currentThread, a);
        qfVar.Y0(aa0.m, qfVar, bw0Var);
        return qfVar.Z0();
    }

    public static /* synthetic */ Object b(f90 f90Var, bw0 bw0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            f90Var = fk0.m;
        }
        return ai.c(f90Var, bw0Var);
    }
}
