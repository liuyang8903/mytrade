package defpackage;

import defpackage.v60;
import defpackage.zc;
import java.util.HashSet;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class id3 extends yz0 {
    private int V0 = 0;
    private int W0 = 0;
    private int X0 = 0;
    private int Y0 = 0;
    private int Z0 = 0;
    private int a1 = 0;
    private int b1 = 0;
    private int c1 = 0;
    private boolean d1 = false;
    private int e1 = 0;
    private int f1 = 0;
    protected zc.a g1 = new zc.a();
    zc.b h1 = null;

    public boolean A1() {
        return this.d1;
    }

    protected void B1(boolean z) {
        this.d1 = z;
    }

    public void C1(int i, int i2) {
        this.e1 = i;
        this.f1 = i2;
    }

    public void D1(int i) {
        this.X0 = i;
        this.V0 = i;
        this.Y0 = i;
        this.W0 = i;
        this.Z0 = i;
        this.a1 = i;
    }

    public void E1(int i) {
        this.W0 = i;
    }

    public void F1(int i) {
        this.a1 = i;
    }

    public void G1(int i) {
        this.X0 = i;
        this.b1 = i;
    }

    public void H1(int i) {
        this.Y0 = i;
        this.c1 = i;
    }

    public void I1(int i) {
        this.Z0 = i;
        this.b1 = i;
        this.c1 = i;
    }

    public void J1(int i) {
        this.V0 = i;
    }

    @Override // defpackage.yz0, defpackage.wz0
    public void c(w60 w60Var) {
        p1();
    }

    public void o1(boolean z) {
        int i = this.Z0;
        if (i > 0 || this.a1 > 0) {
            if (z) {
                this.b1 = this.a1;
                this.c1 = i;
            } else {
                this.b1 = i;
                this.c1 = this.a1;
            }
        }
    }

    public void p1() {
        for (int i = 0; i < this.U0; i++) {
            v60 v60Var = this.T0[i];
            if (v60Var != null) {
                v60Var.P0(true);
            }
        }
    }

    public boolean q1(HashSet hashSet) {
        for (int i = 0; i < this.U0; i++) {
            if (hashSet.contains(this.T0[i])) {
                return true;
            }
        }
        return false;
    }

    public int r1() {
        return this.f1;
    }

    public int s1() {
        return this.e1;
    }

    public int t1() {
        return this.W0;
    }

    public int u1() {
        return this.b1;
    }

    public int v1() {
        return this.c1;
    }

    public int w1() {
        return this.V0;
    }

    public abstract void x1(int i, int i2, int i3, int i4);

    protected void y1(v60 v60Var, v60.b bVar, int i, v60.b bVar2, int i2) {
        while (this.h1 == null && L() != null) {
            this.h1 = ((w60) L()).D1();
        }
        zc.a aVar = this.g1;
        aVar.a = bVar;
        aVar.b = bVar2;
        aVar.c = i;
        aVar.d = i2;
        this.h1.b(v60Var, aVar);
        v60Var.f1(this.g1.e);
        v60Var.G0(this.g1.f);
        v60Var.F0(this.g1.h);
        v60Var.v0(this.g1.g);
    }

    protected boolean z1() {
        v60 v60Var = this.b0;
        zc.b D1 = v60Var != null ? ((w60) v60Var).D1() : null;
        if (D1 == null) {
            return false;
        }
        for (int i = 0; i < this.U0; i++) {
            v60 v60Var2 = this.T0[i];
            if (v60Var2 != null && !(v60Var2 instanceof ry0)) {
                v60.b v = v60Var2.v(0);
                v60.b v2 = v60Var2.v(1);
                v60.b bVar = v60.b.MATCH_CONSTRAINT;
                if (v != bVar || v60Var2.v == 1 || v2 != bVar || v60Var2.w == 1) {
                    if (v == bVar) {
                        v = v60.b.WRAP_CONTENT;
                    }
                    if (v2 == bVar) {
                        v2 = v60.b.WRAP_CONTENT;
                    }
                    zc.a aVar = this.g1;
                    aVar.a = v;
                    aVar.b = v2;
                    aVar.c = v60Var2.U();
                    this.g1.d = v60Var2.y();
                    D1.b(v60Var2, this.g1);
                    v60Var2.f1(this.g1.e);
                    v60Var2.G0(this.g1.f);
                    v60Var2.v0(this.g1.g);
                }
            }
        }
        return true;
    }
}
