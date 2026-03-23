package defpackage;

import defpackage.o50;
import java.util.ArrayList;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ij {
    protected o50 a;
    protected o50 b;
    protected o50 c;
    protected o50 d;
    protected o50 e;
    protected o50 f;
    protected o50 g;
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

    public ij(o50 o50Var, int i, boolean z) {
        this.a = o50Var;
        this.p = i;
        this.q = z;
    }

    private void b() {
        int i = this.p * 2;
        o50 o50Var = this.a;
        this.o = true;
        o50 o50Var2 = o50Var;
        boolean z = false;
        while (!z) {
            this.i++;
            o50[] o50VarArr = o50Var.C0;
            int i2 = this.p;
            o50 o50Var3 = null;
            o50VarArr[i2] = null;
            o50Var.B0[i2] = null;
            if (o50Var.P() != 8) {
                this.l++;
                o50.b t = o50Var.t(this.p);
                o50.b bVar = o50.b.MATCH_CONSTRAINT;
                if (t != bVar) {
                    this.m += o50Var.B(this.p);
                }
                int c = this.m + o50Var.L[i].c();
                this.m = c;
                int i3 = i + 1;
                this.m = c + o50Var.L[i3].c();
                int c2 = this.n + o50Var.L[i].c();
                this.n = c2;
                this.n = c2 + o50Var.L[i3].c();
                if (this.b == null) {
                    this.b = o50Var;
                }
                this.d = o50Var;
                o50.b[] bVarArr = o50Var.O;
                int i4 = this.p;
                if (bVarArr[i4] == bVar) {
                    int i5 = o50Var.n[i4];
                    if (i5 == 0 || i5 == 3 || i5 == 2) {
                        this.j++;
                        float f = o50Var.A0[i4];
                        if (f > 0.0f) {
                            this.k += f;
                        }
                        if (c(o50Var, i4)) {
                            if (f < 0.0f) {
                                this.r = true;
                            } else {
                                this.s = true;
                            }
                            if (this.h == null) {
                                this.h = new ArrayList();
                            }
                            this.h.add(o50Var);
                        }
                        if (this.f == null) {
                            this.f = o50Var;
                        }
                        o50 o50Var4 = this.g;
                        if (o50Var4 != null) {
                            o50Var4.B0[this.p] = o50Var;
                        }
                        this.g = o50Var;
                    }
                    if (this.p == 0) {
                        if (o50Var.l != 0) {
                            this.o = false;
                        } else if (o50Var.o != 0 || o50Var.p != 0) {
                            this.o = false;
                        }
                    } else if (o50Var.m != 0) {
                        this.o = false;
                    } else if (o50Var.r != 0 || o50Var.s != 0) {
                        this.o = false;
                    }
                    if (o50Var.S != 0.0f) {
                        this.o = false;
                        this.u = true;
                    }
                }
            }
            if (o50Var2 != o50Var) {
                o50Var2.C0[this.p] = o50Var;
            }
            h50 h50Var = o50Var.L[i + 1].d;
            if (h50Var != null) {
                o50 o50Var5 = h50Var.b;
                h50 h50Var2 = o50Var5.L[i].d;
                if (h50Var2 != null && h50Var2.b == o50Var) {
                    o50Var3 = o50Var5;
                }
            }
            if (o50Var3 == null) {
                o50Var3 = o50Var;
                z = true;
            }
            o50Var2 = o50Var;
            o50Var = o50Var3;
        }
        o50 o50Var6 = this.b;
        if (o50Var6 != null) {
            this.m -= o50Var6.L[i].c();
        }
        o50 o50Var7 = this.d;
        if (o50Var7 != null) {
            this.m -= o50Var7.L[i + 1].c();
        }
        this.c = o50Var;
        if (this.p == 0 && this.q) {
            this.e = o50Var;
        } else {
            this.e = this.a;
        }
        this.t = this.s && this.r;
    }

    private static boolean c(o50 o50Var, int i) {
        if (o50Var.P() == 8 || o50Var.O[i] != o50.b.MATCH_CONSTRAINT) {
            return false;
        }
        int i2 = o50Var.n[i];
        return i2 == 0 || i2 == 3;
    }

    public void a() {
        if (!this.v) {
            b();
        }
        this.v = true;
    }
}
