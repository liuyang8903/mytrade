package defpackage;

import defpackage.gx2;
import java.util.concurrent.Executor;
import java.util.logging.Logger;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class fd0 implements rj2 {
    private static final Logger f = Logger.getLogger(y43.class.getName());
    private final xi3 a;
    private final Executor b;
    private final mb c;
    private final em0 d;
    private final gx2 e;

    public fd0(Executor executor, mb mbVar, xi3 xi3Var, em0 em0Var, gx2 gx2Var) {
        this.b = executor;
        this.c = mbVar;
        this.a = xi3Var;
        this.d = em0Var;
        this.e = gx2Var;
    }

    public static /* synthetic */ Object b(fd0 fd0Var, p43 p43Var, xl0 xl0Var) {
        fd0Var.d.W(p43Var, xl0Var);
        fd0Var.a.a(p43Var, 1);
        return null;
    }

    public static /* synthetic */ void c(final fd0 fd0Var, final p43 p43Var, b53 b53Var, xl0 xl0Var) {
        fd0Var.getClass();
        try {
            o43 a = fd0Var.c.a(p43Var.b());
            if (a == null) {
                String format = String.format("Transport backend '%s' is not registered", p43Var.b());
                f.warning(format);
                b53Var.a(new IllegalArgumentException(format));
            } else {
                final xl0 b = a.b(xl0Var);
                fd0Var.e.e(new gx2.a() { // from class: dd0
                    @Override // gx2.a
                    public final Object h() {
                        return fd0.b(fd0.this, p43Var, b);
                    }
                });
                b53Var.a(null);
            }
        } catch (Exception e) {
            f.warning("Error scheduling event " + e.getMessage());
            b53Var.a(e);
        }
    }

    @Override // defpackage.rj2
    public void a(final p43 p43Var, final xl0 xl0Var, final b53 b53Var) {
        this.b.execute(new Runnable() { // from class: cd0
            @Override // java.lang.Runnable
            public final void run() {
                fd0.c(fd0.this, p43Var, b53Var, xl0Var);
            }
        });
    }
}
