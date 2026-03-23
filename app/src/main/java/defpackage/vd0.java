package defpackage;

import defpackage.b52;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class vd0 {
    private static final qk2 a = new qk2("UNDEFINED");
    public static final qk2 b = new qk2("REUSABLE_CLAIMED");

    public static final void b(n70 n70Var, Object obj, lr0 lr0Var) {
        if (!(n70Var instanceof ud0)) {
            n70Var.i(obj);
            return;
        }
        ud0 ud0Var = (ud0) n70Var;
        Object c = j30.c(obj, lr0Var);
        if (ud0Var.p.h0(ud0Var.e())) {
            ud0Var.r = c;
            ud0Var.o = 1;
            ud0Var.p.X(ud0Var.e(), ud0Var);
            return;
        }
        lj0 a2 = bp2.a.a();
        if (a2.p0()) {
            ud0Var.r = c;
            ud0Var.o = 1;
            a2.l0(ud0Var);
            return;
        }
        a2.n0(true);
        try {
            t21 t21Var = (t21) ud0Var.e().b(t21.d);
            if (t21Var == null || t21Var.a()) {
                n70 n70Var2 = ud0Var.q;
                Object obj2 = ud0Var.s;
                z70 e = n70Var2.e();
                Object c2 = ap2.c(e, obj2);
                hu2 g = c2 != ap2.a ? a80.g(n70Var2, e, c2) : null;
                try {
                    ud0Var.q.i(obj);
                    qu2 qu2Var = qu2.a;
                } finally {
                    if (g == null || g.X0()) {
                        ap2.a(e, c2);
                    }
                }
            } else {
                CancellationException r = t21Var.r();
                ud0Var.b(c, r);
                b52.a aVar = b52.m;
                ud0Var.i(b52.a(g52.a(r)));
            }
            while (a2.r0()) {
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public static /* synthetic */ void c(n70 n70Var, Object obj, lr0 lr0Var, int i, Object obj2) {
        if ((i & 2) != 0) {
            lr0Var = null;
        }
        b(n70Var, obj, lr0Var);
    }

    public static final boolean d(ud0 ud0Var) {
        qu2 qu2Var = qu2.a;
        lj0 a2 = bp2.a.a();
        if (a2.q0()) {
            return false;
        }
        if (a2.p0()) {
            ud0Var.r = qu2Var;
            ud0Var.o = 1;
            a2.l0(ud0Var);
            return true;
        }
        a2.n0(true);
        try {
            ud0Var.run();
            do {
            } while (a2.r0());
        } finally {
            try {
                return false;
            } finally {
            }
        }
        return false;
    }
}
