package defpackage;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import defpackage.qu0;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class vk0 extends ou0 {
    private boolean v;
    private float w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vk0(Guideline guideline, View view, boolean z) {
        super(guideline, view, z);
        v11.e(guideline, "guideline");
        v11.e(view, "parent");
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
        } else if (f <= e()) {
            this.v = true;
            o(e());
        }
    }

    @Override // defpackage.ou0
    public qu0 b() {
        if (!n()) {
            return new qu0.a(this.w);
        }
        qu0 b = super.b();
        v11.b(b);
        return b;
    }

    @Override // defpackage.ou0
    protected void g() {
        super.g();
        q(c().c);
    }

    @Override // defpackage.ou0
    public void h(float f) {
        super.h(f);
        q(f);
    }

    @Override // defpackage.ou0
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
