package defpackage;

import defpackage.v60;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class wz1 {
    static boolean[] a = new boolean[3];

    static void a(w60 w60Var, xb1 xb1Var, v60 v60Var) {
        v60Var.s = -1;
        v60Var.t = -1;
        v60.b bVar = w60Var.a0[0];
        v60.b bVar2 = v60.b.WRAP_CONTENT;
        if (bVar != bVar2 && v60Var.a0[0] == v60.b.MATCH_PARENT) {
            int i = v60Var.P.g;
            int U = w60Var.U() - v60Var.R.g;
            o60 o60Var = v60Var.P;
            o60Var.i = xb1Var.q(o60Var);
            o60 o60Var2 = v60Var.R;
            o60Var2.i = xb1Var.q(o60Var2);
            xb1Var.f(v60Var.P.i, i);
            xb1Var.f(v60Var.R.i, U);
            v60Var.s = 2;
            v60Var.J0(i, U);
        }
        if (w60Var.a0[1] == bVar2 || v60Var.a0[1] != v60.b.MATCH_PARENT) {
            return;
        }
        int i2 = v60Var.Q.g;
        int y = w60Var.y() - v60Var.S.g;
        o60 o60Var3 = v60Var.Q;
        o60Var3.i = xb1Var.q(o60Var3);
        o60 o60Var4 = v60Var.S;
        o60Var4.i = xb1Var.q(o60Var4);
        xb1Var.f(v60Var.Q.i, i2);
        xb1Var.f(v60Var.S.i, y);
        if (v60Var.m0 > 0 || v60Var.T() == 8) {
            o60 o60Var5 = v60Var.T;
            o60Var5.i = xb1Var.q(o60Var5);
            xb1Var.f(v60Var.T.i, v60Var.m0 + i2);
        }
        v60Var.t = 2;
        v60Var.a1(i2, y);
    }

    public static final boolean b(int i, int i2) {
        return (i & i2) == i2;
    }
}
