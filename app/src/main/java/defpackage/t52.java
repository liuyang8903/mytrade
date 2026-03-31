package defpackage;

import java.io.InputStream;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class t52 {
    public static final a a = new a(null);

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        public final v52 a(InputStream inputStream) {
            k61.e(inputStream, "input");
            try {
                v52 V = v52.V(inputStream);
                k61.d(V, "{\n                Prefer…From(input)\n            }");
                return V;
            } catch (p61 e) {
                throw new ca0("Unable to parse preferences proto.", e);
            }
        }

        private a() {
        }
    }
}
