package androidx.transition;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import defpackage.ka2;
import defpackage.w00;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class Explode extends Visibility {
    private static final TimeInterpolator c0 = new DecelerateInterpolator();
    private static final TimeInterpolator d0 = new AccelerateInterpolator();
    private int[] b0;

    public Explode(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b0 = new int[2];
        p0(new w00());
    }

    private static float B0(float f, float f2) {
        return (float) Math.sqrt((f * f) + (f2 * f2));
    }

    private static float C0(View view, int i, int i2) {
        return B0(Math.max(i, view.getWidth() - i), Math.max(i2, view.getHeight() - i2));
    }

    private void D0(View view, Rect rect, int[] iArr) {
        int centerY;
        int i;
        view.getLocationOnScreen(this.b0);
        int[] iArr2 = this.b0;
        int i2 = iArr2[0];
        int i3 = iArr2[1];
        Rect B = B();
        if (B == null) {
            i = (view.getWidth() / 2) + i2 + Math.round(view.getTranslationX());
            centerY = (view.getHeight() / 2) + i3 + Math.round(view.getTranslationY());
        } else {
            int centerX = B.centerX();
            centerY = B.centerY();
            i = centerX;
        }
        float centerX2 = rect.centerX() - i;
        float centerY2 = rect.centerY() - centerY;
        if (centerX2 == 0.0f && centerY2 == 0.0f) {
            centerX2 = ((float) (Math.random() * 2.0d)) - 1.0f;
            centerY2 = ((float) (Math.random() * 2.0d)) - 1.0f;
        }
        float B0 = B0(centerX2, centerY2);
        float C0 = C0(view, i - i2, centerY - i3);
        iArr[0] = Math.round((centerX2 / B0) * C0);
        iArr[1] = Math.round(C0 * (centerY2 / B0));
    }

    private void t0(y yVar) {
        View view = yVar.b;
        view.getLocationOnScreen(this.b0);
        int[] iArr = this.b0;
        int i = iArr[0];
        int i2 = iArr[1];
        yVar.a.put("android:explode:screenBounds", new Rect(i, i2, view.getWidth() + i, view.getHeight() + i2));
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public void m(y yVar) {
        super.m(yVar);
        t0(yVar);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public void p(y yVar) {
        super.p(yVar);
        t0(yVar);
    }

    @Override // androidx.transition.Visibility
    public Animator w0(ViewGroup viewGroup, View view, y yVar, y yVar2) {
        if (yVar2 == null) {
            return null;
        }
        Rect rect = (Rect) yVar2.a.get("android:explode:screenBounds");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        D0(viewGroup, rect, this.b0);
        int[] iArr = this.b0;
        return a0.a(view, yVar2, rect.left, rect.top, translationX + iArr[0], translationY + iArr[1], translationX, translationY, c0, this);
    }

    @Override // androidx.transition.Visibility
    public Animator y0(ViewGroup viewGroup, View view, y yVar, y yVar2) {
        float f;
        float f2;
        if (yVar == null) {
            return null;
        }
        Rect rect = (Rect) yVar.a.get("android:explode:screenBounds");
        int i = rect.left;
        int i2 = rect.top;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) yVar.b.getTag(ka2.i);
        if (iArr != null) {
            f = (r7 - rect.left) + translationX;
            f2 = (r0 - rect.top) + translationY;
            rect.offsetTo(iArr[0], iArr[1]);
        } else {
            f = translationX;
            f2 = translationY;
        }
        D0(viewGroup, rect, this.b0);
        int[] iArr2 = this.b0;
        return a0.a(view, yVar, i, i2, translationX, translationY, f + iArr2[0], f2 + iArr2[1], d0, this);
    }
}
