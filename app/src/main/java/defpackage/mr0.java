package defpackage;

import defpackage.v60;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class mr0 extends id3 {
    private v60[] F1;
    private int i1 = -1;
    private int j1 = -1;
    private int k1 = -1;
    private int l1 = -1;
    private int m1 = -1;
    private int n1 = -1;
    private float o1 = 0.5f;
    private float p1 = 0.5f;
    private float q1 = 0.5f;
    private float r1 = 0.5f;
    private float s1 = 0.5f;
    private float t1 = 0.5f;
    private int u1 = 0;
    private int v1 = 0;
    private int w1 = 2;
    private int x1 = 2;
    private int y1 = 0;
    private int z1 = -1;
    private int A1 = 0;
    private ArrayList B1 = new ArrayList();
    private v60[] C1 = null;
    private v60[] D1 = null;
    private int[] E1 = null;
    private int G1 = 0;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private class a {
        private int a;
        private o60 d;
        private o60 e;
        private o60 f;
        private o60 g;
        private int h;
        private int i;
        private int j;
        private int k;
        private int q;
        private v60 b = null;
        int c = 0;
        private int l = 0;
        private int m = 0;
        private int n = 0;
        private int o = 0;
        private int p = 0;

        public a(int i, o60 o60Var, o60 o60Var2, o60 o60Var3, o60 o60Var4, int i2) {
            this.h = 0;
            this.i = 0;
            this.j = 0;
            this.k = 0;
            this.q = 0;
            this.a = i;
            this.d = o60Var;
            this.e = o60Var2;
            this.f = o60Var3;
            this.g = o60Var4;
            this.h = mr0.this.u1();
            this.i = mr0.this.w1();
            this.j = mr0.this.v1();
            this.k = mr0.this.t1();
            this.q = i2;
        }

        private void h() {
            this.l = 0;
            this.m = 0;
            this.b = null;
            this.c = 0;
            int i = this.o;
            for (int i2 = 0; i2 < i && this.n + i2 < mr0.this.G1; i2++) {
                v60 v60Var = mr0.this.F1[this.n + i2];
                if (this.a == 0) {
                    int U = v60Var.U();
                    int i3 = mr0.this.u1;
                    if (v60Var.T() == 8) {
                        i3 = 0;
                    }
                    this.l += U + i3;
                    int f2 = mr0.this.f2(v60Var, this.q);
                    if (this.b == null || this.c < f2) {
                        this.b = v60Var;
                        this.c = f2;
                        this.m = f2;
                    }
                } else {
                    int g2 = mr0.this.g2(v60Var, this.q);
                    int f22 = mr0.this.f2(v60Var, this.q);
                    int i4 = mr0.this.v1;
                    if (v60Var.T() == 8) {
                        i4 = 0;
                    }
                    this.m += f22 + i4;
                    if (this.b == null || this.c < g2) {
                        this.b = v60Var;
                        this.c = g2;
                        this.l = g2;
                    }
                }
            }
        }

        public void b(v60 v60Var) {
            if (this.a == 0) {
                int g2 = mr0.this.g2(v60Var, this.q);
                if (v60Var.B() == v60.b.MATCH_CONSTRAINT) {
                    this.p++;
                    g2 = 0;
                }
                this.l += g2 + (v60Var.T() != 8 ? mr0.this.u1 : 0);
                int f2 = mr0.this.f2(v60Var, this.q);
                if (this.b == null || this.c < f2) {
                    this.b = v60Var;
                    this.c = f2;
                    this.m = f2;
                }
            } else {
                int g22 = mr0.this.g2(v60Var, this.q);
                int f22 = mr0.this.f2(v60Var, this.q);
                if (v60Var.R() == v60.b.MATCH_CONSTRAINT) {
                    this.p++;
                    f22 = 0;
                }
                this.m += f22 + (v60Var.T() != 8 ? mr0.this.v1 : 0);
                if (this.b == null || this.c < g22) {
                    this.b = v60Var;
                    this.c = g22;
                    this.l = g22;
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
            v60 v60Var;
            int i2;
            char c;
            float f;
            float f2;
            int i3 = this.o;
            for (int i4 = 0; i4 < i3 && this.n + i4 < mr0.this.G1; i4++) {
                v60 v60Var2 = mr0.this.F1[this.n + i4];
                if (v60Var2 != null) {
                    v60Var2.s0();
                }
            }
            if (i3 == 0 || this.b == null) {
                return;
            }
            boolean z3 = z2 && i == 0;
            int i5 = -1;
            int i6 = -1;
            for (int i7 = 0; i7 < i3; i7++) {
                int i8 = z ? (i3 - 1) - i7 : i7;
                if (this.n + i8 >= mr0.this.G1) {
                    break;
                }
                if (mr0.this.F1[this.n + i8].T() == 0) {
                    if (i5 == -1) {
                        i5 = i7;
                    }
                    i6 = i7;
                }
            }
            v60 v60Var3 = null;
            if (this.a != 0) {
                v60 v60Var4 = this.b;
                v60Var4.I0(mr0.this.i1);
                int i9 = this.h;
                if (i > 0) {
                    i9 += mr0.this.u1;
                }
                if (z) {
                    v60Var4.R.a(this.f, i9);
                    if (z2) {
                        v60Var4.P.a(this.d, this.j);
                    }
                    if (i > 0) {
                        this.f.d.P.a(v60Var4.R, 0);
                    }
                } else {
                    v60Var4.P.a(this.d, i9);
                    if (z2) {
                        v60Var4.R.a(this.f, this.j);
                    }
                    if (i > 0) {
                        this.d.d.R.a(v60Var4.P, 0);
                    }
                }
                int i10 = 0;
                while (i10 < i3 && this.n + i10 < mr0.this.G1) {
                    v60 v60Var5 = mr0.this.F1[this.n + i10];
                    if (i10 == 0) {
                        v60Var5.k(v60Var5.Q, this.e, this.i);
                        int i11 = mr0.this.j1;
                        float f3 = mr0.this.p1;
                        if (this.n == 0 && mr0.this.l1 != -1) {
                            i11 = mr0.this.l1;
                            f3 = mr0.this.r1;
                        } else if (z2 && mr0.this.n1 != -1) {
                            i11 = mr0.this.n1;
                            f3 = mr0.this.t1;
                        }
                        v60Var5.Z0(i11);
                        v60Var5.Y0(f3);
                    }
                    if (i10 == i3 - 1) {
                        v60Var5.k(v60Var5.S, this.g, this.k);
                    }
                    if (v60Var3 != null) {
                        v60Var5.Q.a(v60Var3.S, mr0.this.v1);
                        if (i10 == i5) {
                            v60Var5.Q.u(this.i);
                        }
                        v60Var3.S.a(v60Var5.Q, 0);
                        if (i10 == i6 + 1) {
                            v60Var3.S.u(this.k);
                        }
                    }
                    if (v60Var5 != v60Var4) {
                        if (z) {
                            int i12 = mr0.this.w1;
                            if (i12 == 0) {
                                v60Var5.R.a(v60Var4.R, 0);
                            } else if (i12 == 1) {
                                v60Var5.P.a(v60Var4.P, 0);
                            } else if (i12 == 2) {
                                v60Var5.P.a(v60Var4.P, 0);
                                v60Var5.R.a(v60Var4.R, 0);
                            }
                        } else {
                            int i13 = mr0.this.w1;
                            if (i13 == 0) {
                                v60Var5.P.a(v60Var4.P, 0);
                            } else if (i13 == 1) {
                                v60Var5.R.a(v60Var4.R, 0);
                            } else if (i13 == 2) {
                                if (z3) {
                                    v60Var5.P.a(this.d, this.h);
                                    v60Var5.R.a(this.f, this.j);
                                } else {
                                    v60Var5.P.a(v60Var4.P, 0);
                                    v60Var5.R.a(v60Var4.R, 0);
                                }
                            }
                            i10++;
                            v60Var3 = v60Var5;
                        }
                    }
                    i10++;
                    v60Var3 = v60Var5;
                }
                return;
            }
            v60 v60Var6 = this.b;
            v60Var6.Z0(mr0.this.j1);
            int i14 = this.i;
            if (i > 0) {
                i14 += mr0.this.v1;
            }
            v60Var6.Q.a(this.e, i14);
            if (z2) {
                v60Var6.S.a(this.g, this.k);
            }
            if (i > 0) {
                this.e.d.S.a(v60Var6.Q, 0);
            }
            if (mr0.this.x1 == 3 && !v60Var6.X()) {
                for (int i15 = 0; i15 < i3; i15++) {
                    int i16 = z ? (i3 - 1) - i15 : i15;
                    if (this.n + i16 >= mr0.this.G1) {
                        break;
                    }
                    v60Var = mr0.this.F1[this.n + i16];
                    if (v60Var.X()) {
                        break;
                    }
                }
            }
            v60Var = v60Var6;
            int i17 = 0;
            while (i17 < i3) {
                int i18 = z ? (i3 - 1) - i17 : i17;
                if (this.n + i18 >= mr0.this.G1) {
                    return;
                }
                v60 v60Var7 = mr0.this.F1[this.n + i18];
                if (i17 == 0) {
                    i2 = 1;
                    v60Var7.k(v60Var7.P, this.d, this.h);
                } else {
                    i2 = 1;
                }
                if (i18 == 0) {
                    int i19 = mr0.this.i1;
                    float f4 = mr0.this.o1;
                    if (z) {
                        f4 = 1.0f - f4;
                    }
                    if (this.n == 0 && mr0.this.k1 != -1) {
                        i19 = mr0.this.k1;
                        if (z) {
                            f2 = mr0.this.q1;
                            f = 1.0f - f2;
                            f4 = f;
                        } else {
                            f = mr0.this.q1;
                            f4 = f;
                        }
                    } else if (z2 && mr0.this.m1 != -1) {
                        i19 = mr0.this.m1;
                        if (z) {
                            f2 = mr0.this.s1;
                            f = 1.0f - f2;
                            f4 = f;
                        } else {
                            f = mr0.this.s1;
                            f4 = f;
                        }
                    }
                    v60Var7.I0(i19);
                    v60Var7.H0(f4);
                }
                if (i17 == i3 - 1) {
                    v60Var7.k(v60Var7.R, this.f, this.j);
                }
                if (v60Var3 != null) {
                    v60Var7.P.a(v60Var3.R, mr0.this.u1);
                    if (i17 == i5) {
                        v60Var7.P.u(this.h);
                    }
                    v60Var3.R.a(v60Var7.P, 0);
                    if (i17 == i6 + 1) {
                        v60Var3.R.u(this.j);
                    }
                }
                if (v60Var7 != v60Var6) {
                    c = 3;
                    if (mr0.this.x1 == 3 && v60Var.X() && v60Var7 != v60Var && v60Var7.X()) {
                        v60Var7.T.a(v60Var.T, 0);
                    } else {
                        int i20 = mr0.this.x1;
                        if (i20 == 0) {
                            v60Var7.Q.a(v60Var6.Q, 0);
                        } else if (i20 == i2) {
                            v60Var7.S.a(v60Var6.S, 0);
                        } else if (z3) {
                            v60Var7.Q.a(this.e, this.i);
                            v60Var7.S.a(this.g, this.k);
                        } else {
                            v60Var7.Q.a(v60Var6.Q, 0);
                            v60Var7.S.a(v60Var6.S, 0);
                        }
                    }
                } else {
                    c = 3;
                }
                i17++;
                v60Var3 = v60Var7;
            }
        }

        public int e() {
            return this.a == 1 ? this.m - mr0.this.v1 : this.m;
        }

        public int f() {
            return this.a == 0 ? this.l - mr0.this.u1 : this.l;
        }

        public void g(int i) {
            int i2 = this.p;
            if (i2 == 0) {
                return;
            }
            int i3 = this.o;
            int i4 = i / i2;
            for (int i5 = 0; i5 < i3 && this.n + i5 < mr0.this.G1; i5++) {
                v60 v60Var = mr0.this.F1[this.n + i5];
                if (this.a == 0) {
                    if (v60Var != null && v60Var.B() == v60.b.MATCH_CONSTRAINT && v60Var.v == 0) {
                        mr0.this.y1(v60Var, v60.b.FIXED, i4, v60Var.R(), v60Var.y());
                    }
                } else if (v60Var != null && v60Var.R() == v60.b.MATCH_CONSTRAINT && v60Var.w == 0) {
                    int i6 = i4;
                    mr0.this.y1(v60Var, v60Var.B(), v60Var.U(), v60.b.FIXED, i6);
                    i4 = i6;
                }
            }
            h();
        }

        public void i(int i) {
            this.n = i;
        }

        public void j(int i, o60 o60Var, o60 o60Var2, o60 o60Var3, o60 o60Var4, int i2, int i3, int i4, int i5, int i6) {
            this.a = i;
            this.d = o60Var;
            this.e = o60Var2;
            this.f = o60Var3;
            this.g = o60Var4;
            this.h = i2;
            this.i = i3;
            this.j = i4;
            this.k = i5;
            this.q = i6;
        }
    }

    private void e2(boolean z) {
        v60 v60Var;
        float f;
        int i;
        if (this.E1 == null || this.D1 == null || this.C1 == null) {
            return;
        }
        for (int i2 = 0; i2 < this.G1; i2++) {
            this.F1[i2].s0();
        }
        int[] iArr = this.E1;
        int i3 = iArr[0];
        int i4 = iArr[1];
        float f2 = this.o1;
        v60 v60Var2 = null;
        int i5 = 0;
        while (i5 < i3) {
            if (z) {
                i = (i3 - i5) - 1;
                f = 1.0f - this.o1;
            } else {
                f = f2;
                i = i5;
            }
            v60 v60Var3 = this.D1[i];
            if (v60Var3 != null && v60Var3.T() != 8) {
                if (i5 == 0) {
                    v60Var3.k(v60Var3.P, this.P, u1());
                    v60Var3.I0(this.i1);
                    v60Var3.H0(f);
                }
                if (i5 == i3 - 1) {
                    v60Var3.k(v60Var3.R, this.R, v1());
                }
                if (i5 > 0 && v60Var2 != null) {
                    v60Var3.k(v60Var3.P, v60Var2.R, this.u1);
                    v60Var2.k(v60Var2.R, v60Var3.P, 0);
                }
                v60Var2 = v60Var3;
            }
            i5++;
            f2 = f;
        }
        for (int i6 = 0; i6 < i4; i6++) {
            v60 v60Var4 = this.C1[i6];
            if (v60Var4 != null && v60Var4.T() != 8) {
                if (i6 == 0) {
                    v60Var4.k(v60Var4.Q, this.Q, w1());
                    v60Var4.Z0(this.j1);
                    v60Var4.Y0(this.p1);
                }
                if (i6 == i4 - 1) {
                    v60Var4.k(v60Var4.S, this.S, t1());
                }
                if (i6 > 0 && v60Var2 != null) {
                    v60Var4.k(v60Var4.Q, v60Var2.S, this.v1);
                    v60Var2.k(v60Var2.S, v60Var4.Q, 0);
                }
                v60Var2 = v60Var4;
            }
        }
        for (int i7 = 0; i7 < i3; i7++) {
            for (int i8 = 0; i8 < i4; i8++) {
                int i9 = (i8 * i3) + i7;
                if (this.A1 == 1) {
                    i9 = (i7 * i4) + i8;
                }
                v60[] v60VarArr = this.F1;
                if (i9 < v60VarArr.length && (v60Var = v60VarArr[i9]) != null && v60Var.T() != 8) {
                    v60 v60Var5 = this.D1[i7];
                    v60 v60Var6 = this.C1[i8];
                    if (v60Var != v60Var5) {
                        v60Var.k(v60Var.P, v60Var5.P, 0);
                        v60Var.k(v60Var.R, v60Var5.R, 0);
                    }
                    if (v60Var != v60Var6) {
                        v60Var.k(v60Var.Q, v60Var6.Q, 0);
                        v60Var.k(v60Var.S, v60Var6.S, 0);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int f2(v60 v60Var, int i) {
        v60 v60Var2;
        if (v60Var == null) {
            return 0;
        }
        if (v60Var.R() == v60.b.MATCH_CONSTRAINT) {
            int i2 = v60Var.w;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                int i3 = (int) (v60Var.D * i);
                if (i3 != v60Var.y()) {
                    v60Var.T0(true);
                    y1(v60Var, v60Var.B(), v60Var.U(), v60.b.FIXED, i3);
                }
                return i3;
            }
            v60Var2 = v60Var;
            if (i2 == 1) {
                return v60Var2.y();
            }
            if (i2 == 3) {
                return (int) ((v60Var2.U() * v60Var2.e0) + 0.5f);
            }
        } else {
            v60Var2 = v60Var;
        }
        return v60Var2.y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int g2(v60 v60Var, int i) {
        v60 v60Var2;
        if (v60Var == null) {
            return 0;
        }
        if (v60Var.B() == v60.b.MATCH_CONSTRAINT) {
            int i2 = v60Var.v;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                int i3 = (int) (v60Var.A * i);
                if (i3 != v60Var.U()) {
                    v60Var.T0(true);
                    y1(v60Var, v60.b.FIXED, i3, v60Var.R(), v60Var.y());
                }
                return i3;
            }
            v60Var2 = v60Var;
            if (i2 == 1) {
                return v60Var2.U();
            }
            if (i2 == 3) {
                return (int) ((v60Var2.y() * v60Var2.e0) + 0.5f);
            }
        } else {
            v60Var2 = v60Var;
        }
        return v60Var2.U();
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
    private void h2(defpackage.v60[] r11, int r12, int r13, int r14, int[] r15) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr0.h2(v60[], int, int, int, int[]):void");
    }

    private void i2(v60[] v60VarArr, int i, int i2, int i3, int[] iArr) {
        int i4;
        mr0 mr0Var;
        int i5;
        o60 o60Var;
        int i6;
        mr0 mr0Var2 = this;
        if (i == 0) {
            return;
        }
        mr0Var2.B1.clear();
        int i7 = i3;
        a aVar = mr0Var2.new a(i2, mr0Var2.P, mr0Var2.Q, mr0Var2.R, mr0Var2.S, i7);
        mr0Var2.B1.add(aVar);
        if (i2 == 0) {
            i4 = 0;
            int i8 = 0;
            int i9 = 0;
            while (i9 < i) {
                v60 v60Var = v60VarArr[i9];
                int g2 = mr0Var2.g2(v60Var, i7);
                if (v60Var.B() == v60.b.MATCH_CONSTRAINT) {
                    i4++;
                }
                int i10 = i4;
                boolean z = (i8 == i7 || (mr0Var2.u1 + i8) + g2 > i7) && aVar.b != null;
                if (!z && i9 > 0 && (i6 = mr0Var2.z1) > 0 && i9 % i6 == 0) {
                    z = true;
                }
                if (z) {
                    aVar = mr0Var2.new a(i2, mr0Var2.P, mr0Var2.Q, mr0Var2.R, mr0Var2.S, i7);
                    aVar.i(i9);
                    mr0Var2.B1.add(aVar);
                } else if (i9 > 0) {
                    i8 += mr0Var2.u1 + g2;
                    aVar.b(v60Var);
                    i9++;
                    i4 = i10;
                }
                i8 = g2;
                aVar.b(v60Var);
                i9++;
                i4 = i10;
            }
        } else {
            i4 = 0;
            int i11 = 0;
            int i12 = 0;
            while (i12 < i) {
                v60 v60Var2 = v60VarArr[i12];
                int f2 = mr0Var2.f2(v60Var2, i7);
                if (v60Var2.R() == v60.b.MATCH_CONSTRAINT) {
                    i4++;
                }
                int i13 = i4;
                boolean z2 = (i11 == i7 || (mr0Var2.v1 + i11) + f2 > i7) && aVar.b != null;
                if (!z2 && i12 > 0 && (i5 = mr0Var2.z1) > 0 && i12 % i5 == 0) {
                    z2 = true;
                }
                if (z2) {
                    aVar = mr0Var2.new a(i2, mr0Var2.P, mr0Var2.Q, mr0Var2.R, mr0Var2.S, i7);
                    mr0Var = mr0Var2;
                    aVar.i(i12);
                    mr0Var.B1.add(aVar);
                } else {
                    mr0Var = mr0Var2;
                    if (i12 > 0) {
                        i11 += mr0Var.v1 + f2;
                        aVar.b(v60Var2);
                        i12++;
                        i7 = i3;
                        i4 = i13;
                        mr0Var2 = mr0Var;
                    }
                }
                i11 = f2;
                aVar.b(v60Var2);
                i12++;
                i7 = i3;
                i4 = i13;
                mr0Var2 = mr0Var;
            }
        }
        mr0 mr0Var3 = mr0Var2;
        int size = mr0Var3.B1.size();
        o60 o60Var2 = mr0Var3.P;
        o60 o60Var3 = mr0Var3.Q;
        o60 o60Var4 = mr0Var3.R;
        o60 o60Var5 = mr0Var3.S;
        int u1 = mr0Var3.u1();
        int w1 = mr0Var3.w1();
        int v1 = mr0Var3.v1();
        int t1 = mr0Var3.t1();
        v60.b B = mr0Var3.B();
        v60.b bVar = v60.b.WRAP_CONTENT;
        boolean z3 = B == bVar || mr0Var3.R() == bVar;
        if (i4 > 0 && z3) {
            for (int i14 = 0; i14 < size; i14++) {
                a aVar2 = (a) mr0Var3.B1.get(i14);
                if (i2 == 0) {
                    aVar2.g(i3 - aVar2.f());
                } else {
                    aVar2.g(i3 - aVar2.e());
                }
            }
        }
        o60 o60Var6 = o60Var2;
        int i15 = t1;
        int i16 = 0;
        int i17 = v1;
        int i18 = w1;
        int i19 = u1;
        o60 o60Var7 = o60Var5;
        o60 o60Var8 = o60Var4;
        o60 o60Var9 = o60Var3;
        int i20 = 0;
        for (int i21 = 0; i21 < size; i21++) {
            a aVar3 = (a) mr0Var3.B1.get(i21);
            if (i2 == 0) {
                if (i21 < size - 1) {
                    o60Var7 = ((a) mr0Var3.B1.get(i21 + 1)).b.Q;
                    i15 = 0;
                } else {
                    o60Var7 = mr0Var3.S;
                    i15 = mr0Var3.t1();
                }
                o60 o60Var10 = aVar3.b.S;
                int i22 = i20;
                aVar3.j(i2, o60Var6, o60Var9, o60Var8, o60Var7, i19, i18, i17, i15, i3);
                int max = Math.max(i16, aVar3.f());
                int e = aVar3.e() + i22;
                if (i21 > 0) {
                    e += mr0Var3.v1;
                }
                i20 = e;
                i16 = max;
                o60Var9 = o60Var10;
                i18 = 0;
            } else {
                int i23 = i16;
                int i24 = i20;
                if (i21 < size - 1) {
                    o60Var = ((a) mr0Var3.B1.get(i21 + 1)).b.P;
                    i17 = 0;
                } else {
                    o60Var = mr0Var3.R;
                    i17 = mr0Var3.v1();
                }
                o60Var8 = o60Var;
                o60 o60Var11 = aVar3.b.R;
                aVar3.j(i2, o60Var6, o60Var9, o60Var8, o60Var7, i19, i18, i17, i15, i3);
                int f = aVar3.f() + i23;
                int max2 = Math.max(i24, aVar3.e());
                if (i21 > 0) {
                    f += mr0Var3.u1;
                }
                int i25 = f;
                i20 = max2;
                i16 = i25;
                i19 = 0;
                o60Var6 = o60Var11;
            }
        }
        iArr[0] = i16;
        iArr[1] = i20;
    }

    private void j2(v60[] v60VarArr, int i, int i2, int i3, int[] iArr) {
        a aVar;
        if (i == 0) {
            return;
        }
        if (this.B1.size() == 0) {
            aVar = new a(i2, this.P, this.Q, this.R, this.S, i3);
            this.B1.add(aVar);
        } else {
            a aVar2 = (a) this.B1.get(0);
            aVar2.c();
            aVar2.j(i2, this.P, this.Q, this.R, this.S, u1(), w1(), v1(), t1(), i3);
            aVar = aVar2;
        }
        for (int i4 = 0; i4 < i; i4++) {
            aVar.b(v60VarArr[i4]);
        }
        iArr[0] = aVar.f();
        iArr[1] = aVar.e();
    }

    public void A2(int i) {
        this.v1 = i;
    }

    public void B2(int i) {
        this.j1 = i;
    }

    public void C2(int i) {
        this.y1 = i;
    }

    @Override // defpackage.v60
    public void g(xb1 xb1Var, boolean z) {
        super.g(xb1Var, z);
        boolean z2 = L() != null && ((w60) L()).K1();
        int i = this.y1;
        if (i != 0) {
            if (i == 1) {
                int size = this.B1.size();
                int i2 = 0;
                while (i2 < size) {
                    ((a) this.B1.get(i2)).d(z2, i2, i2 == size + (-1));
                    i2++;
                }
            } else if (i == 2) {
                e2(z2);
            }
        } else if (this.B1.size() > 0) {
            ((a) this.B1.get(0)).d(z2, 0, true);
        }
        B1(false);
    }

    public void k2(float f) {
        this.q1 = f;
    }

    public void l2(int i) {
        this.k1 = i;
    }

    @Override // defpackage.yz0, defpackage.v60
    public void m(v60 v60Var, HashMap hashMap) {
        super.m(v60Var, hashMap);
        mr0 mr0Var = (mr0) v60Var;
        this.i1 = mr0Var.i1;
        this.j1 = mr0Var.j1;
        this.k1 = mr0Var.k1;
        this.l1 = mr0Var.l1;
        this.m1 = mr0Var.m1;
        this.n1 = mr0Var.n1;
        this.o1 = mr0Var.o1;
        this.p1 = mr0Var.p1;
        this.q1 = mr0Var.q1;
        this.r1 = mr0Var.r1;
        this.s1 = mr0Var.s1;
        this.t1 = mr0Var.t1;
        this.u1 = mr0Var.u1;
        this.v1 = mr0Var.v1;
        this.w1 = mr0Var.w1;
        this.x1 = mr0Var.x1;
        this.y1 = mr0Var.y1;
        this.z1 = mr0Var.z1;
        this.A1 = mr0Var.A1;
    }

    public void m2(float f) {
        this.r1 = f;
    }

    public void n2(int i) {
        this.l1 = i;
    }

    public void o2(int i) {
        this.w1 = i;
    }

    public void p2(float f) {
        this.o1 = f;
    }

    public void q2(int i) {
        this.u1 = i;
    }

    public void r2(int i) {
        this.i1 = i;
    }

    public void s2(float f) {
        this.s1 = f;
    }

    public void t2(int i) {
        this.m1 = i;
    }

    public void u2(float f) {
        this.t1 = f;
    }

    public void v2(int i) {
        this.n1 = i;
    }

    public void w2(int i) {
        this.z1 = i;
    }

    @Override // defpackage.id3
    public void x1(int i, int i2, int i3, int i4) {
        int i5;
        v60[] v60VarArr;
        if (this.U0 > 0 && !z1()) {
            C1(0, 0);
            B1(false);
            return;
        }
        int u1 = u1();
        int v1 = v1();
        int w1 = w1();
        int t1 = t1();
        int[] iArr = new int[2];
        int i6 = (i2 - u1) - v1;
        int i7 = this.A1;
        if (i7 == 1) {
            i6 = (i4 - w1) - t1;
        }
        int i8 = i6;
        if (i7 == 0) {
            if (this.i1 == -1) {
                this.i1 = 0;
            }
            if (this.j1 == -1) {
                this.j1 = 0;
            }
        } else {
            if (this.i1 == -1) {
                this.i1 = 0;
            }
            if (this.j1 == -1) {
                this.j1 = 0;
            }
        }
        v60[] v60VarArr2 = this.T0;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            i5 = this.U0;
            if (i9 >= i5) {
                break;
            }
            if (this.T0[i9].T() == 8) {
                i10++;
            }
            i9++;
        }
        if (i10 > 0) {
            v60[] v60VarArr3 = new v60[i5 - i10];
            int i11 = 0;
            i5 = 0;
            while (i11 < this.U0) {
                v60 v60Var = this.T0[i11];
                v60[] v60VarArr4 = v60VarArr3;
                if (v60Var.T() != 8) {
                    v60VarArr4[i5] = v60Var;
                    i5++;
                }
                i11++;
                v60VarArr3 = v60VarArr4;
            }
            v60VarArr = v60VarArr3;
        } else {
            v60VarArr = v60VarArr2;
        }
        int i12 = i5;
        this.F1 = v60VarArr;
        this.G1 = i12;
        int i13 = this.y1;
        if (i13 == 0) {
            j2(v60VarArr, i12, this.A1, i8, iArr);
        } else if (i13 == 1) {
            i2(v60VarArr, i12, this.A1, i8, iArr);
        } else if (i13 == 2) {
            h2(v60VarArr, i12, this.A1, i8, iArr);
        }
        int i14 = iArr[0] + u1 + v1;
        int i15 = iArr[1] + w1 + t1;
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
        C1(i14, i15);
        f1(i14);
        G0(i15);
        B1(this.U0 > 0);
    }

    public void x2(int i) {
        this.A1 = i;
    }

    public void y2(int i) {
        this.x1 = i;
    }

    public void z2(float f) {
        this.p1 = f;
    }
}
