package com.google.android.material.progressindicator;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import com.google.android.material.progressindicator.g;
import defpackage.ah2;
import defpackage.bh2;
import defpackage.f5;
import defpackage.rn0;
import defpackage.sd1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class e extends f {
    private static final rn0 G = new a("indicatorLevel");
    private g B;
    private final bh2 C;
    private final ah2 D;
    private final g.a E;
    private boolean F;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends rn0 {
        a(String str) {
            super(str);
        }

        @Override // defpackage.rn0
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(e eVar) {
            return eVar.y() * 10000.0f;
        }

        @Override // defpackage.rn0
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(e eVar, float f) {
            eVar.A(f / 10000.0f);
        }
    }

    e(Context context, b bVar, g gVar) {
        super(context, bVar);
        this.F = false;
        z(gVar);
        this.E = new g.a();
        bh2 bh2Var = new bh2();
        this.C = bh2Var;
        bh2Var.d(1.0f);
        bh2Var.f(50.0f);
        ah2 ah2Var = new ah2(this, G);
        this.D = ah2Var;
        ah2Var.p(bh2Var);
        n(1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A(float f) {
        this.E.b = f;
        invalidateSelf();
    }

    static e v(Context context, CircularProgressIndicatorSpec circularProgressIndicatorSpec, c cVar) {
        return new e(context, circularProgressIndicatorSpec, cVar);
    }

    static e w(Context context, LinearProgressIndicatorSpec linearProgressIndicatorSpec, j jVar) {
        return new e(context, linearProgressIndicatorSpec, jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float y() {
        return this.E.b;
    }

    void B(float f) {
        setLevel((int) (f * 10000.0f));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            canvas.save();
            this.B.g(canvas, getBounds(), h(), k(), j());
            this.y.setStyle(Paint.Style.FILL);
            this.y.setAntiAlias(true);
            g.a aVar = this.E;
            b bVar = this.n;
            aVar.c = bVar.c[0];
            int i = bVar.g;
            if (i > 0) {
                if (!(this.B instanceof j)) {
                    i = (int) ((i * sd1.a(y(), 0.0f, 0.01f)) / 0.01f);
                }
                this.B.d(canvas, this.y, y(), 1.0f, this.n.d, getAlpha(), i);
            } else {
                this.B.d(canvas, this.y, 0.0f, 1.0f, bVar.d, getAlpha(), 0);
            }
            this.B.c(canvas, this.y, this.E, getAlpha());
            this.B.b(canvas, this.y, this.n.c[0], getAlpha());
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

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.D.q();
        A(getLevel() / 10000.0f);
    }

    @Override // com.google.android.material.progressindicator.f
    public /* bridge */ /* synthetic */ boolean k() {
        return super.k();
    }

    @Override // com.google.android.material.progressindicator.f
    public /* bridge */ /* synthetic */ void m(f5 f5Var) {
        super.m(f5Var);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        if (this.F) {
            this.D.q();
            A(i / 10000.0f);
            return true;
        }
        this.D.h(y() * 10000.0f);
        this.D.l(i);
        return true;
    }

    @Override // com.google.android.material.progressindicator.f
    public /* bridge */ /* synthetic */ boolean q(boolean z, boolean z2, boolean z3) {
        return super.q(z, z2, z3);
    }

    @Override // com.google.android.material.progressindicator.f
    boolean r(boolean z, boolean z2, boolean z3) {
        boolean r = super.r(z, z2, z3);
        float a2 = this.o.a(this.m.getContentResolver());
        if (a2 == 0.0f) {
            this.F = true;
            return r;
        }
        this.F = false;
        this.C.f(50.0f / a2);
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

    g x() {
        return this.B;
    }

    void z(g gVar) {
        this.B = gVar;
    }
}
