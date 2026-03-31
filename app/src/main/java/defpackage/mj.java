package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public interface mj extends s80 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public static /* synthetic */ boolean a(mj mjVar, Throwable th, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i & 1) != 0) {
                th = null;
            }
            return mjVar.p(th);
        }
    }

    void f(nv0 nv0Var);

    void i(m90 m90Var, Object obj);

    Object k(Object obj, Object obj2, dw0 dw0Var);

    void n(Object obj, dw0 dw0Var);

    boolean p(Throwable th);

    void y(Object obj);
}
