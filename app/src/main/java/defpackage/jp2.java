package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class jp2 {
    public static final c90 m = new sd2(0.5f);
    d90 a;
    d90 b;
    d90 c;
    d90 d;
    c90 e;
    c90 f;
    c90 g;
    c90 h;
    lj0 i;
    lj0 j;
    lj0 k;
    lj0 l;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface c {
        c90 a(c90 c90Var);
    }

    public static b a() {
        return new b();
    }

    public static b b(Context context, int i, int i2) {
        return c(context, i, i2, 0);
    }

    private static b c(Context context, int i, int i2, int i3) {
        return d(context, i, i2, new defpackage.c(i3));
    }

    private static b d(Context context, int i, int i2, c90 c90Var) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i);
        if (i2 != 0) {
            contextThemeWrapper.getTheme().applyStyle(i2, true);
        }
        TypedArray obtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(tb2.o9);
        try {
            int i3 = obtainStyledAttributes.getInt(tb2.p9, 0);
            int i4 = obtainStyledAttributes.getInt(tb2.s9, i3);
            int i5 = obtainStyledAttributes.getInt(tb2.t9, i3);
            int i6 = obtainStyledAttributes.getInt(tb2.r9, i3);
            int i7 = obtainStyledAttributes.getInt(tb2.q9, i3);
            c90 m2 = m(obtainStyledAttributes, tb2.u9, c90Var);
            c90 m3 = m(obtainStyledAttributes, tb2.x9, m2);
            c90 m4 = m(obtainStyledAttributes, tb2.y9, m2);
            c90 m5 = m(obtainStyledAttributes, tb2.w9, m2);
            return new b().C(i4, m3).G(i5, m4).x(i6, m5).t(i7, m(obtainStyledAttributes, tb2.v9, m2));
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static b e(Context context, AttributeSet attributeSet, int i, int i2) {
        return f(context, attributeSet, i, i2, 0);
    }

    public static b f(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        return g(context, attributeSet, i, i2, new defpackage.c(i3));
    }

    public static b g(Context context, AttributeSet attributeSet, int i, int i2, c90 c90Var) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, tb2.i6, i, i2);
        int resourceId = obtainStyledAttributes.getResourceId(tb2.j6, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(tb2.k6, 0);
        obtainStyledAttributes.recycle();
        return d(context, resourceId, resourceId2, c90Var);
    }

    public static c90 m(TypedArray typedArray, int i, c90 c90Var) {
        TypedValue peekValue = typedArray.peekValue(i);
        if (peekValue != null) {
            int i2 = peekValue.type;
            if (i2 == 5) {
                return new defpackage.c(TypedValue.complexToDimensionPixelSize(peekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i2 == 6) {
                return new sd2(peekValue.getFraction(1.0f, 1.0f));
            }
        }
        return c90Var;
    }

    public lj0 h() {
        return this.k;
    }

    public d90 i() {
        return this.d;
    }

    public c90 j() {
        return this.h;
    }

    public d90 k() {
        return this.c;
    }

    public c90 l() {
        return this.g;
    }

    public lj0 n() {
        return this.l;
    }

    public lj0 o() {
        return this.j;
    }

    public lj0 p() {
        return this.i;
    }

    public d90 q() {
        return this.a;
    }

    public c90 r() {
        return this.e;
    }

    public d90 s() {
        return this.b;
    }

    public c90 t() {
        return this.f;
    }

    public String toString() {
        return "[" + r() + ", " + t() + ", " + l() + ", " + j() + "]";
    }

    public boolean u() {
        return (this.b instanceof cg2) && (this.a instanceof cg2) && (this.c instanceof cg2) && (this.d instanceof cg2);
    }

    public boolean v(RectF rectF) {
        boolean z = this.l.getClass().equals(lj0.class) && this.j.getClass().equals(lj0.class) && this.i.getClass().equals(lj0.class) && this.k.getClass().equals(lj0.class);
        float a2 = this.e.a(rectF);
        return z && ((this.f.a(rectF) > a2 ? 1 : (this.f.a(rectF) == a2 ? 0 : -1)) == 0 && (this.h.a(rectF) > a2 ? 1 : (this.h.a(rectF) == a2 ? 0 : -1)) == 0 && (this.g.a(rectF) > a2 ? 1 : (this.g.a(rectF) == a2 ? 0 : -1)) == 0) && u();
    }

    public b w() {
        return new b(this);
    }

    public jp2 x(float f) {
        return w().o(f).m();
    }

    public jp2 y(c90 c90Var) {
        return w().p(c90Var).m();
    }

    public jp2 z(c cVar) {
        return w().F(cVar.a(r())).J(cVar.a(t())).w(cVar.a(j())).A(cVar.a(l())).m();
    }

    private jp2(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        this.d = bVar.d;
        this.e = bVar.e;
        this.f = bVar.f;
        this.g = bVar.g;
        this.h = bVar.h;
        this.i = bVar.i;
        this.j = bVar.j;
        this.k = bVar.k;
        this.l = bVar.l;
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b {
        private d90 a;
        private d90 b;
        private d90 c;
        private d90 d;
        private c90 e;
        private c90 f;
        private c90 g;
        private c90 h;
        private lj0 i;
        private lj0 j;
        private lj0 k;
        private lj0 l;

        public b() {
            this.a = zi1.b();
            this.b = zi1.b();
            this.c = zi1.b();
            this.d = zi1.b();
            this.e = new defpackage.c(0.0f);
            this.f = new defpackage.c(0.0f);
            this.g = new defpackage.c(0.0f);
            this.h = new defpackage.c(0.0f);
            this.i = zi1.c();
            this.j = zi1.c();
            this.k = zi1.c();
            this.l = zi1.c();
        }

        private static float n(d90 d90Var) {
            if (d90Var instanceof cg2) {
                return ((cg2) d90Var).a;
            }
            if (d90Var instanceof bb0) {
                return ((bb0) d90Var).a;
            }
            return -1.0f;
        }

        public b A(c90 c90Var) {
            this.g = c90Var;
            return this;
        }

        public b B(lj0 lj0Var) {
            this.i = lj0Var;
            return this;
        }

        public b C(int i, c90 c90Var) {
            return D(zi1.a(i)).F(c90Var);
        }

        public b D(d90 d90Var) {
            this.a = d90Var;
            float n = n(d90Var);
            if (n != -1.0f) {
                E(n);
            }
            return this;
        }

        public b E(float f) {
            this.e = new defpackage.c(f);
            return this;
        }

        public b F(c90 c90Var) {
            this.e = c90Var;
            return this;
        }

        public b G(int i, c90 c90Var) {
            return H(zi1.a(i)).J(c90Var);
        }

        public b H(d90 d90Var) {
            this.b = d90Var;
            float n = n(d90Var);
            if (n != -1.0f) {
                I(n);
            }
            return this;
        }

        public b I(float f) {
            this.f = new defpackage.c(f);
            return this;
        }

        public b J(c90 c90Var) {
            this.f = c90Var;
            return this;
        }

        public jp2 m() {
            return new jp2(this);
        }

        public b o(float f) {
            return E(f).I(f).z(f).v(f);
        }

        public b p(c90 c90Var) {
            return F(c90Var).J(c90Var).A(c90Var).w(c90Var);
        }

        public b q(int i, float f) {
            return r(zi1.a(i)).o(f);
        }

        public b r(d90 d90Var) {
            return D(d90Var).H(d90Var).y(d90Var).u(d90Var);
        }

        public b s(lj0 lj0Var) {
            this.k = lj0Var;
            return this;
        }

        public b t(int i, c90 c90Var) {
            return u(zi1.a(i)).w(c90Var);
        }

        public b u(d90 d90Var) {
            this.d = d90Var;
            float n = n(d90Var);
            if (n != -1.0f) {
                v(n);
            }
            return this;
        }

        public b v(float f) {
            this.h = new defpackage.c(f);
            return this;
        }

        public b w(c90 c90Var) {
            this.h = c90Var;
            return this;
        }

        public b x(int i, c90 c90Var) {
            return y(zi1.a(i)).A(c90Var);
        }

        public b y(d90 d90Var) {
            this.c = d90Var;
            float n = n(d90Var);
            if (n != -1.0f) {
                z(n);
            }
            return this;
        }

        public b z(float f) {
            this.g = new defpackage.c(f);
            return this;
        }

        public b(jp2 jp2Var) {
            this.a = zi1.b();
            this.b = zi1.b();
            this.c = zi1.b();
            this.d = zi1.b();
            this.e = new defpackage.c(0.0f);
            this.f = new defpackage.c(0.0f);
            this.g = new defpackage.c(0.0f);
            this.h = new defpackage.c(0.0f);
            this.i = zi1.c();
            this.j = zi1.c();
            this.k = zi1.c();
            this.l = zi1.c();
            this.a = jp2Var.a;
            this.b = jp2Var.b;
            this.c = jp2Var.c;
            this.d = jp2Var.d;
            this.e = jp2Var.e;
            this.f = jp2Var.f;
            this.g = jp2Var.g;
            this.h = jp2Var.h;
            this.i = jp2Var.i;
            this.j = jp2Var.j;
            this.k = jp2Var.k;
            this.l = jp2Var.l;
        }
    }

    public jp2() {
        this.a = zi1.b();
        this.b = zi1.b();
        this.c = zi1.b();
        this.d = zi1.b();
        this.e = new defpackage.c(0.0f);
        this.f = new defpackage.c(0.0f);
        this.g = new defpackage.c(0.0f);
        this.h = new defpackage.c(0.0f);
        this.i = zi1.c();
        this.j = zi1.c();
        this.k = zi1.c();
        this.l = zi1.c();
    }
}
