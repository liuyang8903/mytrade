package defpackage;

import defpackage.v60;
import java.util.ArrayList;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ak {
    protected v60 a;
    protected v60 b;
    protected v60 c;
    protected v60 d;
    protected v60 e;
    protected v60 f;
    protected v60 g;
    protected ArrayList h;
    protected int i;
    protected int j;
    protected float k = 0.0f;
    int l;
    int m;
    int n;
    boolean o;
    private int p;
    private boolean q;
    protected boolean r;
    protected boolean s;
    protected boolean t;
    protected boolean u;
    private boolean v;

    public ak(v60 v60Var, int i, boolean z) {
        this.a = v60Var;
        this.p = i;
        this.q = z;
    }

    private void b() {
        int i = this.p * 2;
        v60 v60Var = this.a;
        this.o = true;
        v60 v60Var2 = v60Var;
        boolean z = false;
        while (!z) {
            this.i++;
            v60[] v60VarArr = v60Var.N0;
            int i2 = this.p;
            v60 v60Var3 = null;
            v60VarArr[i2] = null;
            v60Var.M0[i2] = null;
            if (v60Var.T() != 8) {
                this.l++;
                v60.b v = v60Var.v(this.p);
                v60.b bVar = v60.b.MATCH_CONSTRAINT;
                if (v != bVar) {
                    this.m += v60Var.F(this.p);
                }
                int f = this.m + v60Var.X[i].f();
                this.m = f;
                int i3 = i + 1;
                this.m = f + v60Var.X[i3].f();
                int f2 = this.n + v60Var.X[i].f();
                this.n = f2;
                this.n = f2 + v60Var.X[i3].f();
                if (this.b == null) {
                    this.b = v60Var;
                }
                this.d = v60Var;
                v60.b[] bVarArr = v60Var.a0;
                int i4 = this.p;
                if (bVarArr[i4] == bVar) {
                    int i5 = v60Var.x[i4];
                    if (i5 == 0 || i5 == 3 || i5 == 2) {
                        this.j++;
                        float f3 = v60Var.L0[i4];
                        if (f3 > 0.0f) {
                            this.k += f3;
                        }
                        if (c(v60Var, i4)) {
                            if (f3 < 0.0f) {
                                this.r = true;
                            } else {
                                this.s = true;
                            }
                            if (this.h == null) {
                                this.h = new ArrayList();
                            }
                            this.h.add(v60Var);
                        }
                        if (this.f == null) {
                            this.f = v60Var;
                        }
                        v60 v60Var4 = this.g;
                        if (v60Var4 != null) {
                            v60Var4.M0[this.p] = v60Var;
                        }
                        this.g = v60Var;
                    }
                    if (this.p == 0) {
                        if (v60Var.v != 0) {
                            this.o = false;
                        } else if (v60Var.y != 0 || v60Var.z != 0) {
                            this.o = false;
                        }
                    } else if (v60Var.w != 0) {
                        this.o = false;
                    } else if (v60Var.B != 0 || v60Var.C != 0) {
                        this.o = false;
                    }
                    if (v60Var.e0 != 0.0f) {
                        this.o = false;
                        this.u = true;
                    }
                }
            }
            if (v60Var2 != v60Var) {
                v60Var2.N0[this.p] = v60Var;
            }
            o60 o60Var = v60Var.X[i + 1].f;
            if (o60Var != null) {
                v60 v60Var5 = o60Var.d;
                o60 o60Var2 = v60Var5.X[i].f;
                if (o60Var2 != null && o60Var2.d == v60Var) {
                    v60Var3 = v60Var5;
                }
            }
            if (v60Var3 == null) {
                v60Var3 = v60Var;
                z = true;
            }
            v60Var2 = v60Var;
            v60Var = v60Var3;
        }
        v60 v60Var6 = this.b;
        if (v60Var6 != null) {
            this.m -= v60Var6.X[i].f();
        }
        v60 v60Var7 = this.d;
        if (v60Var7 != null) {
            this.m -= v60Var7.X[i + 1].f();
        }
        this.c = v60Var;
        if (this.p == 0 && this.q) {
            this.e = v60Var;
        } else {
            this.e = this.a;
        }
        this.t = this.s && this.r;
    }

    private static boolean c(v60 v60Var, int i) {
        if (v60Var.T() == 8 || v60Var.a0[i] != v60.b.MATCH_CONSTRAINT) {
            return false;
        }
        int i2 = v60Var.x[i];
        return i2 == 0 || i2 == 3;
    }

    public void a() {
        if (!this.v) {
            b();
        }
        this.v = true;
    }
}
