package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import defpackage.c5;
import defpackage.ej1;
import defpackage.lb2;
import defpackage.n92;
import defpackage.pi1;
import defpackage.s5;
import defpackage.tb2;
import defpackage.z03;
import java.util.Arrays;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class a extends ProgressBar {
    static final int B = lb2.R;
    private final c5 A;
    com.google.android.material.progressindicator.b m;
    private int n;
    private boolean o;
    private boolean p;
    private final int q;
    private final int r;
    private long s;
    s5 t;
    private boolean u;
    private int v;
    boolean w;
    private final Runnable x;
    private final Runnable y;
    private final c5 z;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    /* renamed from: com.google.android.material.progressindicator.a$a, reason: collision with other inner class name */
    class RunnableC0078a implements Runnable {
        RunnableC0078a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.k();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.j();
            a.this.s = -1L;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class c extends c5 {
        c() {
        }

        @Override // defpackage.c5
        public void b(Drawable drawable) {
            a.this.setIndeterminate(false);
            a aVar = a.this;
            aVar.p(aVar.n, a.this.o);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class d extends c5 {
        d() {
        }

        @Override // defpackage.c5
        public void b(Drawable drawable) {
            super.b(drawable);
            if (a.this.u) {
                return;
            }
            a aVar = a.this;
            aVar.setVisibility(aVar.v);
        }
    }

    protected a(Context context, AttributeSet attributeSet, int i, int i2) {
        super(ej1.d(context, attributeSet, i, B), attributeSet, i);
        this.s = -1L;
        this.u = false;
        this.v = 4;
        this.x = new RunnableC0078a();
        this.y = new b();
        this.z = new c();
        this.A = new d();
        Context context2 = getContext();
        this.m = i(context2, attributeSet);
        TypedArray i3 = z03.i(context2, attributeSet, tb2.S, i, i2, new int[0]);
        this.q = i3.getInt(tb2.Z, -1);
        this.r = Math.min(i3.getInt(tb2.X, -1), 1000);
        i3.recycle();
        this.t = new s5();
        this.p = true;
    }

    private h getCurrentDrawingDelegate() {
        if (isIndeterminate()) {
            if (getIndeterminateDrawable() == null) {
                return null;
            }
            return getIndeterminateDrawable().y();
        }
        if (getProgressDrawable() == null) {
            return null;
        }
        return getProgressDrawable().D();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        ((g) getCurrentDrawable()).s(false, false, true);
        if (m()) {
            setVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        if (this.r > 0) {
            this.s = SystemClock.uptimeMillis();
        }
        setVisibility(0);
    }

    private boolean m() {
        if (getProgressDrawable() == null || !getProgressDrawable().isVisible()) {
            return getIndeterminateDrawable() == null || !getIndeterminateDrawable().isVisible();
        }
        return false;
    }

    private void n() {
        o();
        if (getProgressDrawable() != null) {
            getProgressDrawable().o(this.A);
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().o(this.A);
        }
    }

    private void q() {
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().u(this.A);
            getIndeterminateDrawable().x().h();
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().u(this.A);
        }
    }

    @Override // android.widget.ProgressBar
    public Drawable getCurrentDrawable() {
        return isIndeterminate() ? getIndeterminateDrawable() : getProgressDrawable();
    }

    public int getHideAnimationBehavior() {
        return this.m.h;
    }

    public int[] getIndicatorColor() {
        return this.m.e;
    }

    public int getIndicatorTrackGapSize() {
        return this.m.i;
    }

    public int getShowAnimationBehavior() {
        return this.m.g;
    }

    public int getTrackColor() {
        return this.m.f;
    }

    public int getTrackCornerRadius() {
        return this.m.b;
    }

    public float getTrackCornerRadiusFraction() {
        return this.m.c;
    }

    public int getTrackThickness() {
        return this.m.a;
    }

    public int getWaveAmplitude() {
        return this.m.l;
    }

    public int getWaveSpeed() {
        return this.m.m;
    }

    public int getWavelengthDeterminate() {
        return this.m.j;
    }

    public int getWavelengthIndeterminate() {
        return this.m.k;
    }

    protected void h(boolean z) {
        if (this.p) {
            ((g) getCurrentDrawable()).s(r(), false, z);
        }
    }

    abstract com.google.android.material.progressindicator.b i(Context context, AttributeSet attributeSet);

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        if (getCurrentDrawable() != null) {
            getCurrentDrawable().invalidateSelf();
        }
    }

    boolean l() {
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

    void o() {
        if (getProgressDrawable() == null || getIndeterminateDrawable() == null) {
            return;
        }
        getIndeterminateDrawable().x().d(this.z);
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        n();
        if (r()) {
            k();
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.y);
        removeCallbacks(this.x);
        ((g) getCurrentDrawable()).j();
        q();
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected synchronized void onDraw(Canvas canvas) {
        try {
            int save = canvas.save();
            if (getPaddingLeft() == 0) {
                if (getPaddingTop() != 0) {
                }
                if (getPaddingRight() == 0 || getPaddingBottom() != 0) {
                    canvas.clipRect(0, 0, getWidth() - (getPaddingLeft() + getPaddingRight()), getHeight() - (getPaddingTop() + getPaddingBottom()));
                }
                getCurrentDrawable().draw(canvas);
                canvas.restoreToCount(save);
            }
            canvas.translate(getPaddingLeft(), getPaddingTop());
            if (getPaddingRight() == 0) {
            }
            canvas.clipRect(0, 0, getWidth() - (getPaddingLeft() + getPaddingRight()), getHeight() - (getPaddingTop() + getPaddingBottom()));
            getCurrentDrawable().draw(canvas);
            canvas.restoreToCount(save);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        getCurrentDrawingDelegate().g();
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected synchronized void onMeasure(int i, int i2) {
        try {
            h currentDrawingDelegate = getCurrentDrawingDelegate();
            if (currentDrawingDelegate == null) {
                return;
            }
            setMeasuredDimension(currentDrawingDelegate.f() < 0 ? View.getDefaultSize(getSuggestedMinimumWidth(), i) : currentDrawingDelegate.f() + getPaddingLeft() + getPaddingRight(), currentDrawingDelegate.e() < 0 ? View.getDefaultSize(getSuggestedMinimumHeight(), i2) : currentDrawingDelegate.e() + getPaddingTop() + getPaddingBottom());
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        h(i == 0);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        h(false);
    }

    public void p(int i, boolean z) {
        if (!isIndeterminate()) {
            super.setProgress(i);
            if (getProgressDrawable() == null || z) {
                return;
            }
            getProgressDrawable().jumpToCurrentState();
            return;
        }
        if (getProgressDrawable() != null) {
            this.n = i;
            this.o = z;
            this.u = true;
            if (!getIndeterminateDrawable().isVisible() || this.t.a(getContext().getContentResolver()) == 0.0f) {
                this.z.b(getIndeterminateDrawable());
            } else {
                getIndeterminateDrawable().x().f();
            }
        }
    }

    boolean r() {
        return isAttachedToWindow() && getWindowVisibility() == 0 && l();
    }

    public void setAnimatorDurationScaleProvider(s5 s5Var) {
        this.t = s5Var;
        if (getProgressDrawable() != null) {
            getProgressDrawable().o = s5Var;
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().o = s5Var;
        }
    }

    public void setHideAnimationBehavior(int i) {
        this.m.h = i;
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setIndeterminate(boolean z) {
        try {
            if (z == isIndeterminate()) {
                return;
            }
            g gVar = (g) getCurrentDrawable();
            if (gVar != null) {
                gVar.j();
            }
            super.setIndeterminate(z);
            g gVar2 = (g) getCurrentDrawable();
            if (gVar2 != null) {
                gVar2.s(r(), false, false);
            }
            if ((gVar2 instanceof j) && r()) {
                ((j) gVar2).x().g();
            }
            this.u = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public void setIndeterminateAnimatorDurationScale(float f) {
        com.google.android.material.progressindicator.b bVar = this.m;
        if (bVar.n != f) {
            bVar.n = f;
            getIndeterminateDrawable().x().c();
        }
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(Drawable drawable) {
        if (drawable instanceof j) {
            ((g) drawable).j();
            super.setIndeterminateDrawable(drawable);
        } else {
            if (this.w) {
                throw new IllegalArgumentException("Cannot set framework drawable as indeterminate drawable.");
            }
            super.setIndeterminateDrawable(drawable);
        }
    }

    public void setIndicatorColor(int... iArr) {
        if (iArr.length == 0) {
            iArr = new int[]{pi1.b(getContext(), n92.w, -1)};
        }
        if (Arrays.equals(getIndicatorColor(), iArr)) {
            return;
        }
        this.m.e = iArr;
        getIndeterminateDrawable().x().c();
        invalidate();
    }

    public void setIndicatorTrackGapSize(int i) {
        com.google.android.material.progressindicator.b bVar = this.m;
        if (bVar.i != i) {
            bVar.i = i;
            bVar.h();
            invalidate();
        }
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i) {
        if (isIndeterminate()) {
            return;
        }
        p(i, false);
    }

    @Override // android.widget.ProgressBar
    public void setProgressDrawable(Drawable drawable) {
        if (!(drawable instanceof f)) {
            if (this.w) {
                throw new IllegalArgumentException("Cannot set framework drawable as progress drawable.");
            }
            super.setProgressDrawable(drawable);
        } else {
            f fVar = (f) drawable;
            fVar.j();
            super.setProgressDrawable(fVar);
            fVar.L(getProgress() / getMax());
        }
    }

    public void setShowAnimationBehavior(int i) {
        this.m.g = i;
        invalidate();
    }

    public void setTrackColor(int i) {
        com.google.android.material.progressindicator.b bVar = this.m;
        if (bVar.f != i) {
            bVar.f = i;
            invalidate();
        }
    }

    public void setTrackCornerRadius(int i) {
        com.google.android.material.progressindicator.b bVar = this.m;
        if (bVar.b != i) {
            bVar.b = Math.min(i, bVar.a / 2);
            this.m.d = false;
            invalidate();
        }
    }

    public void setTrackCornerRadiusFraction(float f) {
        com.google.android.material.progressindicator.b bVar = this.m;
        if (bVar.c != f) {
            bVar.c = Math.min(f, 0.5f);
            this.m.d = true;
            invalidate();
        }
    }

    public void setTrackThickness(int i) {
        com.google.android.material.progressindicator.b bVar = this.m;
        if (bVar.a != i) {
            bVar.a = i;
            requestLayout();
        }
    }

    public void setVisibilityAfterHide(int i) {
        if (i != 0 && i != 4 && i != 8) {
            throw new IllegalArgumentException("The component's visibility must be one of VISIBLE, INVISIBLE, and GONE defined in View.");
        }
        this.v = i;
    }

    public void setWaveAmplitude(int i) {
        com.google.android.material.progressindicator.b bVar = this.m;
        if (bVar.l != i) {
            bVar.l = Math.abs(i);
            requestLayout();
        }
    }

    public void setWaveSpeed(int i) {
        this.m.m = i;
        getProgressDrawable().J(this.m.m != 0);
    }

    public void setWavelength(int i) {
        setWavelengthDeterminate(i);
        setWavelengthIndeterminate(i);
    }

    public void setWavelengthDeterminate(int i) {
        com.google.android.material.progressindicator.b bVar = this.m;
        if (bVar.j != i) {
            bVar.j = Math.abs(i);
            if (isIndeterminate()) {
                return;
            }
            requestLayout();
        }
    }

    public void setWavelengthIndeterminate(int i) {
        com.google.android.material.progressindicator.b bVar = this.m;
        if (bVar.k != i) {
            bVar.k = Math.abs(i);
            if (isIndeterminate()) {
                requestLayout();
            }
        }
    }

    @Override // android.widget.ProgressBar
    public j getIndeterminateDrawable() {
        return (j) super.getIndeterminateDrawable();
    }

    @Override // android.widget.ProgressBar
    public f getProgressDrawable() {
        return (f) super.getProgressDrawable();
    }
}
