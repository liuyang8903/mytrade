package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class bn2 extends zm2 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a implements um2 {
        final /* synthetic */ Iterator a;

        public a(Iterator it) {
            this.a = it;
        }

        @Override // defpackage.um2
        public Iterator iterator() {
            return this.a;
        }
    }

    public static um2 d(Iterator it) {
        k61.e(it, "<this>");
        return e(new a(it));
    }

    public static um2 e(um2 um2Var) {
        k61.e(um2Var, "<this>");
        return um2Var instanceof n60 ? um2Var : new n60(um2Var);
    }

    public static um2 f(final Object obj, nv0 nv0Var) {
        k61.e(nv0Var, "nextFunction");
        return obj == null ? nk0.a : new ex0(new lv0() { // from class: an2
            @Override // defpackage.lv0
            public final Object invoke() {
                Object g;
                g = bn2.g(obj);
                return g;
            }
        }, nv0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object g(Object obj) {
        return obj;
    }
}
