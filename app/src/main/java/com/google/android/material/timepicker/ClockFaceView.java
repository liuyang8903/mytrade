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
import defpackage.b0;
import defpackage.b12;
import defpackage.b22;
import defpackage.c02;
import defpackage.i02;
import defpackage.ix2;
import defpackage.j1;
import defpackage.j22;
import defpackage.md1;
import defpackage.o02;
import defpackage.o12;
import java.util.Arrays;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class ClockFaceView extends RadialViewGroup implements ClockHandView.b {
    private final ClockHandView M;
    private final Rect N;
    private final RectF O;
    private final Rect P;
    private final SparseArray Q;
    private final b0 R;
    private final int[] S;
    private final float[] T;
    private final int U;
    private final int V;
    private final int W;
    private final int a0;
    private String[] b0;
    private float c0;
    private final ColorStateList d0;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (!ClockFaceView.this.isShown()) {
                return true;
            }
            ClockFaceView.this.getViewTreeObserver().removeOnPreDrawListener(this);
            ClockFaceView.this.D(((ClockFaceView.this.getHeight() / 2) - ClockFaceView.this.M.i()) - ClockFaceView.this.U);
            return true;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b extends b0 {
        b() {
        }

        @Override // defpackage.b0
        public void g(View view, j1 j1Var) {
            super.g(view, j1Var);
            int intValue = ((Integer) view.getTag(b12.r)).intValue();
            if (intValue > 0) {
                j1Var.S0((View) ClockFaceView.this.Q.get(intValue - 1));
            }
            j1Var.r0(j1.f.a(0, 1, intValue, 1, false, view.isSelected()));
            j1Var.p0(true);
            j1Var.b(j1.a.i);
        }

        @Override // defpackage.b0
        public boolean j(View view, int i, Bundle bundle) {
            if (i != 16) {
                return super.j(view, i, bundle);
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            view.getHitRect(ClockFaceView.this.N);
            float centerX = ClockFaceView.this.N.centerX();
            float centerY = ClockFaceView.this.N.centerY();
            ClockFaceView.this.M.onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, centerX, centerY, 0));
            ClockFaceView.this.M.onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 1, centerX, centerY, 0));
            return true;
        }
    }

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c02.P);
    }

    private void L() {
        RectF e = this.M.e();
        TextView N = N(e);
        for (int i = 0; i < this.Q.size(); i++) {
            TextView textView = (TextView) this.Q.get(i);
            if (textView != null) {
                textView.setSelected(textView == N);
                textView.getPaint().setShader(M(e, textView));
                textView.invalidate();
            }
        }
    }

    private RadialGradient M(RectF rectF, TextView textView) {
        textView.getHitRect(this.N);
        this.O.set(this.N);
        textView.getLineBounds(0, this.P);
        RectF rectF2 = this.O;
        Rect rect = this.P;
        rectF2.inset(rect.left, rect.top);
        if (RectF.intersects(rectF, this.O)) {
            return new RadialGradient(rectF.centerX() - this.O.left, rectF.centerY() - this.O.top, rectF.width() * 0.5f, this.S, this.T, Shader.TileMode.CLAMP);
        }
        return null;
    }

    private TextView N(RectF rectF) {
        float f = Float.MAX_VALUE;
        TextView textView = null;
        for (int i = 0; i < this.Q.size(); i++) {
            TextView textView2 = (TextView) this.Q.get(i);
            if (textView2 != null) {
                textView2.getHitRect(this.N);
                this.O.set(this.N);
                this.O.union(rectF);
                float width = this.O.width() * this.O.height();
                if (width < f) {
                    textView = textView2;
                    f = width;
                }
            }
        }
        return textView;
    }

    private static float O(float f, float f2, float f3) {
        return Math.max(Math.max(f, f2), f3);
    }

    private void Q(int i) {
        LayoutInflater from = LayoutInflater.from(getContext());
        int size = this.Q.size();
        boolean z = false;
        for (int i2 = 0; i2 < Math.max(this.b0.length, size); i2++) {
            TextView textView = (TextView) this.Q.get(i2);
            if (i2 >= this.b0.length) {
                removeView(textView);
                this.Q.remove(i2);
            } else {
                if (textView == null) {
                    textView = (TextView) from.inflate(o12.m, (ViewGroup) this, false);
                    this.Q.put(i2, textView);
                    addView(textView);
                }
                textView.setText(this.b0[i2]);
                textView.setTag(b12.r, Integer.valueOf(i2));
                int i3 = (i2 / 12) + 1;
                textView.setTag(b12.m, Integer.valueOf(i3));
                if (i3 > 1) {
                    z = true;
                }
                ix2.q0(textView, this.R);
                textView.setTextColor(this.d0);
                if (i != 0) {
                    textView.setContentDescription(getResources().getString(i, this.b0[i2]));
                }
            }
        }
        this.M.p(z);
    }

    @Override // com.google.android.material.timepicker.RadialViewGroup
    public void D(int i) {
        if (i != C()) {
            super.D(i);
            this.M.l(C());
        }
    }

    @Override // com.google.android.material.timepicker.RadialViewGroup
    protected void F() {
        super.F();
        for (int i = 0; i < this.Q.size(); i++) {
            ((TextView) this.Q.get(i)).setVisibility(0);
        }
    }

    public void P(String[] strArr, int i) {
        this.b0 = strArr;
        Q(i);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.b
    public void a(float f, boolean z) {
        if (Math.abs(this.c0 - f) > 0.001f) {
            this.c0 = f;
            L();
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        j1.V0(accessibilityNodeInfo).q0(j1.e.b(1, this.b0.length, false, 1));
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        L();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int O = (int) (this.a0 / O(this.V / displayMetrics.heightPixels, this.W / displayMetrics.widthPixels, 1.0f));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(O, 1073741824);
        setMeasuredDimension(O, O);
        super.onMeasure(makeMeasureSpec, makeMeasureSpec);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public ClockFaceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.N = new Rect();
        this.O = new RectF();
        this.P = new Rect();
        this.Q = new SparseArray();
        this.T = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j22.u2, i, b22.R);
        Resources resources = getResources();
        ColorStateList a2 = md1.a(context, obtainStyledAttributes, j22.w2);
        this.d0 = a2;
        LayoutInflater.from(context).inflate(o12.n, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(b12.l);
        this.M = clockHandView;
        this.U = resources.getDimensionPixelSize(o02.Q);
        int colorForState = a2.getColorForState(new int[]{R.attr.state_selected}, a2.getDefaultColor());
        this.S = new int[]{colorForState, colorForState, a2.getDefaultColor()};
        clockHandView.b(this);
        int defaultColor = a7.a(context, i02.l).getDefaultColor();
        ColorStateList a3 = md1.a(context, obtainStyledAttributes, j22.v2);
        setBackgroundColor(a3 != null ? a3.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new a());
        setFocusable(true);
        obtainStyledAttributes.recycle();
        this.R = new b();
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        P(strArr, 0);
        this.V = resources.getDimensionPixelSize(o02.e0);
        this.W = resources.getDimensionPixelSize(o02.f0);
        this.a0 = resources.getDimensionPixelSize(o02.S);
    }
}
