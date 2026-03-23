package defpackage;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import androidx.window.extensions.layout.WindowLayoutComponent;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public interface i03 {
    public static final a a = a.a;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        private static final boolean b = false;
        static final /* synthetic */ a a = new a();
        private static final String c = s32.b(i03.class).b();
        private static j03 d = wh0.a;

        private a() {
        }

        public final i03 a(Context context) {
            v11.e(context, "context");
            return d.a(new k03(i23.a, b(context)));
        }

        public final d03 b(Context context) {
            v11.e(context, "context");
            cl0 cl0Var = null;
            try {
                WindowLayoutComponent m = b82.a.m();
                if (m != null) {
                    cl0Var = new cl0(m);
                }
            } catch (Throwable unused) {
                if (b) {
                    Log.d(c, "Failed to load WindowExtensions");
                }
            }
            return cl0Var == null ? pf2.c.a(context) : cl0Var;
        }
    }

    vn0 a(Activity activity);
}
