package defpackage;

import defpackage.tc0;
import java.util.Iterator;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class kv0 extends c03 {
    public kv0(o50 o50Var) {
        super(o50Var);
    }

    private void q(tc0 tc0Var) {
        this.h.k.add(tc0Var);
        tc0Var.l.add(this.h);
    }

    @Override // defpackage.c03, defpackage.nc0
    public void a(nc0 nc0Var) {
        tb tbVar = (tb) this.b;
        int M0 = tbVar.M0();
        Iterator it = this.h.l.iterator();
        int i = 0;
        int i2 = -1;
        while (it.hasNext()) {
            int i3 = ((tc0) it.next()).g;
            if (i2 == -1 || i3 < i2) {
                i2 = i3;
            }
            if (i < i3) {
                i = i3;
            }
        }
        if (M0 == 0 || M0 == 2) {
            this.h.d(i2 + tbVar.N0());
        } else {
            this.h.d(i + tbVar.N0());
        }
    }

    @Override // defpackage.c03
    void d() {
        o50 o50Var = this.b;
        if (o50Var instanceof tb) {
            this.h.b = true;
            tb tbVar = (tb) o50Var;
            int M0 = tbVar.M0();
            boolean L0 = tbVar.L0();
            int i = 0;
            if (M0 == 0) {
                this.h.e = tc0.a.LEFT;
                while (i < tbVar.H0) {
                    o50 o50Var2 = tbVar.G0[i];
                    if (L0 || o50Var2.P() != 8) {
                        tc0 tc0Var = o50Var2.e.h;
                        tc0Var.k.add(this.h);
                        this.h.l.add(tc0Var);
                    }
                    i++;
                }
                q(this.b.e.h);
                q(this.b.e.i);
                return;
            }
            if (M0 == 1) {
                this.h.e = tc0.a.RIGHT;
                while (i < tbVar.H0) {
                    o50 o50Var3 = tbVar.G0[i];
                    if (L0 || o50Var3.P() != 8) {
                        tc0 tc0Var2 = o50Var3.e.i;
                        tc0Var2.k.add(this.h);
                        this.h.l.add(tc0Var2);
                    }
                    i++;
                }
                q(this.b.e.h);
                q(this.b.e.i);
                return;
            }
            if (M0 == 2) {
                this.h.e = tc0.a.TOP;
                while (i < tbVar.H0) {
                    o50 o50Var4 = tbVar.G0[i];
                    if (L0 || o50Var4.P() != 8) {
                        tc0 tc0Var3 = o50Var4.f.h;
                        tc0Var3.k.add(this.h);
                        this.h.l.add(tc0Var3);
                    }
                    i++;
                }
                q(this.b.f.h);
                q(this.b.f.i);
                return;
            }
            if (M0 != 3) {
                return;
            }
            this.h.e = tc0.a.BOTTOM;
            while (i < tbVar.H0) {
                o50 o50Var5 = tbVar.G0[i];
                if (L0 || o50Var5.P() != 8) {
                    tc0 tc0Var4 = o50Var5.f.i;
                    tc0Var4.k.add(this.h);
                    this.h.l.add(tc0Var4);
                }
                i++;
            }
            q(this.b.f.h);
            q(this.b.f.i);
        }
    }

    @Override // defpackage.c03
    public void e() {
        o50 o50Var = this.b;
        if (o50Var instanceof tb) {
            int M0 = ((tb) o50Var).M0();
            if (M0 == 0 || M0 == 1) {
                this.b.G0(this.h.g);
            } else {
                this.b.H0(this.h.g);
            }
        }
    }

    @Override // defpackage.c03
    void f() {
        this.c = null;
        this.h.c();
    }

    @Override // defpackage.c03
    boolean m() {
        return false;
    }
}
