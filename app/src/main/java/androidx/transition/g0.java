package androidx.transition;

import android.os.Build;
import android.view.View;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class g0 extends f0 {
    private static boolean h = true;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class a {
        static void a(View view, int i) {
            view.setTransitionVisibility(i);
        }
    }

    g0() {
    }

    @Override // androidx.transition.d0
    public void g(View view, int i) {
        if (Build.VERSION.SDK_INT == 28) {
            super.g(view, i);
        } else if (h) {
            try {
                a.a(view, i);
            } catch (NoSuchMethodError unused) {
                h = false;
            }
        }
    }
}
