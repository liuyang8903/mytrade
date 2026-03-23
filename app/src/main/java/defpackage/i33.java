package defpackage;

import android.content.Context;
import java.util.List;
import java.util.UUID;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class i33 {
    public static final a a = new a(null);

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        public i33 a(Context context) {
            v11.e(context, "context");
            l33 m = l33.m(context);
            v11.d(m, "getInstance(context)");
            return m;
        }

        public void b(Context context, androidx.work.a aVar) {
            v11.e(context, "context");
            v11.e(aVar, "configuration");
            l33.g(context, aVar);
        }

        private a() {
        }
    }

    public static i33 e(Context context) {
        return a.a(context);
    }

    public static void g(Context context, androidx.work.a aVar) {
        a.b(context, aVar);
    }

    public final n23 a(br1 br1Var) {
        v11.e(br1Var, "request");
        return b(j10.d(br1Var));
    }

    public abstract n23 b(List list);

    public final rr1 c(w33 w33Var) {
        v11.e(w33Var, "request");
        return d(j10.d(w33Var));
    }

    public abstract rr1 d(List list);

    public abstract vn0 f(UUID uuid);
}
