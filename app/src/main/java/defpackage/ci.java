package defpackage;

import defpackage.v80;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class ci {
    public static final p71 a(w90 w90Var, f90 f90Var, aa0 aa0Var, bw0 bw0Var) {
        f90 k = j90.k(w90Var, f90Var);
        ps2 za1Var = aa0Var.f() ? new za1(k, bw0Var) : new ps2(k, true);
        za1Var.Y0(aa0Var, za1Var, bw0Var);
        return za1Var;
    }

    public static /* synthetic */ p71 b(w90 w90Var, f90 f90Var, aa0 aa0Var, bw0 bw0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            f90Var = fk0.m;
        }
        if ((i & 2) != 0) {
            aa0Var = aa0.m;
        }
        return ai.a(w90Var, f90Var, aa0Var, bw0Var);
    }

    public static final Object c(f90 f90Var, bw0 bw0Var, s80 s80Var) {
        Object Z0;
        f90 context = s80Var.getContext();
        f90 j = j90.j(context, f90Var);
        x71.f(j);
        if (j == context) {
            ok2 ok2Var = new ok2(j, s80Var);
            Z0 = s73.b(ok2Var, ok2Var, bw0Var);
        } else {
            v80.b bVar = v80.b;
            if (k61.a(j.c(bVar), context.c(bVar))) {
                r73 r73Var = new r73(j, s80Var);
                f90 context2 = r73Var.getContext();
                Object i = g13.i(context2, null);
                try {
                    Object b = s73.b(r73Var, r73Var, bw0Var);
                    g13.f(context2, i);
                    Z0 = b;
                } catch (Throwable th) {
                    g13.f(context2, i);
                    throw th;
                }
            } else {
                zf0 zf0Var = new zf0(j, s80Var);
                rj.c(bw0Var, zf0Var, zf0Var);
                Z0 = zf0Var.Z0();
            }
        }
        if (Z0 == l61.e()) {
            jc0.c(s80Var);
        }
        return Z0;
    }
}
