package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class gs2 {
    public static final a a = new a(null);

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        public static /* synthetic */ gs2 b(a aVar, Object obj, String str, b bVar, ie1 ie1Var, int i, Object obj2) {
            if ((i & 2) != 0) {
                bVar = zh.a.a();
            }
            if ((i & 4) != 0) {
                ie1Var = u4.a;
            }
            return aVar.a(obj, str, bVar, ie1Var);
        }

        public final gs2 a(Object obj, String str, b bVar, ie1 ie1Var) {
            k61.e(obj, "<this>");
            k61.e(str, "tag");
            k61.e(bVar, "verificationMode");
            k61.e(ie1Var, "logger");
            return new la3(obj, str, bVar, ie1Var);
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public enum b {
        STRICT,
        LOG,
        QUIET
    }

    public abstract Object a();

    protected final String b(Object obj, String str) {
        k61.e(obj, "value");
        k61.e(str, "message");
        return str + " value: " + obj;
    }

    public abstract gs2 c(String str, nv0 nv0Var);
}
