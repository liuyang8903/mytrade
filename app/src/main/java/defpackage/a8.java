package defpackage;

import defpackage.xb1;
import defpackage.xr2;
import java.util.ArrayList;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class a8 implements xb1.a {
    public a e;
    xr2 a = null;
    float b = 0.0f;
    boolean c = false;
    ArrayList d = new ArrayList();
    boolean f = false;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface a {
        float a(xr2 xr2Var);

        boolean b(xr2 xr2Var);

        int c();

        void clear();

        xr2 d(int i);

        void e(xr2 xr2Var, float f, boolean z);

        void f();

        float g(int i);

        float h(xr2 xr2Var, boolean z);

        float i(a8 a8Var, boolean z);

        void j(float f);

        void k(xr2 xr2Var, float f);
    }

    public a8() {
    }

    private boolean u(xr2 xr2Var, xb1 xb1Var) {
        return xr2Var.y <= 1;
    }

    private xr2 w(boolean[] zArr, xr2 xr2Var) {
        xr2.a aVar;
        int c = this.e.c();
        xr2 xr2Var2 = null;
        float f = 0.0f;
        for (int i = 0; i < c; i++) {
            float g = this.e.g(i);
            if (g < 0.0f) {
                xr2 d = this.e.d(i);
                if ((zArr == null || !zArr[d.o]) && d != xr2Var && (((aVar = d.v) == xr2.a.SLACK || aVar == xr2.a.ERROR) && g < f)) {
                    f = g;
                    xr2Var2 = d;
                }
            }
        }
        return xr2Var2;
    }

    public void A(xb1 xb1Var, xr2 xr2Var, boolean z) {
        if (xr2Var == null || !xr2Var.s) {
            return;
        }
        this.b += xr2Var.r * this.e.a(xr2Var);
        this.e.h(xr2Var, z);
        if (z) {
            xr2Var.g(this);
        }
        if (xb1.t && this.e.c() == 0) {
            this.f = true;
            xb1Var.a = true;
        }
    }

    public void B(xb1 xb1Var, a8 a8Var, boolean z) {
        this.b += a8Var.b * this.e.i(a8Var, z);
        if (z) {
            a8Var.a.g(this);
        }
        if (xb1.t && this.a != null && this.e.c() == 0) {
            this.f = true;
            xb1Var.a = true;
        }
    }

    public void C(xb1 xb1Var, xr2 xr2Var, boolean z) {
        if (xr2Var == null || !xr2Var.z) {
            return;
        }
        float a2 = this.e.a(xr2Var);
        this.b += xr2Var.B * a2;
        this.e.h(xr2Var, z);
        if (z) {
            xr2Var.g(this);
        }
        this.e.e(xb1Var.n.d[xr2Var.A], a2, z);
        if (xb1.t && this.e.c() == 0) {
            this.f = true;
            xb1Var.a = true;
        }
    }

    public void D(xb1 xb1Var) {
        if (xb1Var.g.length == 0) {
            return;
        }
        boolean z = false;
        while (!z) {
            int c = this.e.c();
            for (int i = 0; i < c; i++) {
                xr2 d = this.e.d(i);
                if (d.p != -1 || d.s || d.z) {
                    this.d.add(d);
                }
            }
            int size = this.d.size();
            if (size > 0) {
                for (int i2 = 0; i2 < size; i2++) {
                    xr2 xr2Var = (xr2) this.d.get(i2);
                    if (xr2Var.s) {
                        A(xb1Var, xr2Var, true);
                    } else if (xr2Var.z) {
                        C(xb1Var, xr2Var, true);
                    } else {
                        B(xb1Var, xb1Var.g[xr2Var.p], true);
                    }
                }
                this.d.clear();
            } else {
                z = true;
            }
        }
        if (xb1.t && this.a != null && this.e.c() == 0) {
            this.f = true;
            xb1Var.a = true;
        }
    }

    @Override // xb1.a
    public xr2 a(xb1 xb1Var, boolean[] zArr) {
        return w(zArr, null);
    }

    @Override // xb1.a
    public void b(xb1.a aVar) {
        if (aVar instanceof a8) {
            a8 a8Var = (a8) aVar;
            this.a = null;
            this.e.clear();
            for (int i = 0; i < a8Var.e.c(); i++) {
                this.e.e(a8Var.e.d(i), a8Var.e.g(i), true);
            }
        }
    }

    @Override // xb1.a
    public void c(xr2 xr2Var) {
        int i = xr2Var.q;
        float f = 1.0f;
        if (i != 1) {
            if (i == 2) {
                f = 1000.0f;
            } else if (i == 3) {
                f = 1000000.0f;
            } else if (i == 4) {
                f = 1.0E9f;
            } else if (i == 5) {
                f = 1.0E12f;
            }
        }
        this.e.k(xr2Var, f);
    }

    @Override // xb1.a
    public void clear() {
        this.e.clear();
        this.a = null;
        this.b = 0.0f;
    }

    public a8 d(xb1 xb1Var, int i) {
        this.e.k(xb1Var.o(i, "ep"), 1.0f);
        this.e.k(xb1Var.o(i, "em"), -1.0f);
        return this;
    }

    a8 e(xr2 xr2Var, int i) {
        this.e.k(xr2Var, i);
        return this;
    }

    boolean f(xb1 xb1Var) {
        boolean z;
        xr2 g = g(xb1Var);
        if (g == null) {
            z = true;
        } else {
            x(g);
            z = false;
        }
        if (this.e.c() == 0) {
            this.f = true;
        }
        return z;
    }

    xr2 g(xb1 xb1Var) {
        boolean u;
        boolean u2;
        int c = this.e.c();
        xr2 xr2Var = null;
        float f = 0.0f;
        float f2 = 0.0f;
        boolean z = false;
        boolean z2 = false;
        xr2 xr2Var2 = null;
        for (int i = 0; i < c; i++) {
            float g = this.e.g(i);
            xr2 d = this.e.d(i);
            if (d.v == xr2.a.UNRESTRICTED) {
                if (xr2Var == null) {
                    u2 = u(d, xb1Var);
                } else if (f > g) {
                    u2 = u(d, xb1Var);
                } else if (!z && u(d, xb1Var)) {
                    f = g;
                    xr2Var = d;
                    z = true;
                }
                z = u2;
                f = g;
                xr2Var = d;
            } else if (xr2Var == null && g < 0.0f) {
                if (xr2Var2 == null) {
                    u = u(d, xb1Var);
                } else if (f2 > g) {
                    u = u(d, xb1Var);
                } else if (!z2 && u(d, xb1Var)) {
                    f2 = g;
                    xr2Var2 = d;
                    z2 = true;
                }
                z2 = u;
                f2 = g;
                xr2Var2 = d;
            }
        }
        return xr2Var != null ? xr2Var : xr2Var2;
    }

    @Override // xb1.a
    public xr2 getKey() {
        return this.a;
    }

    a8 h(xr2 xr2Var, xr2 xr2Var2, int i, float f, xr2 xr2Var3, xr2 xr2Var4, int i2) {
        if (xr2Var2 == xr2Var3) {
            this.e.k(xr2Var, 1.0f);
            this.e.k(xr2Var4, 1.0f);
            this.e.k(xr2Var2, -2.0f);
            return this;
        }
        if (f == 0.5f) {
            this.e.k(xr2Var, 1.0f);
            this.e.k(xr2Var2, -1.0f);
            this.e.k(xr2Var3, -1.0f);
            this.e.k(xr2Var4, 1.0f);
            if (i > 0 || i2 > 0) {
                this.b = (-i) + i2;
                return this;
            }
        } else {
            if (f <= 0.0f) {
                this.e.k(xr2Var, -1.0f);
                this.e.k(xr2Var2, 1.0f);
                this.b = i;
                return this;
            }
            if (f >= 1.0f) {
                this.e.k(xr2Var4, -1.0f);
                this.e.k(xr2Var3, 1.0f);
                this.b = -i2;
                return this;
            }
            float f2 = 1.0f - f;
            this.e.k(xr2Var, f2 * 1.0f);
            this.e.k(xr2Var2, f2 * (-1.0f));
            this.e.k(xr2Var3, (-1.0f) * f);
            this.e.k(xr2Var4, 1.0f * f);
            if (i > 0 || i2 > 0) {
                this.b = ((-i) * f2) + (i2 * f);
                return this;
            }
        }
        return this;
    }

    a8 i(xr2 xr2Var, int i) {
        this.a = xr2Var;
        float f = i;
        xr2Var.r = f;
        this.b = f;
        this.f = true;
        return this;
    }

    @Override // xb1.a
    public boolean isEmpty() {
        return this.a == null && this.b == 0.0f && this.e.c() == 0;
    }

    a8 j(xr2 xr2Var, xr2 xr2Var2, float f) {
        this.e.k(xr2Var, -1.0f);
        this.e.k(xr2Var2, f);
        return this;
    }

    public a8 k(xr2 xr2Var, xr2 xr2Var2, xr2 xr2Var3, xr2 xr2Var4, float f) {
        this.e.k(xr2Var, -1.0f);
        this.e.k(xr2Var2, 1.0f);
        this.e.k(xr2Var3, f);
        this.e.k(xr2Var4, -f);
        return this;
    }

    public a8 l(float f, float f2, float f3, xr2 xr2Var, xr2 xr2Var2, xr2 xr2Var3, xr2 xr2Var4) {
        this.b = 0.0f;
        if (f2 == 0.0f || f == f3) {
            this.e.k(xr2Var, 1.0f);
            this.e.k(xr2Var2, -1.0f);
            this.e.k(xr2Var4, 1.0f);
            this.e.k(xr2Var3, -1.0f);
            return this;
        }
        if (f == 0.0f) {
            this.e.k(xr2Var, 1.0f);
            this.e.k(xr2Var2, -1.0f);
            return this;
        }
        if (f3 == 0.0f) {
            this.e.k(xr2Var3, 1.0f);
            this.e.k(xr2Var4, -1.0f);
            return this;
        }
        float f4 = (f / f2) / (f3 / f2);
        this.e.k(xr2Var, 1.0f);
        this.e.k(xr2Var2, -1.0f);
        this.e.k(xr2Var4, f4);
        this.e.k(xr2Var3, -f4);
        return this;
    }

    public a8 m(xr2 xr2Var, int i) {
        if (i < 0) {
            this.b = i * (-1);
            this.e.k(xr2Var, 1.0f);
            return this;
        }
        this.b = i;
        this.e.k(xr2Var, -1.0f);
        return this;
    }

    public a8 n(xr2 xr2Var, xr2 xr2Var2, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = i;
        }
        if (z) {
            this.e.k(xr2Var, 1.0f);
            this.e.k(xr2Var2, -1.0f);
            return this;
        }
        this.e.k(xr2Var, -1.0f);
        this.e.k(xr2Var2, 1.0f);
        return this;
    }

    public a8 o(xr2 xr2Var, xr2 xr2Var2, xr2 xr2Var3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = i;
        }
        if (z) {
            this.e.k(xr2Var, 1.0f);
            this.e.k(xr2Var2, -1.0f);
            this.e.k(xr2Var3, -1.0f);
            return this;
        }
        this.e.k(xr2Var, -1.0f);
        this.e.k(xr2Var2, 1.0f);
        this.e.k(xr2Var3, 1.0f);
        return this;
    }

    public a8 p(xr2 xr2Var, xr2 xr2Var2, xr2 xr2Var3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = i;
        }
        if (z) {
            this.e.k(xr2Var, 1.0f);
            this.e.k(xr2Var2, -1.0f);
            this.e.k(xr2Var3, 1.0f);
            return this;
        }
        this.e.k(xr2Var, -1.0f);
        this.e.k(xr2Var2, 1.0f);
        this.e.k(xr2Var3, -1.0f);
        return this;
    }

    public a8 q(xr2 xr2Var, xr2 xr2Var2, xr2 xr2Var3, xr2 xr2Var4, float f) {
        this.e.k(xr2Var3, 0.5f);
        this.e.k(xr2Var4, 0.5f);
        this.e.k(xr2Var, -0.5f);
        this.e.k(xr2Var2, -0.5f);
        this.b = -f;
        return this;
    }

    void r() {
        float f = this.b;
        if (f < 0.0f) {
            this.b = f * (-1.0f);
            this.e.f();
        }
    }

    boolean s() {
        xr2 xr2Var = this.a;
        if (xr2Var != null) {
            return xr2Var.v == xr2.a.UNRESTRICTED || this.b >= 0.0f;
        }
        return false;
    }

    boolean t(xr2 xr2Var) {
        return this.e.b(xr2Var);
    }

    public String toString() {
        return z();
    }

    public xr2 v(xr2 xr2Var) {
        return w(null, xr2Var);
    }

    void x(xr2 xr2Var) {
        xr2 xr2Var2 = this.a;
        if (xr2Var2 != null) {
            this.e.k(xr2Var2, -1.0f);
            this.a.p = -1;
            this.a = null;
        }
        float h = this.e.h(xr2Var, true) * (-1.0f);
        this.a = xr2Var;
        if (h == 1.0f) {
            return;
        }
        this.b /= h;
        this.e.j(h);
    }

    public void y() {
        this.a = null;
        this.e.clear();
        this.b = 0.0f;
        this.f = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    java.lang.String z() {
        /*
            Method dump skipped, instructions count: 256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a8.z():java.lang.String");
    }

    public a8(qi qiVar) {
        this.e = new y7(this, qiVar);
    }
}
