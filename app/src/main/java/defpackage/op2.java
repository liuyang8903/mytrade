package defpackage;

import android.graphics.Outline;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class op2 extends np2 {
    private boolean f = false;
    private float g = 0.0f;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            op2 op2Var = op2.this;
            if (op2Var.c == null || op2Var.d.isEmpty()) {
                return;
            }
            op2 op2Var2 = op2.this;
            RectF rectF = op2Var2.d;
            outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, op2Var2.g);
        }
    }

    op2(View view) {
        n(view);
    }

    private float m() {
        RectF rectF;
        jp2 jp2Var = this.c;
        if (jp2Var == null || (rectF = this.d) == null) {
            return 0.0f;
        }
        return jp2Var.f.a(rectF);
    }

    private void n(View view) {
        view.setOutlineProvider(new a());
    }

    private boolean o() {
        jp2 jp2Var;
        if (this.d.isEmpty() || (jp2Var = this.c) == null) {
            return false;
        }
        return jp2Var.v(this.d);
    }

    private boolean p() {
        jp2 jp2Var;
        if (!this.d.isEmpty() && (jp2Var = this.c) != null && this.b && !jp2Var.v(this.d) && q(this.c)) {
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

    private static boolean q(jp2 jp2Var) {
        return (jp2Var.q() instanceof cg2) && (jp2Var.s() instanceof cg2) && (jp2Var.i() instanceof cg2) && (jp2Var.k() instanceof cg2);
    }

    @Override // defpackage.np2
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

    @Override // defpackage.np2
    boolean j() {
        return !this.f || this.a;
    }
}
