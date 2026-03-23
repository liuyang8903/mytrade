package defpackage;

import defpackage.o50;
import defpackage.rc;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Arrays;
import net.metaquotes.channels.ChatMessage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class p50 extends b03 {
    int M0;
    int N0;
    int O0;
    int P0;
    rc H0 = new rc(this);
    public sc0 I0 = new sc0(this);
    protected rc.b J0 = null;
    private boolean K0 = false;
    protected y61 L0 = new y61();
    int Q0 = 0;
    int R0 = 0;
    ij[] S0 = new ij[4];
    ij[] T0 = new ij[4];
    public boolean U0 = false;
    public boolean V0 = false;
    public boolean W0 = false;
    public int X0 = 0;
    public int Y0 = 0;
    private int Z0 = 263;
    public boolean a1 = false;
    private boolean b1 = false;
    private boolean c1 = false;
    int d1 = 0;

    private void R0(o50 o50Var) {
        int i = this.Q0 + 1;
        ij[] ijVarArr = this.T0;
        if (i >= ijVarArr.length) {
            this.T0 = (ij[]) Arrays.copyOf(ijVarArr, ijVarArr.length * 2);
        }
        this.T0[this.Q0] = new ij(o50Var, 0, c1());
        this.Q0++;
    }

    private void S0(o50 o50Var) {
        int i = this.R0 + 1;
        ij[] ijVarArr = this.S0;
        if (i >= ijVarArr.length) {
            this.S0 = (ij[]) Arrays.copyOf(ijVarArr, ijVarArr.length * 2);
        }
        this.S0[this.R0] = new ij(o50Var, 1, c1());
        this.R0++;
    }

    private void g1() {
        this.Q0 = 0;
        this.R0 = 0;
    }

    @Override // defpackage.o50
    public void J0(boolean z, boolean z2) {
        super.J0(z, z2);
        int size = this.G0.size();
        for (int i = 0; i < size; i++) {
            ((o50) this.G0.get(i)).J0(z, z2);
        }
    }

    @Override // defpackage.b03
    public void M0() {
        char c;
        boolean z;
        this.U = 0;
        this.V = 0;
        int max = Math.max(0, Q());
        int max2 = Math.max(0, w());
        this.b1 = false;
        this.c1 = false;
        boolean z2 = f1(64) || f1(ChatMessage.IS_IMAGE);
        y61 y61Var = this.L0;
        y61Var.g = false;
        y61Var.h = false;
        if (this.Z0 != 0 && z2) {
            y61Var.h = true;
        }
        o50.b[] bVarArr = this.O;
        o50.b bVar = bVarArr[1];
        o50.b bVar2 = bVarArr[0];
        ArrayList arrayList = this.G0;
        o50.b z3 = z();
        o50.b bVar3 = o50.b.WRAP_CONTENT;
        boolean z4 = z3 == bVar3 || N() == bVar3;
        g1();
        int size = this.G0.size();
        for (int i = 0; i < size; i++) {
            o50 o50Var = (o50) this.G0.get(i);
            if (o50Var instanceof b03) {
                ((b03) o50Var).M0();
            }
        }
        int i2 = 0;
        boolean z5 = true;
        boolean z6 = false;
        while (z5) {
            int i3 = i2 + 1;
            try {
                this.L0.D();
                g1();
                m(this.L0);
                for (int i4 = 0; i4 < size; i4++) {
                    ((o50) this.G0.get(i4)).m(this.L0);
                }
                z5 = Q0(this.L0);
                if (z5) {
                    this.L0.z();
                }
                c = 0;
            } catch (Exception e) {
                e.printStackTrace();
                PrintStream printStream = System.out;
                StringBuilder sb = new StringBuilder();
                c = 0;
                sb.append("EXCEPTION : ");
                sb.append(e);
                printStream.println(sb.toString());
            }
            if (z5) {
                k1(this.L0, wr1.a);
            } else {
                K0(this.L0);
                for (int i5 = 0; i5 < size; i5++) {
                    ((o50) this.G0.get(i5)).K0(this.L0);
                }
            }
            if (z4 && i3 < 8 && wr1.a[2]) {
                int i6 = 0;
                int i7 = 0;
                for (int i8 = 0; i8 < size; i8++) {
                    o50 o50Var2 = (o50) this.G0.get(i8);
                    i6 = Math.max(i6, o50Var2.U + o50Var2.Q());
                    i7 = Math.max(i7, o50Var2.V + o50Var2.w());
                }
                int max3 = Math.max(this.b0, i6);
                int max4 = Math.max(this.c0, i7);
                o50.b bVar4 = o50.b.WRAP_CONTENT;
                if (bVar2 != bVar4 || Q() >= max3) {
                    z = false;
                } else {
                    F0(max3);
                    this.O[c] = bVar4;
                    z = true;
                    z6 = true;
                }
                if (bVar == bVar4 && w() < max4) {
                    i0(max4);
                    this.O[1] = bVar4;
                    z = true;
                    z6 = true;
                }
            } else {
                z = false;
            }
            int max5 = Math.max(this.b0, Q());
            if (max5 > Q()) {
                F0(max5);
                this.O[c] = o50.b.FIXED;
                z = true;
                z6 = true;
            }
            int max6 = Math.max(this.c0, w());
            if (max6 > w()) {
                i0(max6);
                this.O[1] = o50.b.FIXED;
                z = true;
                z6 = true;
            }
            if (!z6) {
                o50.b bVar5 = this.O[c];
                o50.b bVar6 = o50.b.WRAP_CONTENT;
                if (bVar5 == bVar6 && max > 0 && Q() > max) {
                    this.b1 = true;
                    this.O[c] = o50.b.FIXED;
                    F0(max);
                    z = true;
                    z6 = true;
                }
                if (this.O[1] == bVar6 && max2 > 0 && w() > max2) {
                    this.c1 = true;
                    this.O[1] = o50.b.FIXED;
                    i0(max2);
                    z5 = true;
                    z6 = true;
                    i2 = i3;
                }
            }
            z5 = z;
            i2 = i3;
        }
        this.G0 = arrayList;
        if (z6) {
            o50.b[] bVarArr2 = this.O;
            bVarArr2[0] = bVar2;
            bVarArr2[1] = bVar;
        }
        b0(this.L0.v());
    }

    void P0(o50 o50Var, int i) {
        if (i == 0) {
            R0(o50Var);
        } else if (i == 1) {
            S0(o50Var);
        }
    }

    public boolean Q0(y61 y61Var) {
        f(y61Var);
        int size = this.G0.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            o50 o50Var = (o50) this.G0.get(i);
            o50Var.p0(0, false);
            o50Var.p0(1, false);
            if (o50Var instanceof tb) {
                z = true;
            }
        }
        if (z) {
            for (int i2 = 0; i2 < size; i2++) {
                o50 o50Var2 = (o50) this.G0.get(i2);
                if (o50Var2 instanceof tb) {
                    ((tb) o50Var2).O0();
                }
            }
        }
        for (int i3 = 0; i3 < size; i3++) {
            o50 o50Var3 = (o50) this.G0.get(i3);
            if (o50Var3.e()) {
                o50Var3.f(y61Var);
            }
        }
        for (int i4 = 0; i4 < size; i4++) {
            o50 o50Var4 = (o50) this.G0.get(i4);
            if (o50Var4 instanceof p50) {
                o50.b[] bVarArr = o50Var4.O;
                o50.b bVar = bVarArr[0];
                o50.b bVar2 = bVarArr[1];
                o50.b bVar3 = o50.b.WRAP_CONTENT;
                if (bVar == bVar3) {
                    o50Var4.m0(o50.b.FIXED);
                }
                if (bVar2 == bVar3) {
                    o50Var4.B0(o50.b.FIXED);
                }
                o50Var4.f(y61Var);
                if (bVar == bVar3) {
                    o50Var4.m0(bVar);
                }
                if (bVar2 == bVar3) {
                    o50Var4.B0(bVar2);
                }
            } else {
                wr1.a(this, y61Var, o50Var4);
                if (!o50Var4.e()) {
                    o50Var4.f(y61Var);
                }
            }
        }
        if (this.Q0 > 0) {
            hj.a(this, y61Var, 0);
        }
        if (this.R0 > 0) {
            hj.a(this, y61Var, 1);
        }
        return true;
    }

    public boolean T0(boolean z) {
        return this.I0.f(z);
    }

    public boolean U0(boolean z) {
        return this.I0.g(z);
    }

    public boolean V0(boolean z, int i) {
        return this.I0.h(z, i);
    }

    public rc.b W0() {
        return this.J0;
    }

    public int X0() {
        return this.Z0;
    }

    public boolean Y0() {
        return false;
    }

    @Override // defpackage.b03, defpackage.o50
    public void Z() {
        this.L0.D();
        this.M0 = 0;
        this.O0 = 0;
        this.N0 = 0;
        this.P0 = 0;
        this.a1 = false;
        super.Z();
    }

    public void Z0() {
        this.I0.j();
    }

    public void a1() {
        this.I0.k();
    }

    public boolean b1() {
        return this.c1;
    }

    public boolean c1() {
        return this.K0;
    }

    public boolean d1() {
        return this.b1;
    }

    public long e1(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        this.M0 = i8;
        this.N0 = i9;
        return this.H0.d(this, i, i8, i9, i2, i3, i4, i5, i6, i7);
    }

    public boolean f1(int i) {
        return (this.Z0 & i) == i;
    }

    public void h1(rc.b bVar) {
        this.J0 = bVar;
        this.I0.n(bVar);
    }

    public void i1(int i) {
        this.Z0 = i;
        y61.r = wr1.b(i, ChatMessage.NOT_SENT);
    }

    public void j1(boolean z) {
        this.K0 = z;
    }

    public void k1(y61 y61Var, boolean[] zArr) {
        zArr[2] = false;
        K0(y61Var);
        int size = this.G0.size();
        for (int i = 0; i < size; i++) {
            ((o50) this.G0.get(i)).K0(y61Var);
        }
    }

    public void l1() {
        this.H0.e(this);
    }
}
