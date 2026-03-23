package androidx.transition;

import android.graphics.Matrix;
import android.view.View;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class e0 extends d0 {
    private static boolean f = true;
    private static boolean g = true;
    private static boolean h = true;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class a {
        static void a(View view, Matrix matrix) {
            view.setAnimationMatrix(matrix);
        }

        static void b(View view, Matrix matrix) {
            view.transformMatrixToGlobal(matrix);
        }

        static void c(View view, Matrix matrix) {
            view.transformMatrixToLocal(matrix);
        }
    }

    e0() {
    }

    @Override // androidx.transition.d0
    public void e(View view, Matrix matrix) {
        if (f) {
            try {
                a.a(view, matrix);
            } catch (NoSuchMethodError unused) {
                f = false;
            }
        }
    }

    @Override // androidx.transition.d0
    public void i(View view, Matrix matrix) {
        if (g) {
            try {
                a.b(view, matrix);
            } catch (NoSuchMethodError unused) {
                g = false;
            }
        }
    }

    @Override // androidx.transition.d0
    public void j(View view, Matrix matrix) {
        if (h) {
            try {
                a.c(view, matrix);
            } catch (NoSuchMethodError unused) {
                h = false;
            }
        }
    }
}
