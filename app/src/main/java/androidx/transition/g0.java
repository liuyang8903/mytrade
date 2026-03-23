package androidx.transition;

import android.os.Build;
import android.view.View;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class g0 extends f0 {
    private static boolean j = true;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class a {
        static void a(View view, int i) {
            view.setTransitionVisibility(i);
        }
    }

    g0() {
    }

    @Override // androidx.transition.d0
    public void h(View view, int i) {
        if (Build.VERSION.SDK_INT == 28) {
            super.h(view, i);
        } else if (j) {
            try {
                a.a(view, i);
            } catch (NoSuchMethodError unused) {
                j = false;
            }
        }
    }
}
