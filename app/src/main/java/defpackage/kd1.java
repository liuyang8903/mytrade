package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.Property;
import android.view.RoundedCorner;
import android.view.View;
import android.view.WindowInsets;
import com.google.android.material.internal.ClippableRoundedCornerLayout;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class kd1 extends uc1 {
    private final float g;
    private final float h;
    private float i;
    private Rect j;
    private Rect k;
    private Integer l;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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

    public kd1(View view) {
        super(view);
        Resources resources = view.getResources();
        this.g = resources.getDimension(o02.u);
        this.h = resources.getDimension(o02.t);
    }

    private ValueAnimator h(final ClippableRoundedCornerLayout clippableRoundedCornerLayout) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(clippableRoundedCornerLayout.getCornerRadius(), k());
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: jd1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ClippableRoundedCornerLayout.this.e(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        return ofFloat;
    }

    private AnimatorSet i(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.b, (Property<View, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.b, (Property<View, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.b, (Property<View, Float>) View.TRANSLATION_X, 0.0f), ObjectAnimator.ofFloat(this.b, (Property<View, Float>) View.TRANSLATION_Y, 0.0f));
        animatorSet.addListener(new a(view));
        return animatorSet;
    }

    /* JADX WARN: Code restructure failed: missing block: B:3:0x0007, code lost:
    
        r0 = r4.b.getRootWindowInsets();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int n() {
        /*
            r4 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            r2 = 0
            if (r0 < r1) goto L2f
            android.view.View r0 = r4.b
            android.view.WindowInsets r0 = defpackage.zf.a(r0)
            if (r0 == 0) goto L2f
            int r1 = r4.o(r0, r2)
            r2 = 1
            int r2 = r4.o(r0, r2)
            int r1 = java.lang.Math.max(r1, r2)
            r2 = 3
            int r2 = r4.o(r0, r2)
            r3 = 2
            int r0 = r4.o(r0, r3)
            int r0 = java.lang.Math.max(r2, r0)
            int r0 = java.lang.Math.max(r1, r0)
            return r0
        L2f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kd1.n():int");
    }

    private int o(WindowInsets windowInsets, int i) {
        RoundedCorner roundedCorner;
        int radius;
        roundedCorner = windowInsets.getRoundedCorner(i);
        if (roundedCorner == null) {
            return 0;
        }
        radius = roundedCorner.getRadius();
        return radius;
    }

    private boolean p() {
        int[] iArr = new int[2];
        this.b.getLocationOnScreen(iArr);
        return iArr[1] == 0;
    }

    private void q() {
        this.i = 0.0f;
        this.j = null;
        this.k = null;
    }

    public void g(View view) {
        if (super.b() == null) {
            return;
        }
        AnimatorSet i = i(view);
        View view2 = this.b;
        if (view2 instanceof ClippableRoundedCornerLayout) {
            i.playTogether(h((ClippableRoundedCornerLayout) view2));
        }
        i.setDuration(this.e);
        i.start();
        q();
    }

    public void j(long j, View view) {
        AnimatorSet i = i(view);
        i.setDuration(j);
        i.start();
        q();
    }

    public int k() {
        if (this.l == null) {
            this.l = Integer.valueOf(p() ? n() : 0);
        }
        return this.l.intValue();
    }

    public Rect l() {
        return this.k;
    }

    public Rect m() {
        return this.j;
    }

    public void r(float f, View view) {
        this.j = az2.c(this.b);
        if (view != null) {
            this.k = az2.b(this.b, view);
        }
        this.i = f;
    }

    public void s(gb gbVar, View view) {
        super.d(gbVar);
        r(gbVar.c(), view);
    }

    public void t(float f, boolean z, float f2, float f3) {
        float a2 = a(f);
        float width = this.b.getWidth();
        float height = this.b.getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float a3 = p5.a(1.0f, 0.9f, a2);
        float a4 = p5.a(0.0f, Math.max(0.0f, ((width - (0.9f * width)) / 2.0f) - this.g), a2) * (z ? 1 : -1);
        float min = Math.min(Math.max(0.0f, ((height - (a3 * height)) / 2.0f) - this.g), this.h);
        float f4 = f2 - this.i;
        float a5 = p5.a(0.0f, min, Math.abs(f4) / height) * Math.signum(f4);
        this.b.setScaleX(a3);
        this.b.setScaleY(a3);
        this.b.setTranslationX(a4);
        this.b.setTranslationY(a5);
        View view = this.b;
        if (view instanceof ClippableRoundedCornerLayout) {
            ((ClippableRoundedCornerLayout) view).e(p5.a(k(), f3, a2));
        }
    }

    public void u(gb gbVar, View view, float f) {
        if (super.e(gbVar) == null) {
            return;
        }
        if (view != null && view.getVisibility() != 4) {
            view.setVisibility(4);
        }
        t(gbVar.a(), gbVar.b() == 0, gbVar.c(), f);
    }
}
