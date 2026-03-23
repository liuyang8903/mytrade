package defpackage;

import android.graphics.Outline;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class ne2 extends le2 {
    private boolean f = false;
    private float g = 0.0f;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            ne2 ne2Var = ne2.this;
            if (ne2Var.c == null || ne2Var.d.isEmpty()) {
                return;
            }
            ne2 ne2Var2 = ne2.this;
            RectF rectF = ne2Var2.d;
            outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, ne2Var2.g);
        }
    }

    ne2(View view) {
        n(view);
    }

    private float m() {
        RectF rectF;
        he2 he2Var = this.c;
        if (he2Var == null || (rectF = this.d) == null) {
            return 0.0f;
        }
        return he2Var.f.a(rectF);
    }

    private void n(View view) {
        view.setOutlineProvider(new a());
    }

    private boolean o() {
        he2 he2Var;
        if (this.d.isEmpty() || (he2Var = this.c) == null) {
            return false;
        }
        return he2Var.u(this.d);
    }

    private boolean p() {
        he2 he2Var;
        if (!this.d.isEmpty() && (he2Var = this.c) != null && this.b && !he2Var.u(this.d) && q(this.c)) {
            float a2 = this.c.r().a(this.d);
            float a3 = this.c.t().a(this.d);
            float a4 = this.c.j().a(this.d);
            float a5 = this.c.l().a(this.d);
            if (a2 == 0.0f && a4 == 0.0f && a3 == a5) {
                RectF rectF = this.d;
                rectF.set(rectF.left - a3, rectF.top, rectF.right, rectF.bottom);
                this.g = a3;
                return true;
            }
            if (a2 == 0.0f && a3 == 0.0f && a4 == a5) {
                RectF rectF2 = this.d;
                rectF2.set(rectF2.left, rectF2.top - a4, rectF2.right, rectF2.bottom);
                this.g = a4;
                return true;
            }
            if (a3 == 0.0f && a5 == 0.0f && a2 == a4) {
                RectF rectF3 = this.d;
                rectF3.set(rectF3.left, rectF3.top, rectF3.right + a2, rectF3.bottom);
                this.g = a2;
                return true;
            }
            if (a4 == 0.0f && a5 == 0.0f && a2 == a3) {
                RectF rectF4 = this.d;
                rectF4.set(rectF4.left, rectF4.top, rectF4.right, rectF4.bottom + a2);
                this.g = a2;
                return true;
            }
        }
        return false;
    }

    private static boolean q(he2 he2Var) {
        return (he2Var.q() instanceof z52) && (he2Var.s() instanceof z52) && (he2Var.i() instanceof z52) && (he2Var.k() instanceof z52);
    }

    @Override // defpackage.le2
    void b(View view) {
        this.g = m();
        this.f = o() || p();
        view.setClipToOutline(!j());
        if (j()) {
            view.invalidate();
        } else {
            view.invalidateOutline();
        }
    }

    @Override // defpackage.le2
    boolean j() {
        return !this.f || this.a;
    }
}
