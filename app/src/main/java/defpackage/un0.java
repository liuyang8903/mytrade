package defpackage;

import defpackage.o50;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class un0 extends nz2 {
    private o50[] s1;
    private int V0 = -1;
    private int W0 = -1;
    private int X0 = -1;
    private int Y0 = -1;
    private int Z0 = -1;
    private int a1 = -1;
    private float b1 = 0.5f;
    private float c1 = 0.5f;
    private float d1 = 0.5f;
    private float e1 = 0.5f;
    private float f1 = 0.5f;
    private float g1 = 0.5f;
    private int h1 = 0;
    private int i1 = 0;
    private int j1 = 2;
    private int k1 = 2;
    private int l1 = 0;
    private int m1 = -1;
    private int n1 = 0;
    private ArrayList o1 = new ArrayList();
    private o50[] p1 = null;
    private o50[] q1 = null;
    private int[] r1 = null;
    private int t1 = 0;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private class a {
        private int a;
        private h50 d;
        private h50 e;
        private h50 f;
        private h50 g;
        private int h;
        private int i;
        private int j;
        private int k;
        private int q;
        private o50 b = null;
        int c = 0;
        private int l = 0;
        private int m = 0;
        private int n = 0;
        private int o = 0;
        private int p = 0;

        public a(int i, h50 h50Var, h50 h50Var2, h50 h50Var3, h50 h50Var4, int i2) {
            this.h = 0;
            this.i = 0;
            this.j = 0;
            this.k = 0;
            this.q = 0;
            this.a = i;
            this.d = h50Var;
            this.e = h50Var2;
            this.f = h50Var3;
            this.g = h50Var4;
            this.h = un0.this.Q0();
            this.i = un0.this.S0();
            this.j = un0.this.R0();
            this.k = un0.this.P0();
            this.q = i2;
        }

        private void h() {
            this.l = 0;
            this.m = 0;
            this.b = null;
            this.c = 0;
            int i = this.o;
            for (int i2 = 0; i2 < i && this.n + i2 < un0.this.t1; i2++) {
                o50 o50Var = un0.this.s1[this.n + i2];
                if (this.a == 0) {
                    int Q = o50Var.Q();
                    int i3 = un0.this.h1;
                    if (o50Var.P() == 8) {
                        i3 = 0;
                    }
                    this.l += Q + i3;
                    int B1 = un0.this.B1(o50Var, this.q);
                    if (this.b == null || this.c < B1) {
                        this.b = o50Var;
                        this.c = B1;
                        this.m = B1;
                    }
                } else {
                    int C1 = un0.this.C1(o50Var, this.q);
                    int B12 = un0.this.B1(o50Var, this.q);
                    int i4 = un0.this.i1;
                    if (o50Var.P() == 8) {
                        i4 = 0;
                    }
                    this.m += B12 + i4;
                    if (this.b == null || this.c < C1) {
                        this.b = o50Var;
                        this.c = C1;
                        this.l = C1;
                    }
                }
            }
        }

        public void b(o50 o50Var) {
            if (this.a == 0) {
                int C1 = un0.this.C1(o50Var, this.q);
                if (o50Var.z() == o50.b.MATCH_CONSTRAINT) {
                    this.p++;
                    C1 = 0;
                }
                this.l += C1 + (o50Var.P() != 8 ? un0.this.h1 : 0);
                int B1 = un0.this.B1(o50Var, this.q);
                if (this.b == null || this.c < B1) {
                    this.b = o50Var;
                    this.c = B1;
                    this.m = B1;
                }
            } else {
                int C12 = un0.this.C1(o50Var, this.q);
                int B12 = un0.this.B1(o50Var, this.q);
                if (o50Var.N() == o50.b.MATCH_CONSTRAINT) {
                    this.p++;
                    B12 = 0;
                }
                this.m += B12 + (o50Var.P() != 8 ? un0.this.i1 : 0);
                if (this.b == null || this.c < C12) {
                    this.b = o50Var;
                    this.c = C12;
                    this.l = C12;
                }
            }
            this.o++;
        }

        public void c() {
            this.c = 0;
            this.b = null;
            this.l = 0;
            this.m = 0;
            this.n = 0;
            this.o = 0;
            this.p = 0;
        }

        public void d(boolean z, int i, boolean z2) {
            o50 o50Var;
            int i2 = this.o;
            for (int i3 = 0; i3 < i2 && this.n + i3 < un0.this.t1; i3++) {
                o50 o50Var2 = un0.this.s1[this.n + i3];
                if (o50Var2 != null) {
                    o50Var2.a0();
                }
            }
            if (i2 == 0 || this.b == null) {
                return;
            }
            boolean z3 = z2 && i == 0;
            int i4 = -1;
            int i5 = -1;
            for (int i6 = 0; i6 < i2; i6++) {
                int i7 = z ? (i2 - 1) - i6 : i6;
                if (this.n + i7 >= un0.this.t1) {
                    break;
                }
                if (un0.this.s1[this.n + i7].P() == 0) {
                    if (i4 == -1) {
                        i4 = i6;
                    }
                    i5 = i6;
                }
            }
            o50 o50Var3 = null;
            if (this.a != 0) {
                o50 o50Var4 = this.b;
                o50Var4.k0(un0.this.V0);
                int i8 = this.h;
                if (i > 0) {
                    i8 += un0.this.h1;
                }
                if (z) {
                    o50Var4.F.a(this.f, i8);
                    if (z2) {
                        o50Var4.D.a(this.d, this.j);
                    }
                    if (i > 0) {
                        this.f.b.D.a(o50Var4.F, 0);
                    }
                } else {
                    o50Var4.D.a(this.d, i8);
                    if (z2) {
                        o50Var4.F.a(this.f, this.j);
                    }
                    if (i > 0) {
                        this.d.b.F.a(o50Var4.D, 0);
                    }
                }
                int i9 = 0;
                while (i9 < i2 && this.n + i9 < un0.this.t1) {
                    o50 o50Var5 = un0.this.s1[this.n + i9];
                    if (i9 == 0) {
                        o50Var5.j(o50Var5.E, this.e, this.i);
                        int i10 = un0.this.W0;
                        float f = un0.this.c1;
                        if (this.n == 0 && un0.this.Y0 != -1) {
                            i10 = un0.this.Y0;
                            f = un0.this.e1;
                        } else if (z2 && un0.this.a1 != -1) {
                            i10 = un0.this.a1;
                            f = un0.this.g1;
                        }
                        o50Var5.z0(i10);
                        o50Var5.y0(f);
                    }
                    if (i9 == i2 - 1) {
                        o50Var5.j(o50Var5.G, this.g, this.k);
                    }
                    if (o50Var3 != null) {
                        o50Var5.E.a(o50Var3.G, un0.this.i1);
                        if (i9 == i4) {
                            o50Var5.E.n(this.i);
                        }
                        o50Var3.G.a(o50Var5.E, 0);
                        if (i9 == i5 + 1) {
                            o50Var3.G.n(this.k);
                        }
                    }
                    if (o50Var5 != o50Var4) {
                        if (z) {
                            int i11 = un0.this.j1;
                            if (i11 == 0) {
                                o50Var5.F.a(o50Var4.F, 0);
                            } else if (i11 == 1) {
                                o50Var5.D.a(o50Var4.D, 0);
                            } else if (i11 == 2) {
                                o50Var5.D.a(o50Var4.D, 0);
                                o50Var5.F.a(o50Var4.F, 0);
                            }
                        } else {
                            int i12 = un0.this.j1;
                            if (i12 == 0) {
                                o50Var5.D.a(o50Var4.D, 0);
                            } else if (i12 == 1) {
                                o50Var5.F.a(o50Var4.F, 0);
                            } else if (i12 == 2) {
                                if (z3) {
                                    o50Var5.D.a(this.d, this.h);
                                    o50Var5.F.a(this.f, this.j);
                                } else {
                                    o50Var5.D.a(o50Var4.D, 0);
                                    o50Var5.F.a(o50Var4.F, 0);
                                }
                            }
                            i9++;
                            o50Var3 = o50Var5;
                        }
                    }
                    i9++;
                    o50Var3 = o50Var5;
                }
                return;
            }
            o50 o50Var6 = this.b;
            o50Var6.z0(un0.this.W0);
            int i13 = this.i;
            if (i > 0) {
                i13 += un0.this.i1;
            }
            o50Var6.E.a(this.e, i13);
            if (z2) {
                o50Var6.G.a(this.g, this.k);
            }
            if (i > 0) {
                this.e.b.G.a(o50Var6.E, 0);
            }
            if (un0.this.k1 == 3 && !o50Var6.T()) {
                for (int i14 = 0; i14 < i2; i14++) {
                    int i15 = z ? (i2 - 1) - i14 : i14;
                    if (this.n + i15 >= un0.this.t1) {
                        break;
                    }
                    o50Var = un0.this.s1[this.n + i15];
                    if (o50Var.T()) {
                        break;
                    }
                }
            }
            o50Var = o50Var6;
            int i16 = 0;
            while (i16 < i2) {
                int i17 = z ? (i2 - 1) - i16 : i16;
                if (this.n + i17 >= un0.this.t1) {
                    return;
                }
                o50 o50Var7 = un0.this.s1[this.n + i17];
                if (i16 == 0) {
                    o50Var7.j(o50Var7.D, this.d, this.h);
                }
                if (i17 == 0) {
                    int i18 = un0.this.V0;
                    float f2 = un0.this.b1;
                    if (this.n == 0 && un0.this.X0 != -1) {
                        i18 = un0.this.X0;
                        f2 = un0.this.d1;
                    } else if (z2 && un0.this.Z0 != -1) {
                        i18 = un0.this.Z0;
                        f2 = un0.this.f1;
                    }
                    o50Var7.k0(i18);
                    o50Var7.j0(f2);
                }
                if (i16 == i2 - 1) {
                    o50Var7.j(o50Var7.F, this.f, this.j);
                }
                if (o50Var3 != null) {
                    o50Var7.D.a(o50Var3.F, un0.this.h1);
                    if (i16 == i4) {
                        o50Var7.D.n(this.h);
                    }
                    o50Var3.F.a(o50Var7.D, 0);
                    if (i16 == i5 + 1) {
                        o50Var3.F.n(this.j);
                    }
                }
                if (o50Var7 != o50Var6) {
                    if (un0.this.k1 == 3 && o50Var.T() && o50Var7 != o50Var && o50Var7.T()) {
                        o50Var7.H.a(o50Var.H, 0);
                    } else {
                        int i19 = un0.this.k1;
                        if (i19 == 0) {
                            o50Var7.E.a(o50Var6.E, 0);
                        } else if (i19 == 1) {
                            o50Var7.G.a(o50Var6.G, 0);
                        } else if (z3) {
                            o50Var7.E.a(this.e, this.i);
                            o50Var7.G.a(this.g, this.k);
                        } else {
                            o50Var7.E.a(o50Var6.E, 0);
                            o50Var7.G.a(o50Var6.G, 0);
                        }
                    }
                }
                i16++;
                o50Var3 = o50Var7;
            }
        }

        public int e() {
            return this.a == 1 ? this.m - un0.this.i1 : this.m;
        }

        public int f() {
            return this.a == 0 ? this.l - un0.this.h1 : this.l;
        }

        public void g(int i) {
            int i2 = this.p;
            if (i2 == 0) {
                return;
            }
            int i3 = this.o;
            int i4 = i / i2;
            for (int i5 = 0; i5 < i3 && this.n + i5 < un0.this.t1; i5++) {
                o50 o50Var = un0.this.s1[this.n + i5];
                if (this.a == 0) {
                    if (o50Var != null && o50Var.z() == o50.b.MATCH_CONSTRAINT && o50Var.l == 0) {
                        un0.this.U0(o50Var, o50.b.FIXED, i4, o50Var.N(), o50Var.w());
                    }
                } else if (o50Var != null && o50Var.N() == o50.b.MATCH_CONSTRAINT && o50Var.m == 0) {
                    int i6 = i4;
                    un0.this.U0(o50Var, o50Var.z(), o50Var.Q(), o50.b.FIXED, i6);
                    i4 = i6;
                }
            }
            h();
        }

        public void i(int i) {
            this.n = i;
        }

        public void j(int i, h50 h50Var, h50 h50Var2, h50 h50Var3, h50 h50Var4, int i2, int i3, int i4, int i5, int i6) {
            this.a = i;
            this.d = h50Var;
            this.e = h50Var2;
            this.f = h50Var3;
            this.g = h50Var4;
            this.h = i2;
            this.i = i3;
            this.j = i4;
            this.k = i5;
            this.q = i6;
        }
    }

    private void A1(boolean z) {
        o50 o50Var;
        if (this.r1 == null || this.q1 == null || this.p1 == null) {
            return;
        }
        for (int i = 0; i < this.t1; i++) {
            this.s1[i].a0();
        }
        int[] iArr = this.r1;
        int i2 = iArr[0];
        int i3 = iArr[1];
        o50 o50Var2 = null;
        for (int i4 = 0; i4 < i2; i4++) {
            o50 o50Var3 = this.q1[z ? (i2 - i4) - 1 : i4];
            if (o50Var3 != null && o50Var3.P() != 8) {
                if (i4 == 0) {
                    o50Var3.j(o50Var3.D, this.D, Q0());
                    o50Var3.k0(this.V0);
                    o50Var3.j0(this.b1);
                }
                if (i4 == i2 - 1) {
                    o50Var3.j(o50Var3.F, this.F, R0());
                }
                if (i4 > 0) {
                    o50Var3.j(o50Var3.D, o50Var2.F, this.h1);
                    o50Var2.j(o50Var2.F, o50Var3.D, 0);
                }
                o50Var2 = o50Var3;
            }
        }
        for (int i5 = 0; i5 < i3; i5++) {
            o50 o50Var4 = this.p1[i5];
            if (o50Var4 != null && o50Var4.P() != 8) {
                if (i5 == 0) {
                    o50Var4.j(o50Var4.E, this.E, S0());
                    o50Var4.z0(this.W0);
                    o50Var4.y0(this.c1);
                }
                if (i5 == i3 - 1) {
                    o50Var4.j(o50Var4.G, this.G, P0());
                }
                if (i5 > 0) {
                    o50Var4.j(o50Var4.E, o50Var2.G, this.i1);
                    o50Var2.j(o50Var2.G, o50Var4.E, 0);
                }
                o50Var2 = o50Var4;
            }
        }
        for (int i6 = 0; i6 < i2; i6++) {
            for (int i7 = 0; i7 < i3; i7++) {
                int i8 = (i7 * i2) + i6;
                if (this.n1 == 1) {
                    i8 = (i6 * i3) + i7;
                }
                o50[] o50VarArr = this.s1;
                if (i8 < o50VarArr.length && (o50Var = o50VarArr[i8]) != null && o50Var.P() != 8) {
                    o50 o50Var5 = this.q1[i6];
                    o50 o50Var6 = this.p1[i7];
                    if (o50Var != o50Var5) {
                        o50Var.j(o50Var.D, o50Var5.D, 0);
                        o50Var.j(o50Var.F, o50Var5.F, 0);
                    }
                    if (o50Var != o50Var6) {
                        o50Var.j(o50Var.E, o50Var6.E, 0);
                        o50Var.j(o50Var.G, o50Var6.G, 0);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int B1(o50 o50Var, int i) {
        o50 o50Var2;
        if (o50Var == null) {
            return 0;
        }
        if (o50Var.N() == o50.b.MATCH_CONSTRAINT) {
            int i2 = o50Var.m;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                int i3 = (int) (o50Var.t * i);
                if (i3 != o50Var.w()) {
                    U0(o50Var, o50Var.z(), o50Var.Q(), o50.b.FIXED, i3);
                }
                return i3;
            }
            o50Var2 = o50Var;
            if (i2 == 1) {
                return o50Var2.w();
            }
            if (i2 == 3) {
                return (int) ((o50Var2.Q() * o50Var2.S) + 0.5f);
            }
        } else {
            o50Var2 = o50Var;
        }
        return o50Var2.w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int C1(o50 o50Var, int i) {
        o50 o50Var2;
        if (o50Var == null) {
            return 0;
        }
        if (o50Var.z() == o50.b.MATCH_CONSTRAINT) {
            int i2 = o50Var.l;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                int i3 = (int) (o50Var.q * i);
                if (i3 != o50Var.Q()) {
                    U0(o50Var, o50.b.FIXED, i3, o50Var.N(), o50Var.w());
                }
                return i3;
            }
            o50Var2 = o50Var;
            if (i2 == 1) {
                return o50Var2.Q();
            }
            if (i2 == 3) {
                return (int) ((o50Var2.w() * o50Var2.S) + 0.5f);
            }
        } else {
            o50Var2 = o50Var;
        }
        return o50Var2.Q();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x010d -> B:22:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x010f -> B:22:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x0115 -> B:22:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x0117 -> B:22:0x0059). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void D1(defpackage.o50[] r11, int r12, int r13, int r14, int[] r15) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.un0.D1(o50[], int, int, int, int[]):void");
    }

    private void E1(o50[] o50VarArr, int i, int i2, int i3, int[] iArr) {
        int i4;
        un0 un0Var;
        int i5;
        h50 h50Var;
        int i6;
        un0 un0Var2 = this;
        if (i == 0) {
            return;
        }
        un0Var2.o1.clear();
        int i7 = i3;
        a aVar = un0Var2.new a(i2, un0Var2.D, un0Var2.E, un0Var2.F, un0Var2.G, i7);
        un0Var2.o1.add(aVar);
        if (i2 == 0) {
            i4 = 0;
            int i8 = 0;
            int i9 = 0;
            while (i9 < i) {
                o50 o50Var = o50VarArr[i9];
                int C1 = un0Var2.C1(o50Var, i7);
                if (o50Var.z() == o50.b.MATCH_CONSTRAINT) {
                    i4++;
                }
                int i10 = i4;
                boolean z = (i8 == i7 || (un0Var2.h1 + i8) + C1 > i7) && aVar.b != null;
                if (!z && i9 > 0 && (i6 = un0Var2.m1) > 0 && i9 % i6 == 0) {
                    z = true;
                }
                if (z) {
                    aVar = un0Var2.new a(i2, un0Var2.D, un0Var2.E, un0Var2.F, un0Var2.G, i7);
                    aVar.i(i9);
                    un0Var2.o1.add(aVar);
                } else if (i9 > 0) {
                    i8 += un0Var2.h1 + C1;
                    aVar.b(o50Var);
                    i9++;
                    i4 = i10;
                }
                i8 = C1;
                aVar.b(o50Var);
                i9++;
                i4 = i10;
            }
        } else {
            i4 = 0;
            int i11 = 0;
            int i12 = 0;
            while (i12 < i) {
                o50 o50Var2 = o50VarArr[i12];
                int B1 = un0Var2.B1(o50Var2, i7);
                if (o50Var2.N() == o50.b.MATCH_CONSTRAINT) {
                    i4++;
                }
                int i13 = i4;
                boolean z2 = (i11 == i7 || (un0Var2.i1 + i11) + B1 > i7) && aVar.b != null;
                if (!z2 && i12 > 0 && (i5 = un0Var2.m1) > 0 && i12 % i5 == 0) {
                    z2 = true;
                }
                if (z2) {
                    aVar = un0Var2.new a(i2, un0Var2.D, un0Var2.E, un0Var2.F, un0Var2.G, i7);
                    un0Var = un0Var2;
                    aVar.i(i12);
                    un0Var.o1.add(aVar);
                } else {
                    un0Var = un0Var2;
                    if (i12 > 0) {
                        i11 += un0Var.i1 + B1;
                        aVar.b(o50Var2);
                        i12++;
                        i7 = i3;
                        i4 = i13;
                        un0Var2 = un0Var;
                    }
                }
                i11 = B1;
                aVar.b(o50Var2);
                i12++;
                i7 = i3;
                i4 = i13;
                un0Var2 = un0Var;
            }
        }
        un0 un0Var3 = un0Var2;
        int size = un0Var3.o1.size();
        h50 h50Var2 = un0Var3.D;
        h50 h50Var3 = un0Var3.E;
        h50 h50Var4 = un0Var3.F;
        h50 h50Var5 = un0Var3.G;
        int Q0 = un0Var3.Q0();
        int S0 = un0Var3.S0();
        int R0 = un0Var3.R0();
        int P0 = un0Var3.P0();
        o50.b z3 = un0Var3.z();
        o50.b bVar = o50.b.WRAP_CONTENT;
        boolean z4 = z3 == bVar || un0Var3.N() == bVar;
        if (i4 > 0 && z4) {
            for (int i14 = 0; i14 < size; i14++) {
                a aVar2 = (a) un0Var3.o1.get(i14);
                if (i2 == 0) {
                    aVar2.g(i3 - aVar2.f());
                } else {
                    aVar2.g(i3 - aVar2.e());
                }
            }
        }
        h50 h50Var6 = h50Var2;
        int i15 = P0;
        int i16 = 0;
        int i17 = R0;
        int i18 = S0;
        int i19 = Q0;
        h50 h50Var7 = h50Var5;
        h50 h50Var8 = h50Var4;
        h50 h50Var9 = h50Var3;
        int i20 = 0;
        for (int i21 = 0; i21 < size; i21++) {
            a aVar3 = (a) un0Var3.o1.get(i21);
            if (i2 == 0) {
                if (i21 < size - 1) {
                    h50Var7 = ((a) un0Var3.o1.get(i21 + 1)).b.E;
                    i15 = 0;
                } else {
                    h50Var7 = un0Var3.G;
                    i15 = un0Var3.P0();
                }
                h50 h50Var10 = aVar3.b.G;
                int i22 = i20;
                aVar3.j(i2, h50Var6, h50Var9, h50Var8, h50Var7, i19, i18, i17, i15, i3);
                int max = Math.max(i16, aVar3.f());
                int e = aVar3.e() + i22;
                if (i21 > 0) {
                    e += un0Var3.i1;
                }
                i20 = e;
                i16 = max;
                h50Var9 = h50Var10;
                i18 = 0;
            } else {
                int i23 = i16;
                int i24 = i20;
                if (i21 < size - 1) {
                    h50Var = ((a) un0Var3.o1.get(i21 + 1)).b.D;
                    i17 = 0;
                } else {
                    h50Var = un0Var3.F;
                    i17 = un0Var3.R0();
                }
                h50Var8 = h50Var;
                h50 h50Var11 = aVar3.b.F;
                aVar3.j(i2, h50Var6, h50Var9, h50Var8, h50Var7, i19, i18, i17, i15, i3);
                int f = aVar3.f() + i23;
                int max2 = Math.max(i24, aVar3.e());
                if (i21 > 0) {
                    f += un0Var3.h1;
                }
                int i25 = f;
                i20 = max2;
                i16 = i25;
                h50Var6 = h50Var11;
                i19 = 0;
            }
        }
        iArr[0] = i16;
        iArr[1] = i20;
    }

    private void F1(o50[] o50VarArr, int i, int i2, int i3, int[] iArr) {
        a aVar;
        if (i == 0) {
            return;
        }
        if (this.o1.size() == 0) {
            aVar = new a(i2, this.D, this.E, this.F, this.G, i3);
            this.o1.add(aVar);
        } else {
            a aVar2 = (a) this.o1.get(0);
            aVar2.c();
            aVar2.j(i2, this.D, this.E, this.F, this.G, Q0(), S0(), R0(), P0(), i3);
            aVar = aVar2;
        }
        for (int i4 = 0; i4 < i; i4++) {
            aVar.b(o50VarArr[i4]);
        }
        iArr[0] = aVar.f();
        iArr[1] = aVar.e();
    }

    public void G1(float f) {
        this.d1 = f;
    }

    public void H1(int i) {
        this.X0 = i;
    }

    public void I1(float f) {
        this.e1 = f;
    }

    public void J1(int i) {
        this.Y0 = i;
    }

    public void K1(int i) {
        this.j1 = i;
    }

    public void L1(float f) {
        this.b1 = f;
    }

    public void M1(int i) {
        this.h1 = i;
    }

    public void N1(int i) {
        this.V0 = i;
    }

    public void O1(float f) {
        this.f1 = f;
    }

    public void P1(int i) {
        this.Z0 = i;
    }

    public void Q1(float f) {
        this.g1 = f;
    }

    public void R1(int i) {
        this.a1 = i;
    }

    public void S1(int i) {
        this.m1 = i;
    }

    @Override // defpackage.nz2
    public void T0(int i, int i2, int i3, int i4) {
        int i5;
        o50[] o50VarArr;
        if (this.H0 > 0 && !V0()) {
            Y0(0, 0);
            X0(false);
            return;
        }
        int Q0 = Q0();
        int R0 = R0();
        int S0 = S0();
        int P0 = P0();
        int[] iArr = new int[2];
        int i6 = (i2 - Q0) - R0;
        int i7 = this.n1;
        if (i7 == 1) {
            i6 = (i4 - S0) - P0;
        }
        int i8 = i6;
        if (i7 == 0) {
            if (this.V0 == -1) {
                this.V0 = 0;
            }
            if (this.W0 == -1) {
                this.W0 = 0;
            }
        } else {
            if (this.V0 == -1) {
                this.V0 = 0;
            }
            if (this.W0 == -1) {
                this.W0 = 0;
            }
        }
        o50[] o50VarArr2 = this.G0;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            i5 = this.H0;
            if (i9 >= i5) {
                break;
            }
            if (this.G0[i9].P() == 8) {
                i10++;
            }
            i9++;
        }
        if (i10 > 0) {
            o50[] o50VarArr3 = new o50[i5 - i10];
            int i11 = 0;
            i5 = 0;
            while (i11 < this.H0) {
                o50 o50Var = this.G0[i11];
                o50[] o50VarArr4 = o50VarArr3;
                if (o50Var.P() != 8) {
                    o50VarArr4[i5] = o50Var;
                    i5++;
                }
                i11++;
                o50VarArr3 = o50VarArr4;
            }
            o50VarArr = o50VarArr3;
        } else {
            o50VarArr = o50VarArr2;
        }
        int i12 = i5;
        this.s1 = o50VarArr;
        this.t1 = i12;
        int i13 = this.l1;
        if (i13 == 0) {
            F1(o50VarArr, i12, this.n1, i8, iArr);
        } else if (i13 == 1) {
            E1(o50VarArr, i12, this.n1, i8, iArr);
        } else if (i13 == 2) {
            D1(o50VarArr, i12, this.n1, i8, iArr);
        }
        int i14 = iArr[0] + Q0 + R0;
        int i15 = iArr[1] + S0 + P0;
        if (i == 1073741824) {
            i14 = i2;
        } else if (i == Integer.MIN_VALUE) {
            i14 = Math.min(i14, i2);
        } else if (i != 0) {
            i14 = 0;
        }
        if (i3 == 1073741824) {
            i15 = i4;
        } else if (i3 == Integer.MIN_VALUE) {
            i15 = Math.min(i15, i4);
        } else if (i3 != 0) {
            i15 = 0;
        }
        Y0(i14, i15);
        F0(i14);
        i0(i15);
        X0(this.H0 > 0);
    }

    public void T1(int i) {
        this.n1 = i;
    }

    public void U1(int i) {
        this.k1 = i;
    }

    public void V1(float f) {
        this.c1 = f;
    }

    public void W1(int i) {
        this.i1 = i;
    }

    public void X1(int i) {
        this.W0 = i;
    }

    public void Y1(int i) {
        this.l1 = i;
    }

    @Override // defpackage.o50
    public void f(y61 y61Var) {
        super.f(y61Var);
        boolean c1 = H() != null ? ((p50) H()).c1() : false;
        int i = this.l1;
        if (i != 0) {
            if (i == 1) {
                int size = this.o1.size();
                int i2 = 0;
                while (i2 < size) {
                    ((a) this.o1.get(i2)).d(c1, i2, i2 == size + (-1));
                    i2++;
                }
            } else if (i == 2) {
                A1(c1);
            }
        } else if (this.o1.size() > 0) {
            ((a) this.o1.get(0)).d(c1, 0, true);
        }
        X0(false);
    }

    @Override // defpackage.lv0, defpackage.o50
    public void l(o50 o50Var, HashMap hashMap) {
        super.l(o50Var, hashMap);
        un0 un0Var = (un0) o50Var;
        this.V0 = un0Var.V0;
        this.W0 = un0Var.W0;
        this.X0 = un0Var.X0;
        this.Y0 = un0Var.Y0;
        this.Z0 = un0Var.Z0;
        this.a1 = un0Var.a1;
        this.b1 = un0Var.b1;
        this.c1 = un0Var.c1;
        this.d1 = un0Var.d1;
        this.e1 = un0Var.e1;
        this.f1 = un0Var.f1;
        this.g1 = un0Var.g1;
        this.h1 = un0Var.h1;
        this.i1 = un0Var.i1;
        this.j1 = un0Var.j1;
        this.k1 = un0Var.k1;
        this.l1 = un0Var.l1;
        this.m1 = un0Var.m1;
        this.n1 = un0Var.n1;
    }
}
