package defpackage;

import defpackage.h50;
import defpackage.pg2;
import java.util.Arrays;
import java.util.HashMap;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class y61 {
    private static int q = 1000;
    public static boolean r = true;
    public static long s;
    public static long t;
    private a c;
    d8[] f;
    final ai m;
    private a p;
    int a = 0;
    private HashMap b = null;
    private int d = 32;
    private int e = 32;
    public boolean g = false;
    public boolean h = false;
    private boolean[] i = new boolean[32];
    int j = 1;
    int k = 0;
    private int l = 32;
    private pg2[] n = new pg2[q];
    private int o = 0;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    interface a {
        pg2 a(y61 y61Var, boolean[] zArr);

        void b(a aVar);

        void c(pg2 pg2Var);

        void clear();

        pg2 getKey();
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b extends d8 {
        public b(ai aiVar) {
            this.e = new qg2(this, aiVar);
        }
    }

    public y61() {
        this.f = null;
        this.f = new d8[32];
        C();
        ai aiVar = new ai();
        this.m = aiVar;
        this.c = new bx1(aiVar);
        if (r) {
            this.p = new b(aiVar);
        } else {
            this.p = new d8(aiVar);
        }
    }

    private final int B(a aVar, boolean z) {
        for (int i = 0; i < this.j; i++) {
            this.i[i] = false;
        }
        boolean z2 = false;
        int i2 = 0;
        while (!z2) {
            i2++;
            if (i2 < this.j * 2) {
                if (aVar.getKey() != null) {
                    this.i[aVar.getKey().c] = true;
                }
                pg2 a2 = aVar.a(this, this.i);
                if (a2 != null) {
                    boolean[] zArr = this.i;
                    int i3 = a2.c;
                    if (!zArr[i3]) {
                        zArr[i3] = true;
                    }
                }
                if (a2 != null) {
                    float f = Float.MAX_VALUE;
                    int i4 = -1;
                    for (int i5 = 0; i5 < this.k; i5++) {
                        d8 d8Var = this.f[i5];
                        if (d8Var.a.j != pg2.a.UNRESTRICTED && !d8Var.f && d8Var.t(a2)) {
                            float a3 = d8Var.e.a(a2);
                            if (a3 < 0.0f) {
                                float f2 = (-d8Var.b) / a3;
                                if (f2 < f) {
                                    i4 = i5;
                                    f = f2;
                                }
                            }
                        }
                    }
                    if (i4 > -1) {
                        d8 d8Var2 = this.f[i4];
                        d8Var2.a.d = -1;
                        d8Var2.y(a2);
                        pg2 pg2Var = d8Var2.a;
                        pg2Var.d = i4;
                        pg2Var.g(d8Var2);
                    }
                } else {
                    z2 = true;
                }
            }
            return i2;
        }
        return i2;
    }

    private void C() {
        int i = 0;
        if (r) {
            while (true) {
                d8[] d8VarArr = this.f;
                if (i >= d8VarArr.length) {
                    return;
                }
                d8 d8Var = d8VarArr[i];
                if (d8Var != null) {
                    this.m.a.a(d8Var);
                }
                this.f[i] = null;
                i++;
            }
        } else {
            while (true) {
                d8[] d8VarArr2 = this.f;
                if (i >= d8VarArr2.length) {
                    return;
                }
                d8 d8Var2 = d8VarArr2[i];
                if (d8Var2 != null) {
                    this.m.b.a(d8Var2);
                }
                this.f[i] = null;
                i++;
            }
        }
    }

    private pg2 a(pg2.a aVar, String str) {
        pg2 pg2Var = (pg2) this.m.c.b();
        if (pg2Var == null) {
            pg2Var = new pg2(aVar, str);
            pg2Var.f(aVar, str);
        } else {
            pg2Var.d();
            pg2Var.f(aVar, str);
        }
        int i = this.o;
        int i2 = q;
        if (i >= i2) {
            int i3 = i2 * 2;
            q = i3;
            this.n = (pg2[]) Arrays.copyOf(this.n, i3);
        }
        pg2[] pg2VarArr = this.n;
        int i4 = this.o;
        this.o = i4 + 1;
        pg2VarArr[i4] = pg2Var;
        return pg2Var;
    }

    private final void l(d8 d8Var) {
        if (r) {
            d8 d8Var2 = this.f[this.k];
            if (d8Var2 != null) {
                this.m.a.a(d8Var2);
            }
        } else {
            d8 d8Var3 = this.f[this.k];
            if (d8Var3 != null) {
                this.m.b.a(d8Var3);
            }
        }
        d8[] d8VarArr = this.f;
        int i = this.k;
        d8VarArr[i] = d8Var;
        pg2 pg2Var = d8Var.a;
        pg2Var.d = i;
        this.k = i + 1;
        pg2Var.g(d8Var);
    }

    private void n() {
        for (int i = 0; i < this.k; i++) {
            d8 d8Var = this.f[i];
            d8Var.a.f = d8Var.b;
        }
    }

    public static d8 s(y61 y61Var, pg2 pg2Var, pg2 pg2Var2, float f) {
        return y61Var.r().j(pg2Var, pg2Var2, f);
    }

    private int u(a aVar) {
        for (int i = 0; i < this.k; i++) {
            d8 d8Var = this.f[i];
            if (d8Var.a.j != pg2.a.UNRESTRICTED && d8Var.b < 0.0f) {
                boolean z = false;
                int i2 = 0;
                while (!z) {
                    i2++;
                    float f = Float.MAX_VALUE;
                    int i3 = 0;
                    int i4 = -1;
                    int i5 = -1;
                    int i6 = 0;
                    while (true) {
                        if (i3 >= this.k) {
                            break;
                        }
                        d8 d8Var2 = this.f[i3];
                        if (d8Var2.a.j != pg2.a.UNRESTRICTED && !d8Var2.f && d8Var2.b < 0.0f) {
                            for (int i7 = 1; i7 < this.j; i7++) {
                                pg2 pg2Var = this.m.d[i7];
                                float a2 = d8Var2.e.a(pg2Var);
                                if (a2 > 0.0f) {
                                    for (int i8 = 0; i8 < 9; i8++) {
                                        float f2 = pg2Var.h[i8] / a2;
                                        if ((f2 < f && i8 == i6) || i8 > i6) {
                                            f = f2;
                                            i4 = i3;
                                            i5 = i7;
                                            i6 = i8;
                                        }
                                    }
                                }
                            }
                        }
                        i3++;
                    }
                    if (i4 != -1) {
                        d8 d8Var3 = this.f[i4];
                        d8Var3.a.d = -1;
                        d8Var3.y(this.m.d[i5]);
                        pg2 pg2Var2 = d8Var3.a;
                        pg2Var2.d = i4;
                        pg2Var2.g(d8Var3);
                    } else {
                        z = true;
                    }
                    if (i2 > this.j / 2) {
                        z = true;
                    }
                }
                return i2;
            }
        }
        return 0;
    }

    public static qf1 w() {
        return null;
    }

    private void y() {
        int i = this.d * 2;
        this.d = i;
        this.f = (d8[]) Arrays.copyOf(this.f, i);
        ai aiVar = this.m;
        aiVar.d = (pg2[]) Arrays.copyOf(aiVar.d, this.d);
        int i2 = this.d;
        this.i = new boolean[i2];
        this.e = i2;
        this.l = i2;
    }

    void A(a aVar) {
        u(aVar);
        B(aVar, false);
        n();
    }

    public void D() {
        ai aiVar;
        int i = 0;
        while (true) {
            aiVar = this.m;
            pg2[] pg2VarArr = aiVar.d;
            if (i >= pg2VarArr.length) {
                break;
            }
            pg2 pg2Var = pg2VarArr[i];
            if (pg2Var != null) {
                pg2Var.d();
            }
            i++;
        }
        aiVar.c.c(this.n, this.o);
        this.o = 0;
        Arrays.fill(this.m.d, (Object) null);
        HashMap hashMap = this.b;
        if (hashMap != null) {
            hashMap.clear();
        }
        this.a = 0;
        this.c.clear();
        this.j = 1;
        for (int i2 = 0; i2 < this.k; i2++) {
            this.f[i2].c = false;
        }
        C();
        this.k = 0;
        if (r) {
            this.p = new b(this.m);
        } else {
            this.p = new d8(this.m);
        }
    }

    public void b(o50 o50Var, o50 o50Var2, float f, int i) {
        h50.b bVar = h50.b.LEFT;
        pg2 q2 = q(o50Var.n(bVar));
        h50.b bVar2 = h50.b.TOP;
        pg2 q3 = q(o50Var.n(bVar2));
        h50.b bVar3 = h50.b.RIGHT;
        pg2 q4 = q(o50Var.n(bVar3));
        h50.b bVar4 = h50.b.BOTTOM;
        pg2 q5 = q(o50Var.n(bVar4));
        pg2 q6 = q(o50Var2.n(bVar));
        pg2 q7 = q(o50Var2.n(bVar2));
        pg2 q8 = q(o50Var2.n(bVar3));
        pg2 q9 = q(o50Var2.n(bVar4));
        d8 r2 = r();
        double d = f;
        double d2 = i;
        r2.q(q3, q5, q7, q9, (float) (Math.sin(d) * d2));
        d(r2);
        d8 r3 = r();
        r3.q(q2, q4, q6, q8, (float) (Math.cos(d) * d2));
        d(r3);
    }

    public void c(pg2 pg2Var, pg2 pg2Var2, int i, float f, pg2 pg2Var3, pg2 pg2Var4, int i2, int i3) {
        d8 r2 = r();
        r2.h(pg2Var, pg2Var2, i, f, pg2Var3, pg2Var4, i2);
        if (i3 != 8) {
            r2.d(this, i3);
        }
        d(r2);
    }

    public void d(d8 d8Var) {
        pg2 w;
        if (d8Var == null) {
            return;
        }
        boolean z = true;
        if (this.k + 1 >= this.l || this.j + 1 >= this.e) {
            y();
        }
        boolean z2 = false;
        if (!d8Var.f) {
            d8Var.D(this);
            if (d8Var.u()) {
                return;
            }
            d8Var.r();
            if (d8Var.f(this)) {
                pg2 p = p();
                d8Var.a = p;
                l(d8Var);
                this.p.b(d8Var);
                B(this.p, true);
                if (p.d == -1) {
                    if (d8Var.a == p && (w = d8Var.w(p)) != null) {
                        d8Var.y(w);
                    }
                    if (!d8Var.f) {
                        d8Var.a.g(d8Var);
                    }
                    this.k--;
                }
            } else {
                z = false;
            }
            if (!d8Var.s()) {
                return;
            } else {
                z2 = z;
            }
        }
        if (z2) {
            return;
        }
        l(d8Var);
    }

    public d8 e(pg2 pg2Var, pg2 pg2Var2, int i, int i2) {
        if (i2 == 8 && pg2Var2.g && pg2Var.d == -1) {
            pg2Var.e(this, pg2Var2.f + i);
            return null;
        }
        d8 r2 = r();
        r2.n(pg2Var, pg2Var2, i);
        if (i2 != 8) {
            r2.d(this, i2);
        }
        d(r2);
        return r2;
    }

    public void f(pg2 pg2Var, int i) {
        int i2 = pg2Var.d;
        if (i2 == -1) {
            pg2Var.e(this, i);
            return;
        }
        if (i2 == -1) {
            d8 r2 = r();
            r2.i(pg2Var, i);
            d(r2);
            return;
        }
        d8 d8Var = this.f[i2];
        if (d8Var.f) {
            d8Var.b = i;
            return;
        }
        if (d8Var.e.c() == 0) {
            d8Var.f = true;
            d8Var.b = i;
        } else {
            d8 r3 = r();
            r3.m(pg2Var, i);
            d(r3);
        }
    }

    public void g(pg2 pg2Var, pg2 pg2Var2, int i, boolean z) {
        d8 r2 = r();
        pg2 t2 = t();
        t2.e = 0;
        r2.o(pg2Var, pg2Var2, t2, i);
        d(r2);
    }

    public void h(pg2 pg2Var, pg2 pg2Var2, int i, int i2) {
        d8 r2 = r();
        pg2 t2 = t();
        t2.e = 0;
        r2.o(pg2Var, pg2Var2, t2, i);
        if (i2 != 8) {
            m(r2, (int) (r2.e.a(t2) * (-1.0f)), i2);
        }
        d(r2);
    }

    public void i(pg2 pg2Var, pg2 pg2Var2, int i, boolean z) {
        d8 r2 = r();
        pg2 t2 = t();
        t2.e = 0;
        r2.p(pg2Var, pg2Var2, t2, i);
        d(r2);
    }

    public void j(pg2 pg2Var, pg2 pg2Var2, int i, int i2) {
        d8 r2 = r();
        pg2 t2 = t();
        t2.e = 0;
        r2.p(pg2Var, pg2Var2, t2, i);
        if (i2 != 8) {
            m(r2, (int) (r2.e.a(t2) * (-1.0f)), i2);
        }
        d(r2);
    }

    public void k(pg2 pg2Var, pg2 pg2Var2, pg2 pg2Var3, pg2 pg2Var4, float f, int i) {
        d8 r2 = r();
        r2.k(pg2Var, pg2Var2, pg2Var3, pg2Var4, f);
        if (i != 8) {
            r2.d(this, i);
        }
        d(r2);
    }

    void m(d8 d8Var, int i, int i2) {
        d8Var.e(o(i2, null), i);
    }

    public pg2 o(int i, String str) {
        if (this.j + 1 >= this.e) {
            y();
        }
        pg2 a2 = a(pg2.a.ERROR, str);
        int i2 = this.a + 1;
        this.a = i2;
        this.j++;
        a2.c = i2;
        a2.e = i;
        this.m.d[i2] = a2;
        this.c.c(a2);
        return a2;
    }

    public pg2 p() {
        if (this.j + 1 >= this.e) {
            y();
        }
        pg2 a2 = a(pg2.a.SLACK, null);
        int i = this.a + 1;
        this.a = i;
        this.j++;
        a2.c = i;
        this.m.d[i] = a2;
        return a2;
    }

    public pg2 q(Object obj) {
        pg2 pg2Var = null;
        if (obj == null) {
            return null;
        }
        if (this.j + 1 >= this.e) {
            y();
        }
        if (obj instanceof h50) {
            h50 h50Var = (h50) obj;
            pg2Var = h50Var.f();
            if (pg2Var == null) {
                h50Var.m(this.m);
                pg2Var = h50Var.f();
            }
            int i = pg2Var.c;
            if (i != -1 && i <= this.a && this.m.d[i] != null) {
                return pg2Var;
            }
            if (i != -1) {
                pg2Var.d();
            }
            int i2 = this.a + 1;
            this.a = i2;
            this.j++;
            pg2Var.c = i2;
            pg2Var.j = pg2.a.UNRESTRICTED;
            this.m.d[i2] = pg2Var;
        }
        return pg2Var;
    }

    public d8 r() {
        d8 d8Var;
        if (r) {
            d8Var = (d8) this.m.a.b();
            if (d8Var == null) {
                d8Var = new b(this.m);
                t++;
            } else {
                d8Var.z();
            }
        } else {
            d8Var = (d8) this.m.b.b();
            if (d8Var == null) {
                d8Var = new d8(this.m);
                s++;
            } else {
                d8Var.z();
            }
        }
        pg2.b();
        return d8Var;
    }

    public pg2 t() {
        if (this.j + 1 >= this.e) {
            y();
        }
        pg2 a2 = a(pg2.a.SLACK, null);
        int i = this.a + 1;
        this.a = i;
        this.j++;
        a2.c = i;
        this.m.d[i] = a2;
        return a2;
    }

    public ai v() {
        return this.m;
    }

    public int x(Object obj) {
        pg2 f = ((h50) obj).f();
        if (f != null) {
            return (int) (f.f + 0.5f);
        }
        return 0;
    }

    public void z() {
        if (!this.g && !this.h) {
            A(this.c);
            return;
        }
        for (int i = 0; i < this.k; i++) {
            if (!this.f[i].f) {
                A(this.c);
                return;
            }
        }
        n();
    }
}
