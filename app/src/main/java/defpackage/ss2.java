package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public interface ss2 {
    public static final a a = a.a;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        static final /* synthetic */ a a = new a();

        private a() {
        }

        public static /* synthetic */ ss2 c(a aVar, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = true;
            }
            return aVar.b(z);
        }

        public final ss2 a() {
            return c(this, false, 1, null);
        }

        public final ss2 b(boolean z) {
            ts2 ts2Var = new ts2();
            return z ? new lx2(ts2Var) : ts2Var;
        }
    }

    qs2 a(aj3 aj3Var);

    qs2 b(uh3 uh3Var);

    qs2 c(uh3 uh3Var);

    boolean d(uh3 uh3Var);

    List remove(String str);
}
