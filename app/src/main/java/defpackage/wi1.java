package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Property;
import android.view.RoundedCorner;
import android.view.View;
import android.view.WindowInsets;
import com.google.android.material.internal.ClippableRoundedCornerLayout;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class wi1 extends bi1 {
    private final float g;
    private final float h;
    private float i;
    private Rect j;
    private Rect k;
    private float[] l;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends AnimatorListenerAdapter {
        final /* synthetic */ View a;

        a(View view) {
            this.a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            View view = this.a;
            if (view != null) {
                view.setVisibility(0);
            }
        }
    }

    public wi1(View view) {
        super(view);
        Resources resources = view.getResources();
        this.g = resources.getDimension(y92.v);
        this.h = resources.getDimension(y92.u);
    }

    private float[] h() {
        WindowInsets rootWindowInsets;
        if (Build.VERSION.SDK_INT < 31 || (rootWindowInsets = this.b.getRootWindowInsets()) == null) {
            return new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        }
        DisplayMetrics displayMetrics = this.b.getResources().getDisplayMetrics();
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        int[] iArr = new int[2];
        this.b.getLocationOnScreen(iArr);
        int i3 = iArr[0];
        int i4 = iArr[1];
        int width = this.b.getWidth();
        int height = this.b.getHeight();
        int q = (i3 == 0 && i4 == 0) ? q(rootWindowInsets, 0) : 0;
        int i5 = width + i3;
        int q2 = (i5 < i || i4 != 0) ? 0 : q(rootWindowInsets, 1);
        int q3 = (i5 < i || i4 + height < i2) ? 0 : q(rootWindowInsets, 2);
        int q4 = (i3 != 0 || i4 + height < i2) ? 0 : q(rootWindowInsets, 3);
        float f = q;
        float f2 = q2;
        float f3 = q3;
        float f4 = q4;
        return new float[]{f, f, f2, f2, f3, f3, f4, f4};
    }

    private ValueAnimator k(final ClippableRoundedCornerLayout clippableRoundedCornerLayout) {
        ValueAnimator ofObject = ValueAnimator.ofObject(new TypeEvaluator() { // from class: ui1
            @Override // android.animation.TypeEvaluator
            public final Object evaluate(float f, Object obj, Object obj2) {
                Object s;
                s = wi1.s((float[]) obj, (float[]) obj2, f);
                return s;
            }
        }, clippableRoundedCornerLayout.getCornerRadii(), n());
        ofObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: vi1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ClippableRoundedCornerLayout.this.e((float[]) valueAnimator.getAnimatedValue());
            }
        });
        return ofObject;
    }

    private AnimatorSet l(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.b, (Property<View, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.b, (Property<View, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.b, (Property<View, Float>) View.TRANSLATION_X, 0.0f), ObjectAnimator.ofFloat(this.b, (Property<View, Float>) View.TRANSLATION_Y, 0.0f));
        animatorSet.addListener(new a(view));
        return animatorSet;
    }

    private int q(WindowInsets windowInsets, int i) {
        RoundedCorner roundedCorner;
        int radius;
        roundedCorner = windowInsets.getRoundedCorner(i);
        if (roundedCorner == null) {
            return 0;
        }
        radius = roundedCorner.getRadius();
        return radius;
    }

    private static float[] r(float[] fArr, float f, float f2) {
        return new float[]{q5.a(fArr[0], f, f2), q5.a(fArr[1], f, f2), q5.a(fArr[2], f, f2), q5.a(fArr[3], f, f2), q5.a(fArr[4], f, f2), q5.a(fArr[5], f, f2), q5.a(fArr[6], f, f2), q5.a(fArr[7], f, f2)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static float[] s(float[] fArr, float[] fArr2, float f) {
        return new float[]{q5.a(fArr[0], fArr2[0], f), q5.a(fArr[1], fArr2[1], f), q5.a(fArr[2], fArr2[2], f), q5.a(fArr[3], fArr2[3], f), q5.a(fArr[4], fArr2[4], f), q5.a(fArr[5], fArr2[5], f), q5.a(fArr[6], fArr2[6], f), q5.a(fArr[7], fArr2[7], f)};
    }

    private void t() {
        this.i = 0.0f;
        this.j = null;
        this.k = null;
    }

    public void i(View view) {
        if (super.b() == null) {
            return;
        }
        AnimatorSet l = l(view);
        View view2 = this.b;
        if (view2 instanceof ClippableRoundedCornerLayout) {
            l.playTogether(k((ClippableRoundedCornerLayout) view2));
        }
        l.setDuration(this.e);
        l.start();
        t();
    }

    public void j() {
        this.l = null;
    }

    public void m(long j, View view) {
        AnimatorSet l = l(view);
        l.setDuration(j);
        l.start();
        t();
    }

    public float[] n() {
        if (this.l == null) {
            this.l = h();
        }
        return this.l;
    }

    public Rect o() {
        return this.k;
    }

    public Rect p() {
        return this.j;
    }

    public void u(float f, View view) {
        this.j = vc3.c(this.b);
        if (view != null) {
            this.k = vc3.b(this.b, view);
        }
        this.i = f;
    }

    public void v(kb kbVar, View view) {
        super.d(kbVar);
        u(kbVar.c(), view);
    }

    public void w(float f, boolean z, float f2, float f3) {
        float a2 = a(f);
        float width = this.b.getWidth();
        float height = this.b.getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float a3 = q5.a(1.0f, 0.9f, a2);
        float a4 = q5.a(0.0f, Math.max(0.0f, ((width - (0.9f * width)) / 2.0f) - this.g), a2) * (z ? 1 : -1);
        float min = Math.min(Math.max(0.0f, ((height - (a3 * height)) / 2.0f) - this.g), this.h);
        float f4 = f2 - this.i;
        float a5 = q5.a(0.0f, min, Math.abs(f4) / height) * Math.signum(f4);
        if (Float.isNaN(a3) || Float.isNaN(a4) || Float.isNaN(a5)) {
            return;
        }
        this.b.setScaleX(a3);
        this.b.setScaleY(a3);
        this.b.setTranslationX(a4);
        this.b.setTranslationY(a5);
        View view = this.b;
        if (view instanceof ClippableRoundedCornerLayout) {
            ((ClippableRoundedCornerLayout) view).e(r(n(), f3, a2));
        }
    }

    public void x(kb kbVar, View view, float f) {
        if (super.e(kbVar) == null) {
            return;
        }
        if (view != null && view.getVisibility() != 4) {
            view.setVisibility(4);
        }
        w(kbVar.a(), kbVar.b() == 0, kbVar.c(), f);
    }
}
