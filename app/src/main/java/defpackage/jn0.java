package defpackage;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import defpackage.vy0;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class jn0 extends ty0 {
    private boolean v;
    private float w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jn0(Guideline guideline, View view, boolean z) {
        super(guideline, view, z);
        k61.e(guideline, "guideline");
        k61.e(view, "parent");
        this.w = 0.3f;
    }

    private final void m(float f) {
        ConstraintLayout.LayoutParams c = c();
        c.c = f;
        this.v = false;
        i(c);
    }

    private final void o(float f) {
        super.h(f);
    }

    private final void q(float f) {
        if (f >= d()) {
            this.v = true;
        } else if (f > e()) {
            this.v = false;
        } else {
            this.v = true;
            o(e());
        }
    }

    @Override // defpackage.ty0
    public vy0 b() {
        if (!n()) {
            return new vy0.a(this.w);
        }
        vy0 b = super.b();
        k61.b(b);
        return b;
    }

    @Override // defpackage.ty0
    protected void g() {
        super.g();
        q(c().c);
    }

    @Override // defpackage.ty0
    public void h(float f) {
        super.h(f);
        q(f);
    }

    @Override // defpackage.ty0
    public void k(float f) {
        super.k(f);
        q(a());
    }

    public final void l(float f) {
        ConstraintLayout.LayoutParams c = c();
        this.w = f;
        c.c = e();
        this.v = true;
        i(c);
    }

    public final boolean n() {
        return !this.v;
    }

    public final void p() {
        if (this.v) {
            m(this.w);
        } else {
            l(c().c);
        }
    }
}
