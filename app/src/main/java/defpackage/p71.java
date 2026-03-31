package defpackage;

import defpackage.f90;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public interface p71 extends f90.b {
    public static final b d = b.m;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public static /* synthetic */ void a(p71 p71Var, CancellationException cancellationException, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i & 1) != 0) {
                cancellationException = null;
            }
            p71Var.e(cancellationException);
        }

        public static Object b(p71 p71Var, Object obj, bw0 bw0Var) {
            return f90.b.a.a(p71Var, obj, bw0Var);
        }

        public static f90.b c(p71 p71Var, f90.c cVar) {
            return f90.b.a.b(p71Var, cVar);
        }

        public static f90 d(p71 p71Var, f90.c cVar) {
            return f90.b.a.c(p71Var, cVar);
        }

        public static f90 e(p71 p71Var, f90 f90Var) {
            return f90.b.a.d(p71Var, f90Var);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b implements f90.c {
        static final /* synthetic */ b m = new b();

        private b() {
        }
    }

    boolean b();

    boolean d0();

    void e(CancellationException cancellationException);

    n00 g0(p00 p00Var);

    og0 h0(nv0 nv0Var);

    boolean isCancelled();

    og0 l(boolean z, boolean z2, nv0 nv0Var);

    boolean start();

    Object t(s80 s80Var);

    CancellationException v();
}
