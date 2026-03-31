package com.google.android.material.progressindicator;

import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import defpackage.c5;
import defpackage.da2;
import defpackage.ra3;
import defpackage.s5;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class j extends g {
    private h D;
    private i E;
    private Drawable F;

    j(Context context, b bVar, h hVar, i iVar) {
        super(context, bVar);
        B(hVar);
        A(iVar);
    }

    static j v(Context context, CircularProgressIndicatorSpec circularProgressIndicatorSpec, c cVar) {
        j jVar = new j(context, circularProgressIndicatorSpec, cVar, circularProgressIndicatorSpec.o == 1 ? new e(context, circularProgressIndicatorSpec) : new d(circularProgressIndicatorSpec));
        jVar.C(ra3.b(context.getResources(), da2.c, null));
        return jVar;
    }

    static j w(Context context, LinearProgressIndicatorSpec linearProgressIndicatorSpec, k kVar) {
        return new j(context, linearProgressIndicatorSpec, kVar, linearProgressIndicatorSpec.o == 0 ? new l(linearProgressIndicatorSpec) : new m(context, linearProgressIndicatorSpec));
    }

    private boolean z() {
        s5 s5Var = this.o;
        return s5Var != null && s5Var.a(this.m.getContentResolver()) == 0.0f;
    }

    void A(i iVar) {
        this.E = iVar;
        iVar.e(this);
    }

    void B(h hVar) {
        this.D = hVar;
    }

    public void C(Drawable drawable) {
        this.F = drawable;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0109  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void draw(android.graphics.Canvas r15) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.progressindicator.j.draw(android.graphics.Canvas):void");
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
        Drawable drawable;
        boolean t = super.t(z, z2, z3);
        if (z() && (drawable = this.F) != null) {
            return drawable.setVisible(z, z2);
        }
        if (!isRunning()) {
            this.E.a();
        }
        if (z) {
            if (!z3) {
                return t;
            }
            this.E.g();
        }
        return t;
    }

    @Override // com.google.android.material.progressindicator.g
    public /* bridge */ /* synthetic */ boolean u(c5 c5Var) {
        return super.u(c5Var);
    }

    i x() {
        return this.E;
    }

    h y() {
        return this.D;
    }
}
