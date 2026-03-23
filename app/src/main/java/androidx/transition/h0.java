package androidx.transition;

import android.graphics.Matrix;
import android.view.View;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class h0 extends g0 {
    h0() {
    }

    @Override // androidx.transition.d0
    public float c(View view) {
        float transitionAlpha;
        transitionAlpha = view.getTransitionAlpha();
        return transitionAlpha;
    }

    @Override // androidx.transition.e0, androidx.transition.d0
    public void e(View view, Matrix matrix) {
        view.setAnimationMatrix(matrix);
    }

    @Override // androidx.transition.f0, androidx.transition.d0
    public void f(View view, int i, int i2, int i3, int i4) {
        view.setLeftTopRightBottom(i, i2, i3, i4);
    }

    @Override // androidx.transition.d0
    public void g(View view, float f) {
        view.setTransitionAlpha(f);
    }

    @Override // androidx.transition.g0, androidx.transition.d0
    public void h(View view, int i) {
        view.setTransitionVisibility(i);
    }

    @Override // androidx.transition.e0, androidx.transition.d0
    public void i(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // androidx.transition.e0, androidx.transition.d0
    public void j(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
