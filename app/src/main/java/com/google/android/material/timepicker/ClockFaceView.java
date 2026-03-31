package com.google.android.material.timepicker;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import com.google.android.material.timepicker.ClockHandView;
import defpackage.a7;
import defpackage.ab3;
import defpackage.c1;
import defpackage.e0;
import defpackage.la2;
import defpackage.lb2;
import defpackage.m92;
import defpackage.s92;
import defpackage.tb2;
import defpackage.xi1;
import defpackage.y92;
import defpackage.ya2;
import java.util.Arrays;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class ClockFaceView extends RadialViewGroup implements ClockHandView.b {
    private final ClockHandView N;
    private final Rect O;
    private final RectF P;
    private final Rect Q;
    private final SparseArray R;
    private final e0 S;
    private final int[] T;
    private final float[] U;
    private final int V;
    private final int W;
    private final int a0;
    private final int b0;
    private String[] c0;
    private float d0;
    private final ColorStateList e0;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (!ClockFaceView.this.isShown()) {
                return true;
            }
            ClockFaceView.this.getViewTreeObserver().removeOnPreDrawListener(this);
            ClockFaceView.this.F(((ClockFaceView.this.getHeight() / 2) - ClockFaceView.this.N.i()) - ClockFaceView.this.V);
            return true;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b extends e0 {
        b() {
        }

        @Override // defpackage.e0
        public void g(View view, c1 c1Var) {
            super.g(view, c1Var);
            int intValue = ((Integer) view.getTag(la2.r)).intValue();
            if (intValue > 0) {
                c1Var.Y0((View) ClockFaceView.this.R.get(intValue - 1));
            }
            c1Var.x0(c1.g.a(0, 1, intValue, 1, false, view.isSelected()));
            c1Var.v0(true);
            c1Var.b(c1.a.i);
        }

        @Override // defpackage.e0
        public boolean j(View view, int i, Bundle bundle) {
            if (i != 16) {
                return super.j(view, i, bundle);
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            view.getHitRect(ClockFaceView.this.O);
            float centerX = ClockFaceView.this.O.centerX();
            float centerY = ClockFaceView.this.O.centerY();
            ClockFaceView.this.N.onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, centerX, centerY, 0));
            ClockFaceView.this.N.onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 1, centerX, centerY, 0));
            return true;
        }
    }

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, m92.M);
    }

    private void N() {
        RectF e = this.N.e();
        TextView P = P(e);
        for (int i = 0; i < this.R.size(); i++) {
            TextView textView = (TextView) this.R.get(i);
            if (textView != null) {
                textView.setSelected(textView == P);
                textView.getPaint().setShader(O(e, textView));
                textView.invalidate();
            }
        }
    }

    private RadialGradient O(RectF rectF, TextView textView) {
        textView.getHitRect(this.O);
        this.P.set(this.O);
        textView.getLineBounds(0, this.Q);
        RectF rectF2 = this.P;
        Rect rect = this.Q;
        rectF2.inset(rect.left, rect.top);
        if (RectF.intersects(rectF, this.P)) {
            return new RadialGradient(rectF.centerX() - this.P.left, rectF.centerY() - this.P.top, rectF.width() * 0.5f, this.T, this.U, Shader.TileMode.CLAMP);
        }
        return null;
    }

    private TextView P(RectF rectF) {
        float f = Float.MAX_VALUE;
        TextView textView = null;
        for (int i = 0; i < this.R.size(); i++) {
            TextView textView2 = (TextView) this.R.get(i);
            if (textView2 != null) {
                textView2.getHitRect(this.O);
                this.P.set(this.O);
                this.P.union(rectF);
                float width = this.P.width() * this.P.height();
                if (width < f) {
                    textView = textView2;
                    f = width;
                }
            }
        }
        return textView;
    }

    private static float Q(float f, float f2, float f3) {
        return Math.max(Math.max(f, f2), f3);
    }

    private void S(int i) {
        LayoutInflater from = LayoutInflater.from(getContext());
        int size = this.R.size();
        boolean z = false;
        for (int i2 = 0; i2 < Math.max(this.c0.length, size); i2++) {
            TextView textView = (TextView) this.R.get(i2);
            if (i2 >= this.c0.length) {
                removeView(textView);
                this.R.remove(i2);
            } else {
                if (textView == null) {
                    textView = (TextView) from.inflate(ya2.o, (ViewGroup) this, false);
                    this.R.put(i2, textView);
                    addView(textView);
                }
                textView.setText(this.c0[i2]);
                textView.setTag(la2.r, Integer.valueOf(i2));
                int i3 = (i2 / 12) + 1;
                textView.setTag(la2.m, Integer.valueOf(i3));
                if (i3 > 1) {
                    z = true;
                }
                ab3.j0(textView, this.S);
                textView.setTextColor(this.e0);
                if (i != 0) {
                    textView.setContentDescription(getResources().getString(i, this.c0[i2]));
                }
            }
        }
        this.N.q(z);
    }

    @Override // com.google.android.material.timepicker.RadialViewGroup
    public void F(int i) {
        if (i != E()) {
            super.F(i);
            this.N.m(E());
        }
    }

    @Override // com.google.android.material.timepicker.RadialViewGroup
    protected void H() {
        super.H();
        for (int i = 0; i < this.R.size(); i++) {
            ((TextView) this.R.get(i)).setVisibility(0);
        }
    }

    public void R(String[] strArr, int i) {
        this.c0 = strArr;
        S(i);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.b
    public void a(float f, boolean z) {
        if (Math.abs(this.d0 - f) > 0.001f) {
            this.d0 = f;
            N();
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        c1.b1(accessibilityNodeInfo).w0(c1.f.b(1, this.c0.length, false, 1));
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        N();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int Q = (int) (this.b0 / Q(this.W / displayMetrics.heightPixels, this.a0 / displayMetrics.widthPixels, 1.0f));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Q, 1073741824);
        setMeasuredDimension(Q, Q);
        super.onMeasure(makeMeasureSpec, makeMeasureSpec);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public ClockFaceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.O = new Rect();
        this.P = new RectF();
        this.Q = new Rect();
        this.R = new SparseArray();
        this.U = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, tb2.h2, i, lb2.U);
        Resources resources = getResources();
        ColorStateList a2 = xi1.a(context, obtainStyledAttributes, tb2.j2);
        this.e0 = a2;
        LayoutInflater.from(context).inflate(ya2.p, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(la2.l);
        this.N = clockHandView;
        this.V = resources.getDimensionPixelSize(y92.Y);
        int colorForState = a2.getColorForState(new int[]{R.attr.state_selected}, a2.getDefaultColor());
        this.T = new int[]{colorForState, colorForState, a2.getDefaultColor()};
        clockHandView.b(this);
        int defaultColor = a7.a(context, s92.k).getDefaultColor();
        ColorStateList a3 = xi1.a(context, obtainStyledAttributes, tb2.i2);
        setBackgroundColor(a3 != null ? a3.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new a());
        setFocusable(false);
        obtainStyledAttributes.recycle();
        this.S = new b();
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        R(strArr, 0);
        this.W = resources.getDimensionPixelSize(y92.m0);
        this.a0 = resources.getDimensionPixelSize(y92.n0);
        this.b0 = resources.getDimensionPixelSize(y92.a0);
    }
}
