package defpackage;

import defpackage.o50;
import java.util.HashMap;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class tb extends lv0 {
    private int I0 = 0;
    private boolean J0 = true;
    private int K0 = 0;

    public boolean L0() {
        return this.J0;
    }

    public int M0() {
        return this.I0;
    }

    public int N0() {
        return this.K0;
    }

    protected void O0() {
        for (int i = 0; i < this.H0; i++) {
            o50 o50Var = this.G0[i];
            int i2 = this.I0;
            if (i2 == 0 || i2 == 1) {
                o50Var.p0(0, true);
            } else if (i2 == 2 || i2 == 3) {
                o50Var.p0(1, true);
            }
        }
    }

    public void P0(boolean z) {
        this.J0 = z;
    }

    public void Q0(int i) {
        this.I0 = i;
    }

    public void R0(int i) {
        this.K0 = i;
    }

    @Override // defpackage.o50
    public void f(y61 y61Var) {
        h50[] h50VarArr;
        boolean z;
        int i;
        int i2;
        int i3;
        h50[] h50VarArr2 = this.L;
        h50VarArr2[0] = this.D;
        h50VarArr2[2] = this.E;
        h50VarArr2[1] = this.F;
        h50VarArr2[3] = this.G;
        int i4 = 0;
        while (true) {
            h50VarArr = this.L;
            if (i4 >= h50VarArr.length) {
                break;
            }
            h50 h50Var = h50VarArr[i4];
            h50Var.g = y61Var.q(h50Var);
            i4++;
        }
        int i5 = this.I0;
        if (i5 < 0 || i5 >= 4) {
            return;
        }
        h50 h50Var2 = h50VarArr[i5];
        for (int i6 = 0; i6 < this.H0; i6++) {
            o50 o50Var = this.G0[i6];
            if ((this.J0 || o50Var.g()) && ((((i2 = this.I0) == 0 || i2 == 1) && o50Var.z() == o50.b.MATCH_CONSTRAINT && o50Var.D.d != null && o50Var.F.d != null) || (((i3 = this.I0) == 2 || i3 == 3) && o50Var.N() == o50.b.MATCH_CONSTRAINT && o50Var.E.d != null && o50Var.G.d != null))) {
                z = true;
                break;
            }
        }
        z = false;
        boolean z2 = this.D.i() || this.F.i();
        boolean z3 = this.E.i() || this.G.i();
        int i7 = !(!z && (((i = this.I0) == 0 && z2) || ((i == 2 && z3) || ((i == 1 && z2) || (i == 3 && z3))))) ? 4 : 5;
        for (int i8 = 0; i8 < this.H0; i8++) {
            o50 o50Var2 = this.G0[i8];
            if (this.J0 || o50Var2.g()) {
                pg2 q = y61Var.q(o50Var2.L[this.I0]);
                h50[] h50VarArr3 = o50Var2.L;
                int i9 = this.I0;
                h50 h50Var3 = h50VarArr3[i9];
                h50Var3.g = q;
                h50 h50Var4 = h50Var3.d;
                int i10 = (h50Var4 == null || h50Var4.b != this) ? 0 : h50Var3.e;
                if (i9 == 0 || i9 == 2) {
                    y61Var.i(h50Var2.g, q, this.K0 - i10, z);
                } else {
                    y61Var.g(h50Var2.g, q, this.K0 + i10, z);
                }
                y61Var.e(h50Var2.g, q, this.K0 + i10, i7);
            }
        }
        int i11 = this.I0;
        if (i11 == 0) {
            y61Var.e(this.F.g, this.D.g, 0, 8);
            y61Var.e(this.D.g, this.P.F.g, 0, 4);
            y61Var.e(this.D.g, this.P.D.g, 0, 0);
            return;
        }
        if (i11 == 1) {
            y61Var.e(this.D.g, this.F.g, 0, 8);
            y61Var.e(this.D.g, this.P.D.g, 0, 4);
            y61Var.e(this.D.g, this.P.F.g, 0, 0);
        } else if (i11 == 2) {
            y61Var.e(this.G.g, this.E.g, 0, 8);
            y61Var.e(this.E.g, this.P.G.g, 0, 4);
            y61Var.e(this.E.g, this.P.E.g, 0, 0);
        } else if (i11 == 3) {
            y61Var.e(this.E.g, this.G.g, 0, 8);
            y61Var.e(this.E.g, this.P.E.g, 0, 4);
            y61Var.e(this.E.g, this.P.G.g, 0, 0);
        }
    }

    @Override // defpackage.o50
    public boolean g() {
        return true;
    }

    @Override // defpackage.lv0, defpackage.o50
    public void l(o50 o50Var, HashMap hashMap) {
        super.l(o50Var, hashMap);
        tb tbVar = (tb) o50Var;
        this.I0 = tbVar.I0;
        this.J0 = tbVar.J0;
        this.K0 = tbVar.K0;
    }

    @Override // defpackage.o50
    public String toString() {
        String str = "[Barrier] " + s() + " {";
        for (int i = 0; i < this.H0; i++) {
            o50 o50Var = this.G0[i];
            if (i > 0) {
                str = str + ", ";
            }
            str = str + o50Var.s();
        }
        return str + "}";
    }
}
