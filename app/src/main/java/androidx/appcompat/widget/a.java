package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import defpackage.ab3;
import defpackage.dc3;
import defpackage.fc2;
import defpackage.fc3;
import defpackage.n92;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class a extends ViewGroup {
    protected final C0010a m;
    protected final Context n;
    protected ActionMenuView o;
    protected ActionMenuPresenter p;
    protected int q;
    protected dc3 r;
    private boolean s;
    private boolean t;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    /* renamed from: androidx.appcompat.widget.a$a, reason: collision with other inner class name */
    protected class C0010a implements fc3 {
        private boolean a = false;
        int b;

        protected C0010a() {
        }

        @Override // defpackage.fc3
        public void a(View view) {
            this.a = true;
        }

        @Override // defpackage.fc3
        public void b(View view) {
            if (this.a) {
                return;
            }
            a aVar = a.this;
            aVar.r = null;
            a.super.setVisibility(this.b);
        }

        @Override // defpackage.fc3
        public void c(View view) {
            a.super.setVisibility(0);
            this.a = false;
        }

        public C0010a d(dc3 dc3Var, int i) {
            a.this.r = dc3Var;
            this.b = i;
            return this;
        }
    }

    a(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.m = new C0010a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(n92.a, typedValue, true) || typedValue.resourceId == 0) {
            this.n = context;
        } else {
            this.n = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }

    protected static int d(int i, int i2, boolean z) {
        return z ? i - i2 : i + i2;
    }

    protected int c(View view, int i, int i2, int i3) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), i2);
        return Math.max(0, (i - view.getMeasuredWidth()) - i3);
    }

    protected int e(View view, int i, int i2, int i3, boolean z) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i4 = i2 + ((i3 - measuredHeight) / 2);
        if (z) {
            view.layout(i - measuredWidth, i4, i, measuredHeight + i4);
        } else {
            view.layout(i, i4, i + measuredWidth, measuredHeight + i4);
        }
        return z ? -measuredWidth : measuredWidth;
    }

    public dc3 f(int i, long j) {
        dc3 dc3Var = this.r;
        if (dc3Var != null) {
            dc3Var.c();
        }
        if (i != 0) {
            dc3 b = ab3.e(this).b(0.0f);
            b.e(j);
            b.g(this.m.d(b, i));
            return b;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        dc3 b2 = ab3.e(this).b(1.0f);
        b2.e(j);
        b2.g(this.m.d(b2, i));
        return b2;
    }

    public int getAnimatedVisibility() {
        return this.r != null ? this.m.b : getVisibility();
    }

    public int getContentHeight() {
        return this.q;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(null, fc2.a, n92.c, 0);
        setContentHeight(obtainStyledAttributes.getLayoutDimension(fc2.j, 0));
        obtainStyledAttributes.recycle();
        ActionMenuPresenter actionMenuPresenter = this.p;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.I(configuration);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.t = false;
        }
        if (!this.t) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.t = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.t = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.s = false;
        }
        if (!this.s) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.s = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.s = false;
        }
        return true;
    }

    public abstract void setContentHeight(int i);

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i != getVisibility()) {
            dc3 dc3Var = this.r;
            if (dc3Var != null) {
                dc3Var.c();
            }
            super.setVisibility(i);
        }
    }
}
