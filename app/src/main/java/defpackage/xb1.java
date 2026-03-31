package defpackage;

import defpackage.o60;
import defpackage.xr2;
import java.util.Arrays;
import java.util.HashMap;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class xb1 {
    public static boolean r = false;
    public static boolean s = true;
    public static boolean t = true;
    public static boolean u = true;
    public static boolean v = false;
    private static int w = 1000;
    public static long x;
    public static long y;
    private a d;
    a8[] g;
    final qi n;
    private a q;
    public boolean a = false;
    int b = 0;
    private HashMap c = null;
    private int e = 32;
    private int f = 32;
    public boolean h = false;
    public boolean i = false;
    private boolean[] j = new boolean[32];
    int k = 1;
    int l = 0;
    private int m = 32;
    private xr2[] o = new xr2[w];
    private int p = 0;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    interface a {
        xr2 a(xb1 xb1Var, boolean[] zArr);

        void b(a aVar);

        void c(xr2 xr2Var);

        void clear();

        xr2 getKey();

        boolean isEmpty();
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b extends a8 {
        public b(qi qiVar) {
            this.e = new yr2(this, qiVar);
        }
    }

    public xb1() {
        this.g = null;
        this.g = new a8[32];
        C();
        qi qiVar = new qi();
        this.n = qiVar;
        this.d = new f62(qiVar);
        if (v) {
            this.q = new b(qiVar);
        } else {
            this.q = new a8(qiVar);
        }
    }

    private final int B(a aVar, boolean z) {
        for (int i = 0; i < this.k; i++) {
            this.j[i] = false;
        }
        boolean z2 = false;
        int i2 = 0;
        while (!z2) {
            i2++;
            if (i2 < this.k * 2) {
                if (aVar.getKey() != null) {
                    this.j[aVar.getKey().o] = true;
                }
                xr2 a2 = aVar.a(this, this.j);
                if (a2 != null) {
                    boolean[] zArr = this.j;
                    int i3 = a2.o;
                    if (!zArr[i3]) {
                        zArr[i3] = true;
                    }
                }
                if (a2 != null) {
                    float f = Float.MAX_VALUE;
                    int i4 = -1;
                    for (int i5 = 0; i5 < this.l; i5++) {
                        a8 a8Var = this.g[i5];
                        if (a8Var.a.v != xr2.a.UNRESTRICTED && !a8Var.f && a8Var.t(a2)) {
                            float a3 = a8Var.e.a(a2);
                            if (a3 < 0.0f) {
                                float f2 = (-a8Var.b) / a3;
                                if (f2 < f) {
                                    i4 = i5;
                                    f = f2;
                                }
                            }
                        }
                    }
                    if (i4 > -1) {
                        a8 a8Var2 = this.g[i4];
                        a8Var2.a.p = -1;
                        a8Var2.x(a2);
                        xr2 xr2Var = a8Var2.a;
                        xr2Var.p = i4;
                        xr2Var.l(this, a8Var2);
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
        if (v) {
            while (i < this.l) {
                a8 a8Var = this.g[i];
                if (a8Var != null) {
                    this.n.a.a(a8Var);
                }
                this.g[i] = null;
                i++;
            }
            return;
        }
        while (i < this.l) {
            a8 a8Var2 = this.g[i];
            if (a8Var2 != null) {
                this.n.b.a(a8Var2);
            }
            this.g[i] = null;
            i++;
        }
    }

    private xr2 a(xr2.a aVar, String str) {
        xr2 xr2Var = (xr2) this.n.c.b();
        if (xr2Var == null) {
            xr2Var = new xr2(aVar, str);
            xr2Var.k(aVar, str);
        } else {
            xr2Var.i();
            xr2Var.k(aVar, str);
        }
        int i = this.p;
        int i2 = w;
        if (i >= i2) {
            int i3 = i2 * 2;
            w = i3;
            this.o = (xr2[]) Arrays.copyOf(this.o, i3);
        }
        xr2[] xr2VarArr = this.o;
        int i4 = this.p;
        this.p = i4 + 1;
        xr2VarArr[i4] = xr2Var;
        return xr2Var;
    }

    private final void l(a8 a8Var) {
        int i;
        if (t && a8Var.f) {
            a8Var.a.j(this, a8Var.b);
        } else {
            a8[] a8VarArr = this.g;
            int i2 = this.l;
            a8VarArr[i2] = a8Var;
            xr2 xr2Var = a8Var.a;
            xr2Var.p = i2;
            this.l = i2 + 1;
            xr2Var.l(this, a8Var);
        }
        if (t && this.a) {
            int i3 = 0;
            while (i3 < this.l) {
                if (this.g[i3] == null) {
                    System.out.println("WTF");
                }
                a8 a8Var2 = this.g[i3];
                if (a8Var2 != null && a8Var2.f) {
                    a8Var2.a.j(this, a8Var2.b);
                    if (v) {
                        this.n.a.a(a8Var2);
                    } else {
                        this.n.b.a(a8Var2);
                    }
                    this.g[i3] = null;
                    int i4 = i3 + 1;
                    int i5 = i4;
                    while (true) {
                        i = this.l;
                        if (i4 >= i) {
                            break;
                        }
                        a8[] a8VarArr2 = this.g;
                        int i6 = i4 - 1;
                        a8 a8Var3 = a8VarArr2[i4];
                        a8VarArr2[i6] = a8Var3;
                        xr2 xr2Var2 = a8Var3.a;
                        if (xr2Var2.p == i4) {
                            xr2Var2.p = i6;
                        }
                        i5 = i4;
                        i4++;
                    }
                    if (i5 < i) {
                        this.g[i5] = null;
                    }
                    this.l = i - 1;
                    i3--;
                }
                i3++;
            }
            this.a = false;
        }
    }

    private void n() {
        for (int i = 0; i < this.l; i++) {
            a8 a8Var = this.g[i];
            a8Var.a.r = a8Var.b;
        }
    }

    public static a8 s(xb1 xb1Var, xr2 xr2Var, xr2 xr2Var2, float f) {
        return xb1Var.r().j(xr2Var, xr2Var2, f);
    }

    private int u(a aVar) {
        float f;
        float f2;
        for (int i = 0; i < this.l; i++) {
            a8 a8Var = this.g[i];
            if (a8Var.a.v != xr2.a.UNRESTRICTED) {
                float f3 = 0.0f;
                if (a8Var.b < 0.0f) {
                    boolean z = false;
                    int i2 = 0;
                    while (!z) {
                        i2++;
                        float f4 = Float.MAX_VALUE;
                        int i3 = 0;
                        int i4 = -1;
                        int i5 = -1;
                        int i6 = 0;
                        while (true) {
                            if (i3 >= this.l) {
                                break;
                            }
                            a8 a8Var2 = this.g[i3];
                            if (a8Var2.a.v != xr2.a.UNRESTRICTED && !a8Var2.f && a8Var2.b < f3) {
                                if (u) {
                                    int c = a8Var2.e.c();
                                    int i7 = 0;
                                    while (i7 < c) {
                                        xr2 d = a8Var2.e.d(i7);
                                        float a2 = a8Var2.e.a(d);
                                        if (a2 <= f3) {
                                            f2 = f3;
                                        } else {
                                            f2 = f3;
                                            for (int i8 = 0; i8 < 9; i8++) {
                                                float f5 = d.t[i8] / a2;
                                                if ((f5 < f4 && i8 == i6) || i8 > i6) {
                                                    i6 = i8;
                                                    i5 = d.o;
                                                    i4 = i3;
                                                    f4 = f5;
                                                }
                                            }
                                        }
                                        i7++;
                                        f3 = f2;
                                    }
                                } else {
                                    f = f3;
                                    for (int i9 = 1; i9 < this.k; i9++) {
                                        xr2 xr2Var = this.n.d[i9];
                                        float a3 = a8Var2.e.a(xr2Var);
                                        if (a3 > f) {
                                            for (int i10 = 0; i10 < 9; i10++) {
                                                float f6 = xr2Var.t[i10] / a3;
                                                if ((f6 < f4 && i10 == i6) || i10 > i6) {
                                                    i6 = i10;
                                                    i4 = i3;
                                                    i5 = i9;
                                                    f4 = f6;
                                                }
                                            }
                                        }
                                    }
                                    i3++;
                                    f3 = f;
                                }
                            }
                            f = f3;
                            i3++;
                            f3 = f;
                        }
                        float f7 = f3;
                        if (i4 != -1) {
                            a8 a8Var3 = this.g[i4];
                            a8Var3.a.p = -1;
                            a8Var3.x(this.n.d[i5]);
                            xr2 xr2Var2 = a8Var3.a;
                            xr2Var2.p = i4;
                            xr2Var2.l(this, a8Var3);
                        } else {
                            z = true;
                        }
                        if (i2 > this.k / 2) {
                            z = true;
                        }
                        f3 = f7;
                    }
                    return i2;
                }
            }
        }
        return 0;
    }

    public static ol1 w() {
        return null;
    }

    private void y() {
        int i = this.e * 2;
        this.e = i;
        this.g = (a8[]) Arrays.copyOf(this.g, i);
        qi qiVar = this.n;
        qiVar.d = (xr2[]) Arrays.copyOf(qiVar.d, this.e);
        int i2 = this.e;
        this.j = new boolean[i2];
        this.f = i2;
        this.m = i2;
    }

    void A(a aVar) {
        u(aVar);
        B(aVar, false);
        n();
    }

    public void D() {
        qi qiVar;
        int i = 0;
        while (true) {
            qiVar = this.n;
            xr2[] xr2VarArr = qiVar.d;
            if (i >= xr2VarArr.length) {
                break;
            }
            xr2 xr2Var = xr2VarArr[i];
            if (xr2Var != null) {
                xr2Var.i();
            }
            i++;
        }
        qiVar.c.c(this.o, this.p);
        this.p = 0;
        Arrays.fill(this.n.d, (Object) null);
        HashMap hashMap = this.c;
        if (hashMap != null) {
            hashMap.clear();
        }
        this.b = 0;
        this.d.clear();
        this.k = 1;
        for (int i2 = 0; i2 < this.l; i2++) {
            a8 a8Var = this.g[i2];
            if (a8Var != null) {
                a8Var.c = false;
            }
        }
        C();
        this.l = 0;
        if (v) {
            this.q = new b(this.n);
        } else {
            this.q = new a8(this.n);
        }
    }

    public void b(v60 v60Var, v60 v60Var2, float f, int i) {
        o60.b bVar = o60.b.LEFT;
        xr2 q = q(v60Var.p(bVar));
        o60.b bVar2 = o60.b.TOP;
        xr2 q2 = q(v60Var.p(bVar2));
        o60.b bVar3 = o60.b.RIGHT;
        xr2 q3 = q(v60Var.p(bVar3));
        o60.b bVar4 = o60.b.BOTTOM;
        xr2 q4 = q(v60Var.p(bVar4));
        xr2 q5 = q(v60Var2.p(bVar));
        xr2 q6 = q(v60Var2.p(bVar2));
        xr2 q7 = q(v60Var2.p(bVar3));
        xr2 q8 = q(v60Var2.p(bVar4));
        a8 r2 = r();
        double d = f;
        double d2 = i;
        r2.q(q2, q4, q6, q8, (float) (Math.sin(d) * d2));
        d(r2);
        a8 r3 = r();
        r3.q(q, q3, q5, q7, (float) (Math.cos(d) * d2));
        d(r3);
    }

    public void c(xr2 xr2Var, xr2 xr2Var2, int i, float f, xr2 xr2Var3, xr2 xr2Var4, int i2, int i3) {
        a8 r2 = r();
        r2.h(xr2Var, xr2Var2, i, f, xr2Var3, xr2Var4, i2);
        if (i3 != 8) {
            r2.d(this, i3);
        }
        d(r2);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(defpackage.a8 r6) {
        /*
            r5 = this;
            if (r6 != 0) goto L4
            goto L8a
        L4:
            int r0 = r5.l
            r1 = 1
            int r0 = r0 + r1
            int r2 = r5.m
            if (r0 >= r2) goto L13
            int r0 = r5.k
            int r0 = r0 + r1
            int r2 = r5.f
            if (r0 < r2) goto L16
        L13:
            r5.y()
        L16:
            boolean r0 = r6.f
            r2 = 0
            if (r0 != 0) goto L85
            r6.D(r5)
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto L25
            goto L8a
        L25:
            r6.r()
            boolean r0 = r6.f(r5)
            if (r0 == 0) goto L7c
            xr2 r0 = r5.p()
            r6.a = r0
            int r3 = r5.l
            r5.l(r6)
            int r4 = r5.l
            int r3 = r3 + r1
            if (r4 != r3) goto L7c
            xb1$a r2 = r5.q
            r2.b(r6)
            xb1$a r2 = r5.q
            r5.B(r2, r1)
            int r2 = r0.p
            r3 = -1
            if (r2 != r3) goto L7d
            xr2 r2 = r6.a
            if (r2 != r0) goto L5a
            xr2 r0 = r6.v(r0)
            if (r0 == 0) goto L5a
            r6.x(r0)
        L5a:
            boolean r0 = r6.f
            if (r0 != 0) goto L63
            xr2 r0 = r6.a
            r0.l(r5, r6)
        L63:
            boolean r0 = defpackage.xb1.v
            if (r0 == 0) goto L6f
            qi r0 = r5.n
            p32 r0 = r0.a
            r0.a(r6)
            goto L76
        L6f:
            qi r0 = r5.n
            p32 r0 = r0.b
            r0.a(r6)
        L76:
            int r0 = r5.l
            int r0 = r0 - r1
            r5.l = r0
            goto L7d
        L7c:
            r1 = r2
        L7d:
            boolean r0 = r6.s()
            if (r0 != 0) goto L84
            goto L8a
        L84:
            r2 = r1
        L85:
            if (r2 != 0) goto L8a
            r5.l(r6)
        L8a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xb1.d(a8):void");
    }

    public a8 e(xr2 xr2Var, xr2 xr2Var2, int i, int i2) {
        if (s && i2 == 8 && xr2Var2.s && xr2Var.p == -1) {
            xr2Var.j(this, xr2Var2.r + i);
            return null;
        }
        a8 r2 = r();
        r2.n(xr2Var, xr2Var2, i);
        if (i2 != 8) {
            r2.d(this, i2);
        }
        d(r2);
        return r2;
    }

    public void f(xr2 xr2Var, int i) {
        if (s && xr2Var.p == -1) {
            float f = i;
            xr2Var.j(this, f);
            for (int i2 = 0; i2 < this.b + 1; i2++) {
                xr2 xr2Var2 = this.n.d[i2];
                if (xr2Var2 != null && xr2Var2.z && xr2Var2.A == xr2Var.o) {
                    xr2Var2.j(this, xr2Var2.B + f);
                }
            }
            return;
        }
        int i3 = xr2Var.p;
        if (i3 == -1) {
            a8 r2 = r();
            r2.i(xr2Var, i);
            d(r2);
            return;
        }
        a8 a8Var = this.g[i3];
        if (a8Var.f) {
            a8Var.b = i;
            return;
        }
        if (a8Var.e.c() == 0) {
            a8Var.f = true;
            a8Var.b = i;
        } else {
            a8 r3 = r();
            r3.m(xr2Var, i);
            d(r3);
        }
    }

    public void g(xr2 xr2Var, xr2 xr2Var2, int i, boolean z) {
        a8 r2 = r();
        xr2 t2 = t();
        t2.q = 0;
        r2.o(xr2Var, xr2Var2, t2, i);
        d(r2);
    }

    public void h(xr2 xr2Var, xr2 xr2Var2, int i, int i2) {
        a8 r2 = r();
        xr2 t2 = t();
        t2.q = 0;
        r2.o(xr2Var, xr2Var2, t2, i);
        if (i2 != 8) {
            m(r2, (int) (r2.e.a(t2) * (-1.0f)), i2);
        }
        d(r2);
    }

    public void i(xr2 xr2Var, xr2 xr2Var2, int i, boolean z) {
        a8 r2 = r();
        xr2 t2 = t();
        t2.q = 0;
        r2.p(xr2Var, xr2Var2, t2, i);
        d(r2);
    }

    public void j(xr2 xr2Var, xr2 xr2Var2, int i, int i2) {
        a8 r2 = r();
        xr2 t2 = t();
        t2.q = 0;
        r2.p(xr2Var, xr2Var2, t2, i);
        if (i2 != 8) {
            m(r2, (int) (r2.e.a(t2) * (-1.0f)), i2);
        }
        d(r2);
    }

    public void k(xr2 xr2Var, xr2 xr2Var2, xr2 xr2Var3, xr2 xr2Var4, float f, int i) {
        a8 r2 = r();
        r2.k(xr2Var, xr2Var2, xr2Var3, xr2Var4, f);
        if (i != 8) {
            r2.d(this, i);
        }
        d(r2);
    }

    void m(a8 a8Var, int i, int i2) {
        a8Var.e(o(i2, null), i);
    }

    public xr2 o(int i, String str) {
        if (this.k + 1 >= this.f) {
            y();
        }
        xr2 a2 = a(xr2.a.ERROR, str);
        int i2 = this.b + 1;
        this.b = i2;
        this.k++;
        a2.o = i2;
        a2.q = i;
        this.n.d[i2] = a2;
        this.d.c(a2);
        return a2;
    }

    public xr2 p() {
        if (this.k + 1 >= this.f) {
            y();
        }
        xr2 a2 = a(xr2.a.SLACK, null);
        int i = this.b + 1;
        this.b = i;
        this.k++;
        a2.o = i;
        this.n.d[i] = a2;
        return a2;
    }

    public xr2 q(Object obj) {
        xr2 xr2Var = null;
        if (obj == null) {
            return null;
        }
        if (this.k + 1 >= this.f) {
            y();
        }
        if (obj instanceof o60) {
            o60 o60Var = (o60) obj;
            xr2Var = o60Var.i();
            if (xr2Var == null) {
                o60Var.s(this.n);
                xr2Var = o60Var.i();
            }
            int i = xr2Var.o;
            if (i != -1 && i <= this.b && this.n.d[i] != null) {
                return xr2Var;
            }
            if (i != -1) {
                xr2Var.i();
            }
            int i2 = this.b + 1;
            this.b = i2;
            this.k++;
            xr2Var.o = i2;
            xr2Var.v = xr2.a.UNRESTRICTED;
            this.n.d[i2] = xr2Var;
        }
        return xr2Var;
    }

    public a8 r() {
        a8 a8Var;
        if (v) {
            a8Var = (a8) this.n.a.b();
            if (a8Var == null) {
                a8Var = new b(this.n);
                y++;
            } else {
                a8Var.y();
            }
        } else {
            a8Var = (a8) this.n.b.b();
            if (a8Var == null) {
                a8Var = new a8(this.n);
                x++;
            } else {
                a8Var.y();
            }
        }
        xr2.f();
        return a8Var;
    }

    public xr2 t() {
        if (this.k + 1 >= this.f) {
            y();
        }
        xr2 a2 = a(xr2.a.SLACK, null);
        int i = this.b + 1;
        this.b = i;
        this.k++;
        a2.o = i;
        this.n.d[i] = a2;
        return a2;
    }

    public qi v() {
        return this.n;
    }

    public int x(Object obj) {
        xr2 i = ((o60) obj).i();
        if (i != null) {
            return (int) (i.r + 0.5f);
        }
        return 0;
    }

    public void z() {
        if (this.d.isEmpty()) {
            n();
            return;
        }
        if (!this.h && !this.i) {
            A(this.d);
            return;
        }
        for (int i = 0; i < this.l; i++) {
            if (!this.g[i].f) {
                A(this.d);
                return;
            }
        }
        n();
    }
}
