package defpackage;

import android.content.Context;
import java.util.List;
import java.util.UUID;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ei3 {
    public static final a a = new a(null);

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        public ei3 a(Context context) {
            k61.e(context, "context");
            hi3 m = hi3.m(context);
            k61.d(m, "getInstance(...)");
            return m;
        }

        public void b(Context context, androidx.work.a aVar) {
            k61.e(context, "context");
            k61.e(aVar, "configuration");
            hi3.g(context, aVar);
        }

        private a() {
        }
    }

    public static ei3 e(Context context) {
        return a.a(context);
    }

    public static void g(Context context, androidx.work.a aVar) {
        a.b(context, aVar);
    }

    public final tg3 a(cz1 cz1Var) {
        k61.e(cz1Var, "request");
        return b(j20.d(cz1Var));
    }

    public abstract tg3 b(List list);

    public final rz1 c(wi3 wi3Var) {
        k61.e(wi3Var, "request");
        return d(j20.d(wi3Var));
    }

    public abstract rz1 d(List list);

    public abstract nr0 f(UUID uuid);
}
