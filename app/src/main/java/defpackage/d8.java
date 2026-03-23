package defpackage;

import defpackage.pg2;
import defpackage.y61;
import java.util.ArrayList;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class d8 implements y61.a {
    public a e;
    pg2 a = null;
    float b = 0.0f;
    boolean c = false;
    ArrayList d = new ArrayList();
    boolean f = false;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface a {
        float a(pg2 pg2Var);

        boolean b(pg2 pg2Var);

        int c();

        void clear();

        pg2 d(int i);

        void e(pg2 pg2Var, float f, boolean z);

        void f();

        float g(int i);

        float h(pg2 pg2Var, boolean z);

        float i(d8 d8Var, boolean z);

        void j(float f);

        void k(pg2 pg2Var, float f);
    }

    public d8() {
    }

    private boolean v(pg2 pg2Var, y61 y61Var) {
        return pg2Var.m <= 1;
    }

    private pg2 x(boolean[] zArr, pg2 pg2Var) {
        pg2.a aVar;
        int c = this.e.c();
        pg2 pg2Var2 = null;
        float f = 0.0f;
        for (int i = 0; i < c; i++) {
            float g = this.e.g(i);
            if (g < 0.0f) {
                pg2 d = this.e.d(i);
                if ((zArr == null || !zArr[d.c]) && d != pg2Var && (((aVar = d.j) == pg2.a.SLACK || aVar == pg2.a.ERROR) && g < f)) {
                    f = g;
                    pg2Var2 = d;
                }
            }
        }
        return pg2Var2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    java.lang.String A() {
        /*
            Method dump skipped, instructions count: 257
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d8.A():java.lang.String");
    }

    public void B(y61 y61Var, pg2 pg2Var, boolean z) {
        if (pg2Var.g) {
            this.b += pg2Var.f * this.e.a(pg2Var);
            this.e.h(pg2Var, z);
            if (z) {
                pg2Var.c(this);
            }
        }
    }

    public void C(d8 d8Var, boolean z) {
        this.b += d8Var.b * this.e.i(d8Var, z);
        if (z) {
            d8Var.a.c(this);
        }
    }

    public void D(y61 y61Var) {
        if (y61Var.f.length == 0) {
            return;
        }
        boolean z = false;
        while (!z) {
            int c = this.e.c();
            for (int i = 0; i < c; i++) {
                pg2 d = this.e.d(i);
                if (d.d != -1 || d.g) {
                    this.d.add(d);
                }
            }
            if (this.d.size() > 0) {
                ArrayList arrayList = this.d;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    pg2 pg2Var = (pg2) obj;
                    if (pg2Var.g) {
                        B(y61Var, pg2Var, true);
                    } else {
                        C(y61Var.f[pg2Var.d], true);
                    }
                }
                this.d.clear();
            } else {
                z = true;
            }
        }
    }

    @Override // y61.a
    public pg2 a(y61 y61Var, boolean[] zArr) {
        return x(zArr, null);
    }

    @Override // y61.a
    public void b(y61.a aVar) {
        if (aVar instanceof d8) {
            d8 d8Var = (d8) aVar;
            this.a = null;
            this.e.clear();
            for (int i = 0; i < d8Var.e.c(); i++) {
                this.e.e(d8Var.e.d(i), d8Var.e.g(i), true);
            }
        }
    }

    @Override // y61.a
    public void c(pg2 pg2Var) {
        int i = pg2Var.e;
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
        this.e.k(pg2Var, f);
    }

    @Override // y61.a
    public void clear() {
        this.e.clear();
        this.a = null;
        this.b = 0.0f;
    }

    public d8 d(y61 y61Var, int i) {
        this.e.k(y61Var.o(i, "ep"), 1.0f);
        this.e.k(y61Var.o(i, "em"), -1.0f);
        return this;
    }

    d8 e(pg2 pg2Var, int i) {
        this.e.k(pg2Var, i);
        return this;
    }

    boolean f(y61 y61Var) {
        boolean z;
        pg2 g = g(y61Var);
        if (g == null) {
            z = true;
        } else {
            y(g);
            z = false;
        }
        if (this.e.c() == 0) {
            this.f = true;
        }
        return z;
    }

    pg2 g(y61 y61Var) {
        boolean v;
        boolean v2;
        int c = this.e.c();
        pg2 pg2Var = null;
        pg2 pg2Var2 = null;
        boolean z = false;
        boolean z2 = false;
        float f = 0.0f;
        float f2 = 0.0f;
        for (int i = 0; i < c; i++) {
            float g = this.e.g(i);
            pg2 d = this.e.d(i);
            if (d.j == pg2.a.UNRESTRICTED) {
                if (pg2Var == null) {
                    v2 = v(d, y61Var);
                } else if (f > g) {
                    v2 = v(d, y61Var);
                } else if (!z && v(d, y61Var)) {
                    f = g;
                    pg2Var = d;
                    z = true;
                }
                z = v2;
                f = g;
                pg2Var = d;
            } else if (pg2Var == null && g < 0.0f) {
                if (pg2Var2 == null) {
                    v = v(d, y61Var);
                } else if (f2 > g) {
                    v = v(d, y61Var);
                } else if (!z2 && v(d, y61Var)) {
                    f2 = g;
                    pg2Var2 = d;
                    z2 = true;
                }
                z2 = v;
                f2 = g;
                pg2Var2 = d;
            }
        }
        return pg2Var != null ? pg2Var : pg2Var2;
    }

    @Override // y61.a
    public pg2 getKey() {
        return this.a;
    }

    d8 h(pg2 pg2Var, pg2 pg2Var2, int i, float f, pg2 pg2Var3, pg2 pg2Var4, int i2) {
        if (pg2Var2 == pg2Var3) {
            this.e.k(pg2Var, 1.0f);
            this.e.k(pg2Var4, 1.0f);
            this.e.k(pg2Var2, -2.0f);
            return this;
        }
        if (f == 0.5f) {
            this.e.k(pg2Var, 1.0f);
            this.e.k(pg2Var2, -1.0f);
            this.e.k(pg2Var3, -1.0f);
            this.e.k(pg2Var4, 1.0f);
            if (i > 0 || i2 > 0) {
                this.b = (-i) + i2;
                return this;
            }
        } else {
            if (f <= 0.0f) {
                this.e.k(pg2Var, -1.0f);
                this.e.k(pg2Var2, 1.0f);
                this.b = i;
                return this;
            }
            if (f >= 1.0f) {
                this.e.k(pg2Var4, -1.0f);
                this.e.k(pg2Var3, 1.0f);
                this.b = -i2;
                return this;
            }
            float f2 = 1.0f - f;
            this.e.k(pg2Var, f2 * 1.0f);
            this.e.k(pg2Var2, f2 * (-1.0f));
            this.e.k(pg2Var3, (-1.0f) * f);
            this.e.k(pg2Var4, 1.0f * f);
            if (i > 0 || i2 > 0) {
                this.b = ((-i) * f2) + (i2 * f);
                return this;
            }
        }
        return this;
    }

    d8 i(pg2 pg2Var, int i) {
        this.a = pg2Var;
        float f = i;
        pg2Var.f = f;
        this.b = f;
        this.f = true;
        return this;
    }

    d8 j(pg2 pg2Var, pg2 pg2Var2, float f) {
        this.e.k(pg2Var, -1.0f);
        this.e.k(pg2Var2, f);
        return this;
    }

    public d8 k(pg2 pg2Var, pg2 pg2Var2, pg2 pg2Var3, pg2 pg2Var4, float f) {
        this.e.k(pg2Var, -1.0f);
        this.e.k(pg2Var2, 1.0f);
        this.e.k(pg2Var3, f);
        this.e.k(pg2Var4, -f);
        return this;
    }

    public d8 l(float f, float f2, float f3, pg2 pg2Var, pg2 pg2Var2, pg2 pg2Var3, pg2 pg2Var4) {
        this.b = 0.0f;
        if (f2 == 0.0f || f == f3) {
            this.e.k(pg2Var, 1.0f);
            this.e.k(pg2Var2, -1.0f);
            this.e.k(pg2Var4, 1.0f);
            this.e.k(pg2Var3, -1.0f);
            return this;
        }
        if (f == 0.0f) {
            this.e.k(pg2Var, 1.0f);
            this.e.k(pg2Var2, -1.0f);
            return this;
        }
        if (f3 == 0.0f) {
            this.e.k(pg2Var3, 1.0f);
            this.e.k(pg2Var4, -1.0f);
            return this;
        }
        float f4 = (f / f2) / (f3 / f2);
        this.e.k(pg2Var, 1.0f);
        this.e.k(pg2Var2, -1.0f);
        this.e.k(pg2Var4, f4);
        this.e.k(pg2Var3, -f4);
        return this;
    }

    public d8 m(pg2 pg2Var, int i) {
        if (i < 0) {
            this.b = i * (-1);
            this.e.k(pg2Var, 1.0f);
            return this;
        }
        this.b = i;
        this.e.k(pg2Var, -1.0f);
        return this;
    }

    public d8 n(pg2 pg2Var, pg2 pg2Var2, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = i;
        }
        if (z) {
            this.e.k(pg2Var, 1.0f);
            this.e.k(pg2Var2, -1.0f);
            return this;
        }
        this.e.k(pg2Var, -1.0f);
        this.e.k(pg2Var2, 1.0f);
        return this;
    }

    public d8 o(pg2 pg2Var, pg2 pg2Var2, pg2 pg2Var3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = i;
        }
        if (z) {
            this.e.k(pg2Var, 1.0f);
            this.e.k(pg2Var2, -1.0f);
            this.e.k(pg2Var3, -1.0f);
            return this;
        }
        this.e.k(pg2Var, -1.0f);
        this.e.k(pg2Var2, 1.0f);
        this.e.k(pg2Var3, 1.0f);
        return this;
    }

    public d8 p(pg2 pg2Var, pg2 pg2Var2, pg2 pg2Var3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = i;
        }
        if (z) {
            this.e.k(pg2Var, 1.0f);
            this.e.k(pg2Var2, -1.0f);
            this.e.k(pg2Var3, 1.0f);
            return this;
        }
        this.e.k(pg2Var, -1.0f);
        this.e.k(pg2Var2, 1.0f);
        this.e.k(pg2Var3, -1.0f);
        return this;
    }

    public d8 q(pg2 pg2Var, pg2 pg2Var2, pg2 pg2Var3, pg2 pg2Var4, float f) {
        this.e.k(pg2Var3, 0.5f);
        this.e.k(pg2Var4, 0.5f);
        this.e.k(pg2Var, -0.5f);
        this.e.k(pg2Var2, -0.5f);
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
        pg2 pg2Var = this.a;
        if (pg2Var != null) {
            return pg2Var.j == pg2.a.UNRESTRICTED || this.b >= 0.0f;
        }
        return false;
    }

    boolean t(pg2 pg2Var) {
        return this.e.b(pg2Var);
    }

    public String toString() {
        return A();
    }

    public boolean u() {
        return this.a == null && this.b == 0.0f && this.e.c() == 0;
    }

    public pg2 w(pg2 pg2Var) {
        return x(null, pg2Var);
    }

    void y(pg2 pg2Var) {
        pg2 pg2Var2 = this.a;
        if (pg2Var2 != null) {
            this.e.k(pg2Var2, -1.0f);
            this.a = null;
        }
        float h = this.e.h(pg2Var, true) * (-1.0f);
        this.a = pg2Var;
        if (h == 1.0f) {
            return;
        }
        this.b /= h;
        this.e.j(h);
    }

    public void z() {
        this.a = null;
        this.e.clear();
        this.b = 0.0f;
        this.f = false;
    }

    public d8(ai aiVar) {
        this.e = new b8(this, aiVar);
    }
}
