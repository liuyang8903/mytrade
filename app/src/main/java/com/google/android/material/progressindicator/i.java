package com.google.android.material.progressindicator;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.google.android.material.progressindicator.g;
import defpackage.f5;
import defpackage.lf0;
import defpackage.r5;
import defpackage.t02;
import defpackage.zw2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class i extends f {
    private g B;
    private h C;
    private Drawable D;

    i(Context context, b bVar, g gVar, h hVar) {
        super(context, bVar);
        z(gVar);
        y(hVar);
    }

    static i t(Context context, CircularProgressIndicatorSpec circularProgressIndicatorSpec, c cVar) {
        i iVar = new i(context, circularProgressIndicatorSpec, cVar, new d(circularProgressIndicatorSpec));
        iVar.A(zw2.b(context.getResources(), t02.d, null));
        return iVar;
    }

    static i u(Context context, LinearProgressIndicatorSpec linearProgressIndicatorSpec, j jVar) {
        return new i(context, linearProgressIndicatorSpec, jVar, linearProgressIndicatorSpec.h == 0 ? new k(linearProgressIndicatorSpec) : new l(context, linearProgressIndicatorSpec));
    }

    private boolean x() {
        r5 r5Var = this.o;
        return r5Var != null && r5Var.a(this.m.getContentResolver()) == 0.0f;
    }

    public void A(Drawable drawable) {
        this.D = drawable;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int i;
        Drawable drawable;
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            if (x() && (drawable = this.D) != null) {
                drawable.setBounds(getBounds());
                lf0.n(this.D, this.n.c[0]);
                this.D.draw(canvas);
                return;
            }
            canvas.save();
            this.B.g(canvas, getBounds(), h(), k(), j());
            int i2 = this.n.g;
            int alpha = getAlpha();
            if (i2 == 0) {
                this.B.d(canvas, this.y, 0.0f, 1.0f, this.n.d, alpha, 0);
                i = i2;
            } else {
                g.a aVar = (g.a) this.C.b.get(0);
                g.a aVar2 = (g.a) this.C.b.get(r1.size() - 1);
                g gVar = this.B;
                if (gVar instanceof j) {
                    i = i2;
                    gVar.d(canvas, this.y, 0.0f, aVar.a, this.n.d, alpha, i);
                    this.B.d(canvas, this.y, aVar2.b, 1.0f, this.n.d, alpha, i);
                } else {
                    i = i2;
                    alpha = 0;
                    gVar.d(canvas, this.y, aVar2.b, 1.0f + aVar.a, this.n.d, 0, i);
                }
            }
            for (int i3 = 0; i3 < this.C.b.size(); i3++) {
                g.a aVar3 = (g.a) this.C.b.get(i3);
                this.B.c(canvas, this.y, aVar3, getAlpha());
                if (i3 > 0 && i > 0) {
                    this.B.d(canvas, this.y, ((g.a) this.C.b.get(i3 - 1)).b, aVar3.a, this.n.d, alpha, i);
                }
            }
            canvas.restore();
        }
    }

    @Override // com.google.android.material.progressindicator.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.B.e();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.B.f();
    }

    @Override // com.google.android.material.progressindicator.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    @Override // com.google.android.material.progressindicator.f
    public /* bridge */ /* synthetic */ boolean i() {
        return super.i();
    }

    @Override // com.google.android.material.progressindicator.f, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ boolean isRunning() {
        return super.isRunning();
    }

    @Override // com.google.android.material.progressindicator.f
    public /* bridge */ /* synthetic */ boolean j() {
        return super.j();
    }

    @Override // com.google.android.material.progressindicator.f
    public /* bridge */ /* synthetic */ boolean k() {
        return super.k();
    }

    @Override // com.google.android.material.progressindicator.f
    public /* bridge */ /* synthetic */ void m(f5 f5Var) {
        super.m(f5Var);
    }

    @Override // com.google.android.material.progressindicator.f
    public /* bridge */ /* synthetic */ boolean q(boolean z, boolean z2, boolean z3) {
        return super.q(z, z2, z3);
    }

    @Override // com.google.android.material.progressindicator.f
    boolean r(boolean z, boolean z2, boolean z3) {
        Drawable drawable;
        boolean r = super.r(z, z2, z3);
        if (x() && (drawable = this.D) != null) {
            return drawable.setVisible(z, z2);
        }
        if (!isRunning()) {
            this.C.a();
        }
        if (z && (z3 || (Build.VERSION.SDK_INT <= 22 && !x()))) {
            this.C.g();
        }
        return r;
    }

    @Override // com.google.android.material.progressindicator.f
    public /* bridge */ /* synthetic */ boolean s(f5 f5Var) {
        return super.s(f5Var);
    }

    @Override // com.google.android.material.progressindicator.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(int i) {
        super.setAlpha(i);
    }

    @Override // com.google.android.material.progressindicator.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    @Override // com.google.android.material.progressindicator.f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setVisible(boolean z, boolean z2) {
        return super.setVisible(z, z2);
    }

    @Override // com.google.android.material.progressindicator.f, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void start() {
        super.start();
    }

    @Override // com.google.android.material.progressindicator.f, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void stop() {
        super.stop();
    }

    h v() {
        return this.C;
    }

    g w() {
        return this.B;
    }

    void y(h hVar) {
        this.C = hVar;
        hVar.e(this);
    }

    void z(g gVar) {
        this.B = gVar;
    }
}
