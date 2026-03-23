package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class he2 {
    public static final w70 m = new z32(0.5f);
    x70 a;
    x70 b;
    x70 c;
    x70 d;
    w70 e;
    w70 f;
    w70 g;
    w70 h;
    yg0 i;
    yg0 j;
    yg0 k;
    yg0 l;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface c {
        w70 a(w70 w70Var);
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

    private static b d(Context context, int i, int i2, w70 w70Var) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i);
        if (i2 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i2);
        }
        TypedArray obtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(j22.Y8);
        try {
            int i3 = obtainStyledAttributes.getInt(j22.Z8, 0);
            int i4 = obtainStyledAttributes.getInt(j22.c9, i3);
            int i5 = obtainStyledAttributes.getInt(j22.d9, i3);
            int i6 = obtainStyledAttributes.getInt(j22.b9, i3);
            int i7 = obtainStyledAttributes.getInt(j22.a9, i3);
            w70 m2 = m(obtainStyledAttributes, j22.e9, w70Var);
            w70 m3 = m(obtainStyledAttributes, j22.h9, m2);
            w70 m4 = m(obtainStyledAttributes, j22.i9, m2);
            w70 m5 = m(obtainStyledAttributes, j22.g9, m2);
            return new b().C(i4, m3).G(i5, m4).x(i6, m5).t(i7, m(obtainStyledAttributes, j22.f9, m2));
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

    public static b g(Context context, AttributeSet attributeSet, int i, int i2, w70 w70Var) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j22.l6, i, i2);
        int resourceId = obtainStyledAttributes.getResourceId(j22.m6, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(j22.n6, 0);
        obtainStyledAttributes.recycle();
        return d(context, resourceId, resourceId2, w70Var);
    }

    private static w70 m(TypedArray typedArray, int i, w70 w70Var) {
        TypedValue peekValue = typedArray.peekValue(i);
        if (peekValue != null) {
            int i2 = peekValue.type;
            if (i2 == 5) {
                return new defpackage.c(TypedValue.complexToDimensionPixelSize(peekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i2 == 6) {
                return new z32(peekValue.getFraction(1.0f, 1.0f));
            }
        }
        return w70Var;
    }

    public yg0 h() {
        return this.k;
    }

    public x70 i() {
        return this.d;
    }

    public w70 j() {
        return this.h;
    }

    public x70 k() {
        return this.c;
    }

    public w70 l() {
        return this.g;
    }

    public yg0 n() {
        return this.l;
    }

    public yg0 o() {
        return this.j;
    }

    public yg0 p() {
        return this.i;
    }

    public x70 q() {
        return this.a;
    }

    public w70 r() {
        return this.e;
    }

    public x70 s() {
        return this.b;
    }

    public w70 t() {
        return this.f;
    }

    public boolean u(RectF rectF) {
        boolean z = this.l.getClass().equals(yg0.class) && this.j.getClass().equals(yg0.class) && this.i.getClass().equals(yg0.class) && this.k.getClass().equals(yg0.class);
        float a2 = this.e.a(rectF);
        return z && ((this.f.a(rectF) > a2 ? 1 : (this.f.a(rectF) == a2 ? 0 : -1)) == 0 && (this.h.a(rectF) > a2 ? 1 : (this.h.a(rectF) == a2 ? 0 : -1)) == 0 && (this.g.a(rectF) > a2 ? 1 : (this.g.a(rectF) == a2 ? 0 : -1)) == 0) && ((this.b instanceof z52) && (this.a instanceof z52) && (this.c instanceof z52) && (this.d instanceof z52));
    }

    public b v() {
        return new b(this);
    }

    public he2 w(float f) {
        return v().o(f).m();
    }

    public he2 x(w70 w70Var) {
        return v().p(w70Var).m();
    }

    public he2 y(c cVar) {
        return v().F(cVar.a(r())).J(cVar.a(t())).w(cVar.a(j())).A(cVar.a(l())).m();
    }

    private he2(b bVar) {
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

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b {
        private x70 a;
        private x70 b;
        private x70 c;
        private x70 d;
        private w70 e;
        private w70 f;
        private w70 g;
        private w70 h;
        private yg0 i;
        private yg0 j;
        private yg0 k;
        private yg0 l;

        public b() {
            this.a = od1.b();
            this.b = od1.b();
            this.c = od1.b();
            this.d = od1.b();
            this.e = new defpackage.c(0.0f);
            this.f = new defpackage.c(0.0f);
            this.g = new defpackage.c(0.0f);
            this.h = new defpackage.c(0.0f);
            this.i = od1.c();
            this.j = od1.c();
            this.k = od1.c();
            this.l = od1.c();
        }

        private static float n(x70 x70Var) {
            if (x70Var instanceof z52) {
                return ((z52) x70Var).a;
            }
            if (x70Var instanceof o90) {
                return ((o90) x70Var).a;
            }
            return -1.0f;
        }

        public b A(w70 w70Var) {
            this.g = w70Var;
            return this;
        }

        public b B(yg0 yg0Var) {
            this.i = yg0Var;
            return this;
        }

        public b C(int i, w70 w70Var) {
            return D(od1.a(i)).F(w70Var);
        }

        public b D(x70 x70Var) {
            this.a = x70Var;
            float n = n(x70Var);
            if (n != -1.0f) {
                E(n);
            }
            return this;
        }

        public b E(float f) {
            this.e = new defpackage.c(f);
            return this;
        }

        public b F(w70 w70Var) {
            this.e = w70Var;
            return this;
        }

        public b G(int i, w70 w70Var) {
            return H(od1.a(i)).J(w70Var);
        }

        public b H(x70 x70Var) {
            this.b = x70Var;
            float n = n(x70Var);
            if (n != -1.0f) {
                I(n);
            }
            return this;
        }

        public b I(float f) {
            this.f = new defpackage.c(f);
            return this;
        }

        public b J(w70 w70Var) {
            this.f = w70Var;
            return this;
        }

        public he2 m() {
            return new he2(this);
        }

        public b o(float f) {
            return E(f).I(f).z(f).v(f);
        }

        public b p(w70 w70Var) {
            return F(w70Var).J(w70Var).A(w70Var).w(w70Var);
        }

        public b q(int i, float f) {
            return r(od1.a(i)).o(f);
        }

        public b r(x70 x70Var) {
            return D(x70Var).H(x70Var).y(x70Var).u(x70Var);
        }

        public b s(yg0 yg0Var) {
            this.k = yg0Var;
            return this;
        }

        public b t(int i, w70 w70Var) {
            return u(od1.a(i)).w(w70Var);
        }

        public b u(x70 x70Var) {
            this.d = x70Var;
            float n = n(x70Var);
            if (n != -1.0f) {
                v(n);
            }
            return this;
        }

        public b v(float f) {
            this.h = new defpackage.c(f);
            return this;
        }

        public b w(w70 w70Var) {
            this.h = w70Var;
            return this;
        }

        public b x(int i, w70 w70Var) {
            return y(od1.a(i)).A(w70Var);
        }

        public b y(x70 x70Var) {
            this.c = x70Var;
            float n = n(x70Var);
            if (n != -1.0f) {
                z(n);
            }
            return this;
        }

        public b z(float f) {
            this.g = new defpackage.c(f);
            return this;
        }

        public b(he2 he2Var) {
            this.a = od1.b();
            this.b = od1.b();
            this.c = od1.b();
            this.d = od1.b();
            this.e = new defpackage.c(0.0f);
            this.f = new defpackage.c(0.0f);
            this.g = new defpackage.c(0.0f);
            this.h = new defpackage.c(0.0f);
            this.i = od1.c();
            this.j = od1.c();
            this.k = od1.c();
            this.l = od1.c();
            this.a = he2Var.a;
            this.b = he2Var.b;
            this.c = he2Var.c;
            this.d = he2Var.d;
            this.e = he2Var.e;
            this.f = he2Var.f;
            this.g = he2Var.g;
            this.h = he2Var.h;
            this.i = he2Var.i;
            this.j = he2Var.j;
            this.k = he2Var.k;
            this.l = he2Var.l;
        }
    }

    public he2() {
        this.a = od1.b();
        this.b = od1.b();
        this.c = od1.b();
        this.d = od1.b();
        this.e = new defpackage.c(0.0f);
        this.f = new defpackage.c(0.0f);
        this.g = new defpackage.c(0.0f);
        this.h = new defpackage.c(0.0f);
        this.i = od1.c();
        this.j = od1.c();
        this.k = od1.c();
        this.l = od1.c();
    }
}
