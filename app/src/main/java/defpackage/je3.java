package defpackage;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import androidx.window.extensions.layout.WindowLayoutComponent;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public interface je3 {
    public static final a a = a.a;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        private static final boolean b = false;
        static final /* synthetic */ a a = new a();
        private static final String c = kd2.b(je3.class).b();
        private static ke3 d = jk0.a;

        private a() {
        }

        public final je3 a(Context context) {
            k61.e(context, "context");
            return d.a(new le3(mg3.a, b(context)));
        }

        public final ae3 b(Context context) {
            k61.e(context, "context");
            wn0 wn0Var = null;
            try {
                WindowLayoutComponent m = ri2.a.m();
                if (m != null) {
                    wn0Var = new wn0(m);
                }
            } catch (Throwable unused) {
                if (b) {
                    Log.d(c, "Failed to load WindowExtensions");
                }
            }
            return wn0Var == null ? vq2.c.a(context) : wn0Var;
        }
    }

    nr0 a(Activity activity);
}
