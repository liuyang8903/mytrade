package defpackage;

import defpackage.el2;
import java.util.concurrent.Executor;
import java.util.logging.Logger;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class hb0 implements a92 {
    private static final Logger f = Logger.getLogger(is2.class.getName());
    private final x33 a;
    private final Executor b;
    private final ib c;
    private final rj0 d;
    private final el2 e;

    public hb0(Executor executor, ib ibVar, x33 x33Var, rj0 rj0Var, el2 el2Var) {
        this.b = executor;
        this.c = ibVar;
        this.a = x33Var;
        this.d = rj0Var;
        this.e = el2Var;
    }

    public static /* synthetic */ Object b(hb0 hb0Var, zr2 zr2Var, kj0 kj0Var) {
        hb0Var.d.Q(zr2Var, kj0Var);
        hb0Var.a.a(zr2Var, 1);
        return null;
    }

    public static /* synthetic */ void c(final hb0 hb0Var, final zr2 zr2Var, ls2 ls2Var, kj0 kj0Var) {
        hb0Var.getClass();
        try {
            yr2 a = hb0Var.c.a(zr2Var.b());
            if (a == null) {
                String format = String.format("Transport backend '%s' is not registered", zr2Var.b());
                f.warning(format);
                ls2Var.a(new IllegalArgumentException(format));
            } else {
                final kj0 b = a.b(kj0Var);
                hb0Var.e.c(new el2.a() { // from class: fb0
                    @Override // el2.a
                    public final Object a() {
                        return hb0.b(hb0.this, zr2Var, b);
                    }
                });
                ls2Var.a(null);
            }
        } catch (Exception e) {
            f.warning("Error scheduling event " + e.getMessage());
            ls2Var.a(e);
        }
    }

    @Override // defpackage.a92
    public void a(final zr2 zr2Var, final kj0 kj0Var, final ls2 ls2Var) {
        this.b.execute(new Runnable() { // from class: eb0
            @Override // java.lang.Runnable
            public final void run() {
                hb0.c(hb0.this, zr2Var, ls2Var, kj0Var);
            }
        });
    }
}
