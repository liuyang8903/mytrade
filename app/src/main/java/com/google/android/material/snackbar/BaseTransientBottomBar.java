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
import defpackage.ej1;
import defpackage.he3;
import defpackage.jp2;
import defpackage.m92;
import defpackage.pi1;
import defpackage.q5;
import defpackage.rh0;
import defpackage.tb2;
import defpackage.vc3;
import defpackage.xi1;
import defpackage.y92;
import defpackage.yi1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class BaseTransientBottomBar {
    private static final TimeInterpolator a = q5.b;
    private static final TimeInterpolator b = q5.a;
    private static final TimeInterpolator c = q5.d;
    private static final int[] e = {m92.q0};
    private static final String f = BaseTransientBottomBar.class.getSimpleName();
    static final Handler d = new Handler(Looper.getMainLooper(), new a());

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                he3.a(message.obj);
                throw null;
            }
            if (i != 1) {
                return false;
            }
            he3.a(message.obj);
            throw null;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
        float dimension = resources.getDimension(y92.c1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dimension);
        gradientDrawable.setColor(i);
        return gradientDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static yi1 d(int i, jp2 jp2Var) {
        yi1 yi1Var = new yi1(jp2Var);
        yi1Var.i0(ColorStateList.valueOf(i));
        return yi1Var;
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    protected static class c extends FrameLayout {
        private static final View.OnTouchListener w = new a();
        jp2 m;
        private int n;
        private final float o;
        private final float p;
        private final int q;
        private final int r;
        private ColorStateList s;
        private PorterDuff.Mode t;
        private Rect u;
        private boolean v;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        class a implements View.OnTouchListener {
            a() {
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        }

        protected c(Context context, AttributeSet attributeSet) {
            super(ej1.d(context, attributeSet, 0, 0), attributeSet);
            Context context2 = getContext();
            TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, tb2.Fa);
            if (obtainStyledAttributes.hasValue(tb2.Ma)) {
                setElevation(obtainStyledAttributes.getDimensionPixelSize(r2, 0));
            }
            this.n = obtainStyledAttributes.getInt(tb2.Ia, 0);
            if (obtainStyledAttributes.hasValue(tb2.Oa) || obtainStyledAttributes.hasValue(tb2.Pa)) {
                this.m = jp2.e(context2, attributeSet, 0, 0).m();
            }
            this.o = obtainStyledAttributes.getFloat(tb2.Ja, 1.0f);
            setBackgroundTintList(xi1.a(context2, obtainStyledAttributes, tb2.Ka));
            setBackgroundTintMode(vc3.n(obtainStyledAttributes.getInt(tb2.La, -1), PorterDuff.Mode.SRC_IN));
            this.p = obtainStyledAttributes.getFloat(tb2.Ha, 1.0f);
            this.q = obtainStyledAttributes.getDimensionPixelSize(tb2.Ga, -1);
            this.r = obtainStyledAttributes.getDimensionPixelSize(tb2.Na, -1);
            obtainStyledAttributes.recycle();
            setOnTouchListener(w);
            setFocusable(true);
            if (getBackground() == null) {
                setBackground(a());
            }
        }

        private Drawable a() {
            int k = pi1.k(this, m92.p, m92.m, getBackgroundOverlayColorAlpha());
            jp2 jp2Var = this.m;
            Drawable d = jp2Var != null ? BaseTransientBottomBar.d(k, jp2Var) : BaseTransientBottomBar.c(k, getResources());
            if (this.s == null) {
                return rh0.r(d);
            }
            Drawable r = rh0.r(d);
            r.setTintList(this.s);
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
            requestApplyInsets();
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
                drawable = rh0.r(drawable.mutate());
                drawable.setTintList(this.s);
                drawable.setTintMode(this.t);
            }
            super.setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundTintList(ColorStateList colorStateList) {
            this.s = colorStateList;
            if (getBackground() != null) {
                Drawable r = rh0.r(getBackground().mutate());
                r.setTintList(colorStateList);
                r.setTintMode(this.t);
                if (r != getBackground()) {
                    super.setBackgroundDrawable(r);
                }
            }
        }

        @Override // android.view.View
        public void setBackgroundTintMode(PorterDuff.Mode mode) {
            this.t = mode;
            if (getBackground() != null) {
                Drawable r = rh0.r(getBackground().mutate());
                r.setTintMode(mode);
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
