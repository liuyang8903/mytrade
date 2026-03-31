package com.google.android.material.loadingindicator;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import defpackage.da2;
import defpackage.ra3;
import defpackage.s5;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class b extends Drawable implements Drawable.Callback {
    private final Context n;
    private final LoadingIndicatorSpec o;
    private c p;
    private a q;
    int s;
    private Drawable t;
    s5 m = new s5();
    Paint r = new Paint();

    b(Context context, LoadingIndicatorSpec loadingIndicatorSpec, c cVar, a aVar) {
        this.n = context;
        this.o = loadingIndicatorSpec;
        this.p = cVar;
        this.q = aVar;
        aVar.j(this);
        setAlpha(255);
    }

    public static b a(Context context, LoadingIndicatorSpec loadingIndicatorSpec) {
        b bVar = new b(context, loadingIndicatorSpec, new c(loadingIndicatorSpec), new a(loadingIndicatorSpec));
        bVar.e(ra3.b(context.getResources(), da2.c, null));
        return bVar;
    }

    private boolean d() {
        s5 s5Var = this.m;
        return s5Var != null && s5Var.a(this.n.getContentResolver()) == 0.0f;
    }

    a b() {
        return this.q;
    }

    c c() {
        return this.p;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable;
        Rect rect = new Rect();
        Rect bounds = getBounds();
        if (!bounds.isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            if (d() && (drawable = this.t) != null) {
                drawable.setBounds(bounds);
                this.t.setTint(this.o.e[0]);
                this.t.draw(canvas);
            } else {
                canvas.save();
                this.p.a(canvas, bounds);
                this.p.b(canvas, this.r, this.o.f, getAlpha());
                this.p.c(canvas, this.r, this.q.h, getAlpha());
                canvas.restore();
            }
        }
    }

    public void e(Drawable drawable) {
        this.t = drawable;
    }

    public boolean f(boolean z, boolean z2, boolean z3) {
        boolean visible = super.setVisible(z, z2);
        this.q.e();
        if (z && z3 && !d()) {
            this.q.n();
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.s;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.p.d();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.p.e();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.s != i) {
            this.s = i;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.r.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        return f(z, z2, z);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }
}
