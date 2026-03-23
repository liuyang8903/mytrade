package defpackage;

import defpackage.o50;
import defpackage.rc;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class nz2 extends lv0 {
    private int I0 = 0;
    private int J0 = 0;
    private int K0 = 0;
    private int L0 = 0;
    private int M0 = 0;
    private int N0 = 0;
    private int O0 = 0;
    private int P0 = 0;
    private boolean Q0 = false;
    private int R0 = 0;
    private int S0 = 0;
    protected rc.a T0 = new rc.a();
    rc.b U0 = null;

    public void L0(boolean z) {
        int i = this.M0;
        if (i > 0 || this.N0 > 0) {
            if (z) {
                this.O0 = this.N0;
                this.P0 = i;
            } else {
                this.O0 = i;
                this.P0 = this.N0;
            }
        }
    }

    public void M0() {
        for (int i = 0; i < this.H0; i++) {
            o50 o50Var = this.G0[i];
            if (o50Var != null) {
                o50Var.r0(true);
            }
        }
    }

    public int N0() {
        return this.S0;
    }

    public int O0() {
        return this.R0;
    }

    public int P0() {
        return this.J0;
    }

    public int Q0() {
        return this.O0;
    }

    public int R0() {
        return this.P0;
    }

    public int S0() {
        return this.I0;
    }

    public abstract void T0(int i, int i2, int i3, int i4);

    protected void U0(o50 o50Var, o50.b bVar, int i, o50.b bVar2, int i2) {
        while (this.U0 == null && H() != null) {
            this.U0 = ((p50) H()).W0();
        }
        rc.a aVar = this.T0;
        aVar.a = bVar;
        aVar.b = bVar2;
        aVar.c = i;
        aVar.d = i2;
        this.U0.b(o50Var, aVar);
        o50Var.F0(this.T0.e);
        o50Var.i0(this.T0.f);
        o50Var.h0(this.T0.h);
        o50Var.c0(this.T0.g);
    }

    protected boolean V0() {
        o50 o50Var = this.P;
        rc.b W0 = o50Var != null ? ((p50) o50Var).W0() : null;
        if (W0 == null) {
            return false;
        }
        for (int i = 0; i < this.H0; i++) {
            o50 o50Var2 = this.G0[i];
            if (o50Var2 != null && !(o50Var2 instanceof mu0)) {
                o50.b t = o50Var2.t(0);
                o50.b t2 = o50Var2.t(1);
                o50.b bVar = o50.b.MATCH_CONSTRAINT;
                if (t != bVar || o50Var2.l == 1 || t2 != bVar || o50Var2.m == 1) {
                    if (t == bVar) {
                        t = o50.b.WRAP_CONTENT;
                    }
                    if (t2 == bVar) {
                        t2 = o50.b.WRAP_CONTENT;
                    }
                    rc.a aVar = this.T0;
                    aVar.a = t;
                    aVar.b = t2;
                    aVar.c = o50Var2.Q();
                    this.T0.d = o50Var2.w();
                    W0.b(o50Var2, this.T0);
                    o50Var2.F0(this.T0.e);
                    o50Var2.i0(this.T0.f);
                    o50Var2.c0(this.T0.g);
                }
            }
        }
        return true;
    }

    public boolean W0() {
        return this.Q0;
    }

    protected void X0(boolean z) {
        this.Q0 = z;
    }

    public void Y0(int i, int i2) {
        this.R0 = i;
        this.S0 = i2;
    }

    public void Z0(int i) {
        this.K0 = i;
        this.I0 = i;
        this.L0 = i;
        this.J0 = i;
        this.M0 = i;
        this.N0 = i;
    }

    public void a1(int i) {
        this.J0 = i;
    }

    public void b1(int i) {
        this.N0 = i;
    }

    @Override // defpackage.lv0, defpackage.jv0
    public void c(p50 p50Var) {
        M0();
    }

    public void c1(int i) {
        this.K0 = i;
        this.O0 = i;
    }

    public void d1(int i) {
        this.L0 = i;
        this.P0 = i;
    }

    public void e1(int i) {
        this.M0 = i;
        this.O0 = i;
        this.P0 = i;
    }

    public void f1(int i) {
        this.I0 = i;
    }
}
