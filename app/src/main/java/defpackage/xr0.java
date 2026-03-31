package defpackage;

import defpackage.pw0;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract /* synthetic */ class xr0 {
    public static final nr0 a(nr0 nr0Var, int i, th thVar) {
        if (i < 0 && i != -2 && i != -1) {
            throw new IllegalArgumentException(("Buffer size should be non-negative, BUFFERED, or CONFLATED, but was " + i).toString());
        }
        if (i == -1 && thVar != th.m) {
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (i == -1) {
            thVar = th.n;
            i = 0;
        }
        int i2 = i;
        th thVar2 = thVar;
        if (nr0Var instanceof pw0) {
            return pw0.a.a((pw0) nr0Var, null, i2, thVar2, 1, null);
        }
        return new mk(nr0Var, null, i2, thVar2, 2, null);
    }

    public static /* synthetic */ nr0 b(nr0 nr0Var, int i, th thVar, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = -2;
        }
        if ((i2 & 2) != 0) {
            thVar = th.m;
        }
        return tr0.c(nr0Var, i, thVar);
    }

    private static final void c(f90 f90Var) {
        if (f90Var.c(p71.d) == null) {
            return;
        }
        throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + f90Var).toString());
    }

    public static final nr0 d(nr0 nr0Var) {
        return b(nr0Var, -1, null, 2, null);
    }

    public static final nr0 e(nr0 nr0Var, f90 f90Var) {
        c(f90Var);
        if (k61.a(f90Var, fk0.m)) {
            return nr0Var;
        }
        if (nr0Var instanceof pw0) {
            return pw0.a.a((pw0) nr0Var, f90Var, 0, null, 6, null);
        }
        return new mk(nr0Var, f90Var, 0, null, 12, null);
    }
}
