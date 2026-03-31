package com.google.android.material.progressindicator;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import com.google.android.material.progressindicator.f;
import com.google.android.material.progressindicator.h;
import defpackage.c5;
import defpackage.gj1;
import defpackage.hr0;
import defpackage.js2;
import defpackage.ks2;
import defpackage.m92;
import defpackage.q5;
import defpackage.rm1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class f extends g {
    private static final hr0 O = new a("indicatorLevel");
    private h D;
    private final ks2 E;
    private final js2 F;
    private final h.a G;
    private float H;
    private boolean I;
    private final ValueAnimator J;
    private ValueAnimator K;
    private TimeInterpolator L;
    private TimeInterpolator M;
    private TimeInterpolator N;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends hr0 {
        a(String str) {
            super(str);
        }

        @Override // defpackage.hr0
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(f fVar) {
            return fVar.E() * 10000.0f;
        }

        @Override // defpackage.hr0
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(f fVar, float f) {
            fVar.K(f / 10000.0f);
            fVar.G((int) f);
        }
    }

    f(Context context, final b bVar, h hVar) {
        super(context, bVar);
        this.I = false;
        I(hVar);
        h.a aVar = new h.a();
        this.G = aVar;
        aVar.h = true;
        ks2 ks2Var = new ks2();
        this.E = ks2Var;
        ks2Var.f(1.0f);
        ks2Var.h(50.0f);
        js2 js2Var = new js2(this, O);
        this.F = js2Var;
        js2Var.s(ks2Var);
        ValueAnimator valueAnimator = new ValueAnimator();
        this.J = valueAnimator;
        valueAnimator.setDuration(1000L);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        valueAnimator.setRepeatCount(-1);
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ye0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                f.v(f.this, bVar, valueAnimator2);
            }
        });
        if (bVar.b(true) && bVar.m != 0) {
            valueAnimator.start();
        }
        p(1.0f);
    }

    static f A(Context context, CircularProgressIndicatorSpec circularProgressIndicatorSpec, c cVar) {
        return new f(context, circularProgressIndicatorSpec, cVar);
    }

    static f B(Context context, LinearProgressIndicatorSpec linearProgressIndicatorSpec, k kVar) {
        return new f(context, linearProgressIndicatorSpec, kVar);
    }

    private float C(int i) {
        float f = i;
        return (f < 1000.0f || f > 9000.0f) ? 0.0f : 1.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float E() {
        return this.G.b;
    }

    private void F() {
        if (this.K != null) {
            return;
        }
        Context context = this.m;
        int i = m92.i0;
        TimeInterpolator timeInterpolator = q5.a;
        this.M = rm1.g(context, i, timeInterpolator);
        this.N = rm1.g(this.m, m92.d0, timeInterpolator);
        ValueAnimator valueAnimator = new ValueAnimator();
        this.K = valueAnimator;
        valueAnimator.setDuration(500L);
        this.K.setFloatValues(0.0f, 1.0f);
        this.K.setInterpolator(null);
        this.K.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ze0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                f.this.G.e = r0.L.getInterpolation(r0.K.getAnimatedFraction());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G(int i) {
        if (this.n.b(true)) {
            F();
            float C = C(i);
            if (C == this.H) {
                if (this.K.isRunning()) {
                    return;
                }
                H(C);
                return;
            }
            if (this.K.isRunning()) {
                this.K.cancel();
            }
            this.H = C;
            if (C == 1.0f) {
                this.L = this.M;
                this.K.start();
            } else {
                this.L = this.N;
                this.K.reverse();
            }
        }
    }

    private void H(float f) {
        this.G.e = f;
        invalidateSelf();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K(float f) {
        this.G.b = f;
        invalidateSelf();
    }

    public static /* synthetic */ void v(f fVar, b bVar, ValueAnimator valueAnimator) {
        fVar.getClass();
        if (bVar.b(true) && bVar.m != 0 && fVar.isVisible()) {
            fVar.invalidateSelf();
        }
    }

    h D() {
        return this.D;
    }

    void I(h hVar) {
        this.D = hVar;
    }

    void J(boolean z) {
        if (z && !this.J.isRunning()) {
            this.J.start();
        } else {
            if (z || !this.J.isRunning()) {
                return;
            }
            this.J.cancel();
        }
    }

    void L(float f) {
        setLevel((int) (f * 10000.0f));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(this.B)) {
            canvas.save();
            this.D.h(canvas, getBounds(), h(), m(), l());
            this.G.f = i();
            this.z.setStyle(Paint.Style.FILL);
            this.z.setAntiAlias(true);
            h.a aVar = this.G;
            b bVar = this.n;
            aVar.c = bVar.e[0];
            int i = bVar.i;
            if (i > 0) {
                if (!(this.D instanceof k)) {
                    i = (int) ((i * gj1.a(E(), 0.0f, 0.01f)) / 0.01f);
                }
                this.D.d(canvas, this.z, E(), 1.0f, this.n.f, getAlpha(), i);
            } else {
                this.D.d(canvas, this.z, 0.0f, 1.0f, bVar.f, getAlpha(), 0);
            }
            this.D.c(canvas, this.z, this.G, getAlpha());
            this.D.b(canvas, this.z, this.n.e[0], getAlpha());
            canvas.restore();
        }
    }

    @Override // com.google.android.material.progressindicator.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.D.e();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.D.f();
    }

    @Override // com.google.android.material.progressindicator.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    @Override // com.google.android.material.progressindicator.g, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ boolean isRunning() {
        return super.isRunning();
    }

    @Override // com.google.android.material.progressindicator.g
    public /* bridge */ /* synthetic */ boolean j() {
        return super.j();
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.F.t();
        K(getLevel() / 10000.0f);
    }

    @Override // com.google.android.material.progressindicator.g
    public /* bridge */ /* synthetic */ boolean l() {
        return super.l();
    }

    @Override // com.google.android.material.progressindicator.g
    public /* bridge */ /* synthetic */ boolean m() {
        return super.m();
    }

    @Override // com.google.android.material.progressindicator.g
    public /* bridge */ /* synthetic */ void o(c5 c5Var) {
        super.o(c5Var);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        float C = C(i);
        if (!this.I) {
            this.F.j(E() * 10000.0f);
            this.F.o(i);
            return true;
        }
        this.F.t();
        K(i / 10000.0f);
        H(C);
        return true;
    }

    @Override // com.google.android.material.progressindicator.g
    public /* bridge */ /* synthetic */ boolean s(boolean z, boolean z2, boolean z3) {
        return super.s(z, z2, z3);
    }

    @Override // com.google.android.material.progressindicator.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(int i) {
        super.setAlpha(i);
    }

    @Override // com.google.android.material.progressindicator.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    @Override // com.google.android.material.progressindicator.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setVisible(boolean z, boolean z2) {
        return super.setVisible(z, z2);
    }

    @Override // com.google.android.material.progressindicator.g, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void start() {
        super.start();
    }

    @Override // com.google.android.material.progressindicator.g, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void stop() {
        super.stop();
    }

    @Override // com.google.android.material.progressindicator.g
    boolean t(boolean z, boolean z2, boolean z3) {
        boolean t = super.t(z, z2, z3);
        float a2 = this.o.a(this.m.getContentResolver());
        if (a2 == 0.0f) {
            this.I = true;
            return t;
        }
        this.I = false;
        this.E.h(50.0f / a2);
        return t;
    }

    @Override // com.google.android.material.progressindicator.g
    public /* bridge */ /* synthetic */ boolean u(c5 c5Var) {
        return super.u(c5Var);
    }
}
