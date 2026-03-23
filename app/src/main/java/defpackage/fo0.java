package defpackage;

import defpackage.ns0;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract /* synthetic */ class fo0 {
    public static final vn0 a(vn0 vn0Var, int i, jh jhVar) {
        int i2;
        if (i < 0 && i != -2 && i != -1) {
            throw new IllegalArgumentException(("Buffer size should be non-negative, BUFFERED, or CONFLATED, but was " + i).toString());
        }
        if (i == -1 && jhVar != jh.SUSPEND) {
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (i == -1) {
            jhVar = jh.DROP_OLDEST;
            i2 = 0;
        } else {
            i2 = i;
        }
        jh jhVar2 = jhVar;
        if (vn0Var instanceof ns0) {
            return ns0.a.a((ns0) vn0Var, null, i2, jhVar2, 1, null);
        }
        return new uj(vn0Var, null, i2, jhVar2, 2, null);
    }

    public static /* synthetic */ vn0 b(vn0 vn0Var, int i, jh jhVar, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = -2;
        }
        if ((i2 & 2) != 0) {
            jhVar = jh.SUSPEND;
        }
        return bo0.c(vn0Var, i, jhVar);
    }

    private static final void c(z70 z70Var) {
        if (z70Var.b(t21.d) == null) {
            return;
        }
        throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + z70Var).toString());
    }

    public static final vn0 d(vn0 vn0Var) {
        return b(vn0Var, -1, null, 2, null);
    }

    public static final vn0 e(vn0 vn0Var, z70 z70Var) {
        c(z70Var);
        if (v11.a(z70Var, sh0.m)) {
            return vn0Var;
        }
        if (vn0Var instanceof ns0) {
            return ns0.a.a((ns0) vn0Var, z70Var, 0, null, 6, null);
        }
        return new uj(vn0Var, z70Var, 0, null, 12, null);
    }
}
