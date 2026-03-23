package defpackage;

import defpackage.q70;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract /* synthetic */ class oh {
    public static final t21 a(l80 l80Var, z70 z70Var, p80 p80Var, zr0 zr0Var) {
        z70 e = a80.e(l80Var, z70Var);
        fh2 a61Var = p80Var.c() ? new a61(e, zr0Var) : new fh2(e, true);
        a61Var.W0(p80Var, a61Var, zr0Var);
        return a61Var;
    }

    public static /* synthetic */ t21 b(l80 l80Var, z70 z70Var, p80 p80Var, zr0 zr0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            z70Var = sh0.m;
        }
        if ((i & 2) != 0) {
            p80Var = p80.DEFAULT;
        }
        return nh.a(l80Var, z70Var, p80Var, zr0Var);
    }

    public static final Object c(z70 z70Var, zr0 zr0Var, n70 n70Var) {
        Object X0;
        z70 e = n70Var.e();
        z70 d = a80.d(e, z70Var);
        c31.f(d);
        if (d == e) {
            s92 s92Var = new s92(d, n70Var);
            X0 = iu2.b(s92Var, s92Var, zr0Var);
        } else {
            q70.b bVar = q70.b;
            if (v11.a(d.b(bVar), e.b(bVar))) {
                hu2 hu2Var = new hu2(d, n70Var);
                z70 e2 = hu2Var.e();
                Object c = ap2.c(e2, null);
                try {
                    Object b = iu2.b(hu2Var, hu2Var, zr0Var);
                    ap2.a(e2, c);
                    X0 = b;
                } catch (Throwable th) {
                    ap2.a(e2, c);
                    throw th;
                }
            } else {
                wd0 wd0Var = new wd0(d, n70Var);
                aj.d(zr0Var, wd0Var, wd0Var, null, 4, null);
                X0 = wd0Var.X0();
            }
        }
        if (X0 == w11.c()) {
            la0.c(n70Var);
        }
        return X0;
    }
}
