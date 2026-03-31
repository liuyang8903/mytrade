package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public interface ej extends ew1 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a implements ej {
        private final nv0 a;

        public a(nv0 nv0Var) {
            this.a = nv0Var;
        }

        @Override // defpackage.ej
        public void a(Throwable th) {
            this.a.invoke(th);
        }

        public String toString() {
            return "CancelHandler.UserSupplied[" + kc0.a(this.a) + '@' + kc0.b(this) + ']';
        }
    }

    void a(Throwable th);
}
