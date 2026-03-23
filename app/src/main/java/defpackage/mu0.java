package defpackage;

import defpackage.h50;
import defpackage.o50;
import java.util.HashMap;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class mu0 extends o50 {
    protected float G0 = -1.0f;
    protected int H0 = -1;
    protected int I0 = -1;
    private h50 J0 = this.E;
    private int K0 = 0;
    private int L0 = 0;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[h50.b.values().length];
            a = iArr;
            try {
                iArr[h50.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[h50.b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[h50.b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[h50.b.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[h50.b.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[h50.b.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[h50.b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[h50.b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[h50.b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public mu0() {
        this.M.clear();
        this.M.add(this.J0);
        int length = this.L.length;
        for (int i = 0; i < length; i++) {
            this.L[i] = this.J0;
        }
    }

    @Override // defpackage.o50
    public void K0(y61 y61Var) {
        if (H() == null) {
            return;
        }
        int x = y61Var.x(this.J0);
        if (this.K0 == 1) {
            G0(x);
            H0(0);
            i0(H().w());
            F0(0);
            return;
        }
        G0(0);
        H0(x);
        F0(H().Q());
        i0(0);
    }

    public int L0() {
        return this.K0;
    }

    public int M0() {
        return this.H0;
    }

    public int N0() {
        return this.I0;
    }

    public float O0() {
        return this.G0;
    }

    public void P0(int i) {
        if (i > -1) {
            this.G0 = -1.0f;
            this.H0 = i;
            this.I0 = -1;
        }
    }

    public void Q0(int i) {
        if (i > -1) {
            this.G0 = -1.0f;
            this.H0 = -1;
            this.I0 = i;
        }
    }

    public void R0(float f) {
        if (f > -1.0f) {
            this.G0 = f;
            this.H0 = -1;
            this.I0 = -1;
        }
    }

    public void S0(int i) {
        if (this.K0 == i) {
            return;
        }
        this.K0 = i;
        this.M.clear();
        if (this.K0 == 1) {
            this.J0 = this.D;
        } else {
            this.J0 = this.E;
        }
        this.M.add(this.J0);
        int length = this.L.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.L[i2] = this.J0;
        }
    }

    @Override // defpackage.o50
    public void f(y61 y61Var) {
        p50 p50Var = (p50) H();
        if (p50Var == null) {
            return;
        }
        h50 n = p50Var.n(h50.b.LEFT);
        h50 n2 = p50Var.n(h50.b.RIGHT);
        o50 o50Var = this.P;
        boolean z = o50Var != null && o50Var.O[0] == o50.b.WRAP_CONTENT;
        if (this.K0 == 0) {
            n = p50Var.n(h50.b.TOP);
            n2 = p50Var.n(h50.b.BOTTOM);
            o50 o50Var2 = this.P;
            z = o50Var2 != null && o50Var2.O[1] == o50.b.WRAP_CONTENT;
        }
        if (this.H0 != -1) {
            pg2 q = y61Var.q(this.J0);
            y61Var.e(q, y61Var.q(n), this.H0, 8);
            if (z) {
                y61Var.h(y61Var.q(n2), q, 0, 5);
                return;
            }
            return;
        }
        if (this.I0 == -1) {
            if (this.G0 != -1.0f) {
                y61Var.d(y61.s(y61Var, y61Var.q(this.J0), y61Var.q(n2), this.G0));
                return;
            }
            return;
        }
        pg2 q2 = y61Var.q(this.J0);
        pg2 q3 = y61Var.q(n2);
        y61Var.e(q2, q3, -this.I0, 8);
        if (z) {
            y61Var.h(q2, y61Var.q(n), 0, 5);
            y61Var.h(q3, q2, 0, 5);
        }
    }

    @Override // defpackage.o50
    public boolean g() {
        return true;
    }

    @Override // defpackage.o50
    public void l(o50 o50Var, HashMap hashMap) {
        super.l(o50Var, hashMap);
        mu0 mu0Var = (mu0) o50Var;
        this.G0 = mu0Var.G0;
        this.H0 = mu0Var.H0;
        this.I0 = mu0Var.I0;
        S0(mu0Var.K0);
    }

    @Override // defpackage.o50
    public h50 n(h50.b bVar) {
        switch (a.a[bVar.ordinal()]) {
            case 1:
            case 2:
                if (this.K0 == 1) {
                    return this.J0;
                }
                break;
            case 3:
            case 4:
                if (this.K0 == 0) {
                    return this.J0;
                }
                break;
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
        }
        throw new AssertionError(bVar.name());
    }
}
