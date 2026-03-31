package defpackage;

import defpackage.f90;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public interface v80 extends f90.b {
    public static final b b = b.m;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public static f90.b a(v80 v80Var, f90.c cVar) {
            k61.e(cVar, "key");
            if (!(cVar instanceof i)) {
                if (v80.b != cVar) {
                    return null;
                }
                k61.c(v80Var, "null cannot be cast to non-null type E of kotlin.coroutines.ContinuationInterceptor.get");
                return v80Var;
            }
            i iVar = (i) cVar;
            if (iVar.a(v80Var.getKey())) {
                f90.b b = iVar.b(v80Var);
                if (dy1.a(b)) {
                    return b;
                }
            }
            return null;
        }

        public static f90 b(v80 v80Var, f90.c cVar) {
            k61.e(cVar, "key");
            if (!(cVar instanceof i)) {
                return v80.b == cVar ? fk0.m : v80Var;
            }
            i iVar = (i) cVar;
            return (!iVar.a(v80Var.getKey()) || iVar.b(v80Var) == null) ? v80Var : fk0.m;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b implements f90.c {
        static final /* synthetic */ b m = new b();

        private b() {
        }
    }

    s80 B(s80 s80Var);

    void q(s80 s80Var);
}
