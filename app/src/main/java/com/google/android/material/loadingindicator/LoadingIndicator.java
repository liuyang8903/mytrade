package com.google.android.material.loadingindicator;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import defpackage.ej1;
import defpackage.lb2;
import defpackage.m92;
import defpackage.n92;
import defpackage.pi1;
import defpackage.s5;
import java.util.Arrays;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class LoadingIndicator extends View implements Drawable.Callback {
    static final int o = lb2.v;
    private final b m;
    private final LoadingIndicatorSpec n;

    public LoadingIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, m92.D);
    }

    boolean a() {
        View view = this;
        while (view.getVisibility() == 0) {
            Object parent = view.getParent();
            if (parent == null) {
                return getWindowVisibility() == 0;
            }
            if (!(parent instanceof View)) {
                return true;
            }
            view = (View) parent;
        }
        return false;
    }

    boolean b() {
        return isAttachedToWindow() && getWindowVisibility() == 0 && a();
    }

    @Override // android.view.View
    public CharSequence getAccessibilityClassName() {
        return ProgressBar.class.getName();
    }

    public int getContainerColor() {
        return this.n.f;
    }

    public int getContainerHeight() {
        return this.n.d;
    }

    public int getContainerWidth() {
        return this.n.c;
    }

    public b getDrawable() {
        return this.m;
    }

    public int[] getIndicatorColor() {
        return this.n.e;
    }

    public int getIndicatorSize() {
        return this.n.b;
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int save = canvas.save();
        if (getPaddingLeft() != 0 || getPaddingTop() != 0) {
            canvas.translate(getPaddingLeft(), getPaddingTop());
        }
        if (getPaddingRight() != 0 || getPaddingBottom() != 0) {
            canvas.clipRect(0, 0, getWidth() - (getPaddingLeft() + getPaddingRight()), getHeight() - (getPaddingTop() + getPaddingBottom()));
        }
        this.m.draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        c c = this.m.c();
        int e = c.e() + getPaddingLeft() + getPaddingRight();
        int d = c.d() + getPaddingTop() + getPaddingBottom();
        if (mode == Integer.MIN_VALUE) {
            i = View.MeasureSpec.makeMeasureSpec(Math.min(size, e), 1073741824);
        } else if (mode == 0) {
            i = View.MeasureSpec.makeMeasureSpec(e, 1073741824);
        }
        if (mode2 == Integer.MIN_VALUE) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(size2, d), 1073741824);
        } else if (mode2 == 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(d, 1073741824);
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.m.setBounds(0, 0, i, i2);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        this.m.f(b(), false, i == 0);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.m.f(b(), false, i == 0);
    }

    public void setAnimatorDurationScaleProvider(s5 s5Var) {
        this.m.m = s5Var;
    }

    public void setContainerColor(int i) {
        LoadingIndicatorSpec loadingIndicatorSpec = this.n;
        if (loadingIndicatorSpec.f != i) {
            loadingIndicatorSpec.f = i;
            invalidate();
        }
    }

    public void setContainerHeight(int i) {
        LoadingIndicatorSpec loadingIndicatorSpec = this.n;
        if (loadingIndicatorSpec.d != i) {
            loadingIndicatorSpec.d = i;
            requestLayout();
            invalidate();
        }
    }

    public void setContainerWidth(int i) {
        LoadingIndicatorSpec loadingIndicatorSpec = this.n;
        if (loadingIndicatorSpec.c != i) {
            loadingIndicatorSpec.c = i;
            requestLayout();
            invalidate();
        }
    }

    public void setIndicatorColor(int... iArr) {
        if (iArr.length == 0) {
            iArr = new int[]{pi1.b(getContext(), n92.w, -1)};
        }
        if (Arrays.equals(getIndicatorColor(), iArr)) {
            return;
        }
        this.n.e = iArr;
        this.m.b().h();
        invalidate();
    }

    public void setIndicatorSize(int i) {
        LoadingIndicatorSpec loadingIndicatorSpec = this.n;
        if (loadingIndicatorSpec.b != i) {
            loadingIndicatorSpec.b = i;
            requestLayout();
            invalidate();
        }
    }

    public LoadingIndicator(Context context, AttributeSet attributeSet, int i) {
        super(ej1.d(context, attributeSet, i, o), attributeSet, i);
        Context context2 = getContext();
        b a = b.a(context2, new LoadingIndicatorSpec(context2, attributeSet, i));
        this.m = a;
        a.setCallback(this);
        this.n = a.c().a;
        setAnimatorDurationScaleProvider(new s5());
    }
}
