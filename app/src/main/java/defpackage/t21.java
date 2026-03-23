package defpackage;

import defpackage.z70;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public interface t21 extends z70.b {
    public static final b d = b.m;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public static /* synthetic */ void a(t21 t21Var, CancellationException cancellationException, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i & 1) != 0) {
                cancellationException = null;
            }
            t21Var.c(cancellationException);
        }

        public static Object b(t21 t21Var, Object obj, zr0 zr0Var) {
            return z70.b.a.a(t21Var, obj, zr0Var);
        }

        public static z70.b c(t21 t21Var, z70.c cVar) {
            return z70.b.a.b(t21Var, cVar);
        }

        public static /* synthetic */ ke0 d(t21 t21Var, boolean z, boolean z2, lr0 lr0Var, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invokeOnCompletion");
            }
            if ((i & 1) != 0) {
                z = false;
            }
            if ((i & 2) != 0) {
                z2 = true;
            }
            return t21Var.g(z, z2, lr0Var);
        }

        public static z70 e(t21 t21Var, z70.c cVar) {
            return z70.b.a.c(t21Var, cVar);
        }

        public static z70 f(t21 t21Var, z70 z70Var) {
            return z70.b.a.d(t21Var, z70Var);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b implements z70.c {
        static final /* synthetic */ b m = new b();

        private b() {
        }
    }

    boolean a();

    boolean a0();

    vz b0(xz xzVar);

    void c(CancellationException cancellationException);

    ke0 c0(lr0 lr0Var);

    ke0 g(boolean z, boolean z2, lr0 lr0Var);

    t21 getParent();

    boolean isCancelled();

    Object n(n70 n70Var);

    CancellationException r();

    boolean start();
}
