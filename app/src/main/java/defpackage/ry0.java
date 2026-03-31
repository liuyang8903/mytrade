package defpackage;

import defpackage.o60;
import defpackage.v60;
import java.util.HashMap;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ry0 extends v60 {
    protected float T0 = -1.0f;
    protected int U0 = -1;
    protected int V0 = -1;
    private o60 W0 = this.Q;
    private int X0 = 0;
    private int Y0 = 0;
    private boolean Z0;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[o60.b.values().length];
            a = iArr;
            try {
                iArr[o60.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[o60.b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[o60.b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[o60.b.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[o60.b.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[o60.b.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[o60.b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[o60.b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[o60.b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public ry0() {
        this.Y.clear();
        this.Y.add(this.W0);
        int length = this.X.length;
        for (int i = 0; i < length; i++) {
            this.X[i] = this.W0;
        }
    }

    @Override // defpackage.v60
    public void g(xb1 xb1Var, boolean z) {
        w60 w60Var = (w60) L();
        if (w60Var == null) {
            return;
        }
        o60 p = w60Var.p(o60.b.LEFT);
        o60 p2 = w60Var.p(o60.b.RIGHT);
        v60 v60Var = this.b0;
        boolean z2 = v60Var != null && v60Var.a0[0] == v60.b.WRAP_CONTENT;
        if (this.X0 == 0) {
            p = w60Var.p(o60.b.TOP);
            p2 = w60Var.p(o60.b.BOTTOM);
            v60 v60Var2 = this.b0;
            z2 = v60Var2 != null && v60Var2.a0[1] == v60.b.WRAP_CONTENT;
        }
        if (this.Z0 && this.W0.n()) {
            xr2 q = xb1Var.q(this.W0);
            xb1Var.f(q, this.W0.e());
            if (this.U0 != -1) {
                if (z2) {
                    xb1Var.h(xb1Var.q(p2), q, 0, 5);
                }
            } else if (this.V0 != -1 && z2) {
                xr2 q2 = xb1Var.q(p2);
                xb1Var.h(q, xb1Var.q(p), 0, 5);
                xb1Var.h(q2, q, 0, 5);
            }
            this.Z0 = false;
            return;
        }
        if (this.U0 != -1) {
            xr2 q3 = xb1Var.q(this.W0);
            xb1Var.e(q3, xb1Var.q(p), this.U0, 8);
            if (z2) {
                xb1Var.h(xb1Var.q(p2), q3, 0, 5);
                return;
            }
            return;
        }
        if (this.V0 == -1) {
            if (this.T0 != -1.0f) {
                xb1Var.d(xb1.s(xb1Var, xb1Var.q(this.W0), xb1Var.q(p2), this.T0));
                return;
            }
            return;
        }
        xr2 q4 = xb1Var.q(this.W0);
        xr2 q5 = xb1Var.q(p2);
        xb1Var.e(q4, q5, -this.V0, 8);
        if (z2) {
            xb1Var.h(q4, xb1Var.q(p), 0, 5);
            xb1Var.h(q5, q4, 0, 5);
        }
    }

    @Override // defpackage.v60
    public boolean h() {
        return true;
    }

    @Override // defpackage.v60
    public boolean l0() {
        return this.Z0;
    }

    @Override // defpackage.v60
    public void l1(xb1 xb1Var, boolean z) {
        if (L() == null) {
            return;
        }
        int x = xb1Var.x(this.W0);
        if (this.X0 == 1) {
            h1(x);
            i1(0);
            G0(L().y());
            f1(0);
            return;
        }
        h1(0);
        i1(x);
        f1(L().U());
        G0(0);
    }

    @Override // defpackage.v60
    public void m(v60 v60Var, HashMap hashMap) {
        super.m(v60Var, hashMap);
        ry0 ry0Var = (ry0) v60Var;
        this.T0 = ry0Var.T0;
        this.U0 = ry0Var.U0;
        this.V0 = ry0Var.V0;
        v1(ry0Var.X0);
    }

    @Override // defpackage.v60
    public boolean m0() {
        return this.Z0;
    }

    public o60 m1() {
        return this.W0;
    }

    public int n1() {
        return this.X0;
    }

    public int o1() {
        return this.U0;
    }

    @Override // defpackage.v60
    public o60 p(o60.b bVar) {
        int i = a.a[bVar.ordinal()];
        if (i == 1 || i == 2) {
            if (this.X0 == 1) {
                return this.W0;
            }
            return null;
        }
        if ((i == 3 || i == 4) && this.X0 == 0) {
            return this.W0;
        }
        return null;
    }

    public int p1() {
        return this.V0;
    }

    public float q1() {
        return this.T0;
    }

    public void r1(int i) {
        this.W0.t(i);
        this.Z0 = true;
    }

    public void s1(int i) {
        if (i > -1) {
            this.T0 = -1.0f;
            this.U0 = i;
            this.V0 = -1;
        }
    }

    public void t1(int i) {
        if (i > -1) {
            this.T0 = -1.0f;
            this.U0 = -1;
            this.V0 = i;
        }
    }

    public void u1(float f) {
        if (f > -1.0f) {
            this.T0 = f;
            this.U0 = -1;
            this.V0 = -1;
        }
    }

    public void v1(int i) {
        if (this.X0 == i) {
            return;
        }
        this.X0 = i;
        this.Y.clear();
        if (this.X0 == 1) {
            this.W0 = this.P;
        } else {
            this.W0 = this.Q;
        }
        this.Y.add(this.W0);
        int length = this.X.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.X[i2] = this.W0;
        }
    }
}
