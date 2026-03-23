package defpackage;

import defpackage.o50;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class wr1 {
    static boolean[] a = new boolean[3];

    static void a(p50 p50Var, y61 y61Var, o50 o50Var) {
        o50Var.j = -1;
        o50Var.k = -1;
        o50.b bVar = p50Var.O[0];
        o50.b bVar2 = o50.b.WRAP_CONTENT;
        if (bVar != bVar2 && o50Var.O[0] == o50.b.MATCH_PARENT) {
            int i = o50Var.D.e;
            int Q = p50Var.Q() - o50Var.F.e;
            h50 h50Var = o50Var.D;
            h50Var.g = y61Var.q(h50Var);
            h50 h50Var2 = o50Var.F;
            h50Var2.g = y61Var.q(h50Var2);
            y61Var.f(o50Var.D.g, i);
            y61Var.f(o50Var.F.g, Q);
            o50Var.j = 2;
            o50Var.l0(i, Q);
        }
        if (p50Var.O[1] == bVar2 || o50Var.O[1] != o50.b.MATCH_PARENT) {
            return;
        }
        int i2 = o50Var.E.e;
        int w = p50Var.w() - o50Var.G.e;
        h50 h50Var3 = o50Var.E;
        h50Var3.g = y61Var.q(h50Var3);
        h50 h50Var4 = o50Var.G;
        h50Var4.g = y61Var.q(h50Var4);
        y61Var.f(o50Var.E.g, i2);
        y61Var.f(o50Var.G.g, w);
        if (o50Var.a0 > 0 || o50Var.P() == 8) {
            h50 h50Var5 = o50Var.H;
            h50Var5.g = y61Var.q(h50Var5);
            y61Var.f(o50Var.H.g, o50Var.a0 + i2);
        }
        o50Var.k = 2;
        o50Var.A0(i2, w);
    }

    public static final boolean b(int i, int i2) {
        return (i & i2) == i2;
    }
}
