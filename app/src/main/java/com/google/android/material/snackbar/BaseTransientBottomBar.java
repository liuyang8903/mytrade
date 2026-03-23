package com.google.android.material.snackbar;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.SwipeDismissBehavior;
import defpackage.az2;
import defpackage.c02;
import defpackage.g03;
import defpackage.gd1;
import defpackage.he2;
import defpackage.ix2;
import defpackage.j22;
import defpackage.lf0;
import defpackage.md1;
import defpackage.nd1;
import defpackage.o02;
import defpackage.p5;
import defpackage.qd1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class BaseTransientBottomBar {
    private static final TimeInterpolator a = p5.b;
    private static final TimeInterpolator b = p5.a;
    private static final TimeInterpolator c = p5.d;
    private static final boolean e = false;
    private static final int[] f = {c02.p0};
    private static final String g = BaseTransientBottomBar.class.getSimpleName();
    static final Handler d = new Handler(Looper.getMainLooper(), new a());

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class Behavior extends SwipeDismissBehavior<View> {
        private final b w = new b(this);

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        public boolean J(View view) {
            return this.w.a(view);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean o(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            this.w.b(coordinatorLayout, view, motionEvent);
            return super.o(coordinatorLayout, view, motionEvent);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                g03.a(message.obj);
                throw null;
            }
            if (i != 1) {
                return false;
            }
            g03.a(message.obj);
            throw null;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class b {
        public b(SwipeDismissBehavior swipeDismissBehavior) {
            swipeDismissBehavior.P(0.1f);
            swipeDismissBehavior.O(0.6f);
            swipeDismissBehavior.Q(0);
        }

        public boolean a(View view) {
            return view instanceof c;
        }

        public void b(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                if (coordinatorLayout.F(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                    com.google.android.material.snackbar.a.b().e(null);
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                com.google.android.material.snackbar.a.b().f(null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static GradientDrawable c(int i, Resources resources) {
        float dimension = resources.getDimension(o02.U0);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dimension);
        gradientDrawable.setColor(i);
        return gradientDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static nd1 d(int i, he2 he2Var) {
        nd1 nd1Var = new nd1(he2Var);
        nd1Var.b0(ColorStateList.valueOf(i));
        return nd1Var;
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    protected static class c extends FrameLayout {
        private static final View.OnTouchListener w = new a();
        he2 m;
        private int n;
        private final float o;
        private final float p;
        private final int q;
        private final int r;
        private ColorStateList s;
        private PorterDuff.Mode t;
        private Rect u;
        private boolean v;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        class a implements View.OnTouchListener {
            a() {
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        }

        protected c(Context context, AttributeSet attributeSet) {
            super(qd1.c(context, attributeSet, 0, 0), attributeSet);
            Context context2 = getContext();
            TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, j22.ea);
            if (obtainStyledAttributes.hasValue(j22.la)) {
                ix2.y0(this, obtainStyledAttributes.getDimensionPixelSize(r2, 0));
            }
            this.n = obtainStyledAttributes.getInt(j22.ha, 0);
            if (obtainStyledAttributes.hasValue(j22.na) || obtainStyledAttributes.hasValue(j22.oa)) {
                this.m = he2.e(context2, attributeSet, 0, 0).m();
            }
            this.o = obtainStyledAttributes.getFloat(j22.ia, 1.0f);
            setBackgroundTintList(md1.a(context2, obtainStyledAttributes, j22.ja));
            setBackgroundTintMode(az2.p(obtainStyledAttributes.getInt(j22.ka, -1), PorterDuff.Mode.SRC_IN));
            this.p = obtainStyledAttributes.getFloat(j22.ga, 1.0f);
            this.q = obtainStyledAttributes.getDimensionPixelSize(j22.fa, -1);
            this.r = obtainStyledAttributes.getDimensionPixelSize(j22.ma, -1);
            obtainStyledAttributes.recycle();
            setOnTouchListener(w);
            setFocusable(true);
            if (getBackground() == null) {
                ix2.u0(this, a());
            }
        }

        private Drawable a() {
            int l = gd1.l(this, c02.w, c02.s, getBackgroundOverlayColorAlpha());
            he2 he2Var = this.m;
            Drawable d = he2Var != null ? BaseTransientBottomBar.d(l, he2Var) : BaseTransientBottomBar.c(l, getResources());
            if (this.s == null) {
                return lf0.r(d);
            }
            Drawable r = lf0.r(d);
            lf0.o(r, this.s);
            return r;
        }

        private void b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            this.u = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }

        float getActionTextColorAlpha() {
            return this.p;
        }

        int getAnimationMode() {
            return this.n;
        }

        float getBackgroundOverlayColorAlpha() {
            return this.o;
        }

        int getMaxInlineActionWidth() {
            return this.r;
        }

        int getMaxWidth() {
            return this.q;
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            ix2.n0(this);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
            super.onLayout(z, i, i2, i3, i4);
        }

        @Override // android.widget.FrameLayout, android.view.View
        protected void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            if (this.q > 0) {
                int measuredWidth = getMeasuredWidth();
                int i3 = this.q;
                if (measuredWidth > i3) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), i2);
                }
            }
        }

        void setAnimationMode(int i) {
            this.n = i;
        }

        @Override // android.view.View
        public void setBackground(Drawable drawable) {
            setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundDrawable(Drawable drawable) {
            if (drawable != null && this.s != null) {
                drawable = lf0.r(drawable.mutate());
                lf0.o(drawable, this.s);
                lf0.p(drawable, this.t);
            }
            super.setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundTintList(ColorStateList colorStateList) {
            this.s = colorStateList;
            if (getBackground() != null) {
                Drawable r = lf0.r(getBackground().mutate());
                lf0.o(r, colorStateList);
                lf0.p(r, this.t);
                if (r != getBackground()) {
                    super.setBackgroundDrawable(r);
                }
            }
        }

        @Override // android.view.View
        public void setBackgroundTintMode(PorterDuff.Mode mode) {
            this.t = mode;
            if (getBackground() != null) {
                Drawable r = lf0.r(getBackground().mutate());
                lf0.p(r, mode);
                if (r != getBackground()) {
                    super.setBackgroundDrawable(r);
                }
            }
        }

        @Override // android.view.View
        public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super.setLayoutParams(layoutParams);
            if (this.v || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                return;
            }
            b((ViewGroup.MarginLayoutParams) layoutParams);
        }

        @Override // android.view.View
        public void setOnClickListener(View.OnClickListener onClickListener) {
            setOnTouchListener(onClickListener != null ? null : w);
            super.setOnClickListener(onClickListener);
        }

        private void setBaseTransientBottomBar(BaseTransientBottomBar baseTransientBottomBar) {
        }
    }
}
