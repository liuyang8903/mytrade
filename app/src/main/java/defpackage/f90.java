package defpackage;

import defpackage.f90;
import defpackage.v80;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public interface f90 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public static f90 b(f90 f90Var, f90 f90Var2) {
            k61.e(f90Var2, "context");
            return f90Var2 == fk0.m ? f90Var : (f90) f90Var2.x(f90Var, new bw0() { // from class: e90
                @Override // defpackage.bw0
                public final Object invoke(Object obj, Object obj2) {
                    f90 c;
                    c = f90.a.c((f90) obj, (f90.b) obj2);
                    return c;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static f90 c(f90 f90Var, b bVar) {
            k61.e(f90Var, "acc");
            k61.e(bVar, "element");
            f90 A = f90Var.A(bVar.getKey());
            fk0 fk0Var = fk0.m;
            if (A == fk0Var) {
                return bVar;
            }
            v80.b bVar2 = v80.b;
            v80 v80Var = (v80) A.c(bVar2);
            if (v80Var == null) {
                return new d30(A, bVar);
            }
            f90 A2 = A.A(bVar2);
            return A2 == fk0Var ? new d30(bVar, v80Var) : new d30(new d30(A2, bVar), v80Var);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface b extends f90 {

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        public static final class a {
            public static Object a(b bVar, Object obj, bw0 bw0Var) {
                k61.e(bw0Var, "operation");
                return bw0Var.invoke(obj, bVar);
            }

            public static b b(b bVar, c cVar) {
                k61.e(cVar, "key");
                if (!k61.a(bVar.getKey(), cVar)) {
                    return null;
                }
                k61.c(bVar, "null cannot be cast to non-null type E of kotlin.coroutines.CoroutineContext.Element.get");
                return bVar;
            }

            public static f90 c(b bVar, c cVar) {
                k61.e(cVar, "key");
                return k61.a(bVar.getKey(), cVar) ? fk0.m : bVar;
            }

            public static f90 d(b bVar, f90 f90Var) {
                k61.e(f90Var, "context");
                return a.b(bVar, f90Var);
            }
        }

        @Override // defpackage.f90
        b c(c cVar);

        c getKey();
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface c {
    }

    f90 A(c cVar);

    f90 U(f90 f90Var);

    b c(c cVar);

    Object x(Object obj, bw0 bw0Var);
}
