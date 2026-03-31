package defpackage;

import defpackage.o60;
import defpackage.v60;
import java.util.HashMap;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class xb extends yz0 {
    private int V0 = 0;
    private boolean W0 = true;
    private int X0 = 0;
    boolean Y0 = false;

    @Override // defpackage.v60
    public void g(xb1 xb1Var, boolean z) {
        o60[] o60VarArr;
        boolean z2;
        int i;
        int i2;
        int i3;
        o60[] o60VarArr2 = this.X;
        o60VarArr2[0] = this.P;
        o60VarArr2[2] = this.Q;
        o60VarArr2[1] = this.R;
        o60VarArr2[3] = this.S;
        int i4 = 0;
        while (true) {
            o60VarArr = this.X;
            if (i4 >= o60VarArr.length) {
                break;
            }
            o60 o60Var = o60VarArr[i4];
            o60Var.i = xb1Var.q(o60Var);
            i4++;
        }
        int i5 = this.V0;
        if (i5 < 0 || i5 >= 4) {
            return;
        }
        o60 o60Var2 = o60VarArr[i5];
        if (!this.Y0) {
            o1();
        }
        if (this.Y0) {
            this.Y0 = false;
            int i6 = this.V0;
            if (i6 == 0 || i6 == 1) {
                xb1Var.f(this.P.i, this.g0);
                xb1Var.f(this.R.i, this.g0);
                return;
            } else {
                if (i6 == 2 || i6 == 3) {
                    xb1Var.f(this.Q.i, this.h0);
                    xb1Var.f(this.S.i, this.h0);
                    return;
                }
                return;
            }
        }
        for (int i7 = 0; i7 < this.U0; i7++) {
            v60 v60Var = this.T0[i7];
            if ((this.W0 || v60Var.h()) && ((((i2 = this.V0) == 0 || i2 == 1) && v60Var.B() == v60.b.MATCH_CONSTRAINT && v60Var.P.f != null && v60Var.R.f != null) || (((i3 = this.V0) == 2 || i3 == 3) && v60Var.R() == v60.b.MATCH_CONSTRAINT && v60Var.Q.f != null && v60Var.S.f != null))) {
                z2 = true;
                break;
            }
        }
        z2 = false;
        boolean z3 = this.P.l() || this.R.l();
        boolean z4 = this.Q.l() || this.S.l();
        int i8 = !(!z2 && (((i = this.V0) == 0 && z3) || ((i == 2 && z4) || ((i == 1 && z3) || (i == 3 && z4))))) ? 4 : 5;
        for (int i9 = 0; i9 < this.U0; i9++) {
            v60 v60Var2 = this.T0[i9];
            if (this.W0 || v60Var2.h()) {
                xr2 q = xb1Var.q(v60Var2.X[this.V0]);
                o60[] o60VarArr3 = v60Var2.X;
                int i10 = this.V0;
                o60 o60Var3 = o60VarArr3[i10];
                o60Var3.i = q;
                o60 o60Var4 = o60Var3.f;
                int i11 = (o60Var4 == null || o60Var4.d != this) ? 0 : o60Var3.g;
                if (i10 == 0 || i10 == 2) {
                    xb1Var.i(o60Var2.i, q, this.X0 - i11, z2);
                } else {
                    xb1Var.g(o60Var2.i, q, this.X0 + i11, z2);
                }
                xb1Var.e(o60Var2.i, q, this.X0 + i11, i8);
            }
        }
        int i12 = this.V0;
        if (i12 == 0) {
            xb1Var.e(this.R.i, this.P.i, 0, 8);
            xb1Var.e(this.P.i, this.b0.R.i, 0, 4);
            xb1Var.e(this.P.i, this.b0.P.i, 0, 0);
            return;
        }
        if (i12 == 1) {
            xb1Var.e(this.P.i, this.R.i, 0, 8);
            xb1Var.e(this.P.i, this.b0.P.i, 0, 4);
            xb1Var.e(this.P.i, this.b0.R.i, 0, 0);
        } else if (i12 == 2) {
            xb1Var.e(this.S.i, this.Q.i, 0, 8);
            xb1Var.e(this.Q.i, this.b0.S.i, 0, 4);
            xb1Var.e(this.Q.i, this.b0.Q.i, 0, 0);
        } else if (i12 == 3) {
            xb1Var.e(this.Q.i, this.S.i, 0, 8);
            xb1Var.e(this.Q.i, this.b0.Q.i, 0, 4);
            xb1Var.e(this.Q.i, this.b0.S.i, 0, 0);
        }
    }

    @Override // defpackage.v60
    public boolean h() {
        return true;
    }

    @Override // defpackage.v60
    public boolean l0() {
        return this.Y0;
    }

    @Override // defpackage.yz0, defpackage.v60
    public void m(v60 v60Var, HashMap hashMap) {
        super.m(v60Var, hashMap);
        xb xbVar = (xb) v60Var;
        this.V0 = xbVar.V0;
        this.W0 = xbVar.W0;
        this.X0 = xbVar.X0;
    }

    @Override // defpackage.v60
    public boolean m0() {
        return this.Y0;
    }

    public boolean o1() {
        int i;
        int i2;
        int i3;
        boolean z = true;
        int i4 = 0;
        while (true) {
            i = this.U0;
            if (i4 >= i) {
                break;
            }
            v60 v60Var = this.T0[i4];
            if ((this.W0 || v60Var.h()) && ((((i2 = this.V0) == 0 || i2 == 1) && !v60Var.l0()) || (((i3 = this.V0) == 2 || i3 == 3) && !v60Var.m0()))) {
                z = false;
            }
            i4++;
        }
        if (!z || i <= 0) {
            return false;
        }
        int i5 = 0;
        boolean z2 = false;
        for (int i6 = 0; i6 < this.U0; i6++) {
            v60 v60Var2 = this.T0[i6];
            if (this.W0 || v60Var2.h()) {
                if (!z2) {
                    int i7 = this.V0;
                    if (i7 == 0) {
                        i5 = v60Var2.p(o60.b.LEFT).e();
                    } else if (i7 == 1) {
                        i5 = v60Var2.p(o60.b.RIGHT).e();
                    } else if (i7 == 2) {
                        i5 = v60Var2.p(o60.b.TOP).e();
                    } else if (i7 == 3) {
                        i5 = v60Var2.p(o60.b.BOTTOM).e();
                    }
                    z2 = true;
                }
                int i8 = this.V0;
                if (i8 == 0) {
                    i5 = Math.min(i5, v60Var2.p(o60.b.LEFT).e());
                } else if (i8 == 1) {
                    i5 = Math.max(i5, v60Var2.p(o60.b.RIGHT).e());
                } else if (i8 == 2) {
                    i5 = Math.min(i5, v60Var2.p(o60.b.TOP).e());
                } else if (i8 == 3) {
                    i5 = Math.max(i5, v60Var2.p(o60.b.BOTTOM).e());
                }
            }
        }
        int i9 = i5 + this.X0;
        int i10 = this.V0;
        if (i10 == 0 || i10 == 1) {
            A0(i9, i9);
        } else {
            D0(i9, i9);
        }
        this.Y0 = true;
        return true;
    }

    public boolean p1() {
        return this.W0;
    }

    public int q1() {
        return this.V0;
    }

    public int r1() {
        return this.X0;
    }

    public int s1() {
        int i = this.V0;
        if (i == 0 || i == 1) {
            return 0;
        }
        return (i == 2 || i == 3) ? 1 : -1;
    }

    protected void t1() {
        for (int i = 0; i < this.U0; i++) {
            v60 v60Var = this.T0[i];
            if (this.W0 || v60Var.h()) {
                int i2 = this.V0;
                if (i2 == 0 || i2 == 1) {
                    v60Var.N0(0, true);
                } else if (i2 == 2 || i2 == 3) {
                    v60Var.N0(1, true);
                }
            }
        }
    }

    @Override // defpackage.v60
    public String toString() {
        String str = "[Barrier] " + u() + " {";
        for (int i = 0; i < this.U0; i++) {
            v60 v60Var = this.T0[i];
            if (i > 0) {
                str = str + ", ";
            }
            str = str + v60Var.u();
        }
        return str + "}";
    }

    public void u1(boolean z) {
        this.W0 = z;
    }

    public void v1(int i) {
        this.V0 = i;
    }

    public void w1(int i) {
        this.X0 = i;
    }
}
