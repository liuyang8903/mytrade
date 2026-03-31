package defpackage;

import defpackage.te0;
import java.util.Iterator;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class xz0 extends zd3 {
    public xz0(v60 v60Var) {
        super(v60Var);
    }

    private void q(te0 te0Var) {
        this.h.k.add(te0Var);
        te0Var.l.add(this.h);
    }

    @Override // defpackage.zd3, defpackage.je0
    public void a(je0 je0Var) {
        xb xbVar = (xb) this.b;
        int q1 = xbVar.q1();
        Iterator it = this.h.l.iterator();
        int i = 0;
        int i2 = -1;
        while (it.hasNext()) {
            int i3 = ((te0) it.next()).g;
            if (i2 == -1 || i3 < i2) {
                i2 = i3;
            }
            if (i < i3) {
                i = i3;
            }
        }
        if (q1 == 0 || q1 == 2) {
            this.h.d(i2 + xbVar.r1());
        } else {
            this.h.d(i + xbVar.r1());
        }
    }

    @Override // defpackage.zd3
    void d() {
        v60 v60Var = this.b;
        if (v60Var instanceof xb) {
            this.h.b = true;
            xb xbVar = (xb) v60Var;
            int q1 = xbVar.q1();
            boolean p1 = xbVar.p1();
            int i = 0;
            if (q1 == 0) {
                this.h.e = te0.a.LEFT;
                while (i < xbVar.U0) {
                    v60 v60Var2 = xbVar.T0[i];
                    if (p1 || v60Var2.T() != 8) {
                        te0 te0Var = v60Var2.e.h;
                        te0Var.k.add(this.h);
                        this.h.l.add(te0Var);
                    }
                    i++;
                }
                q(this.b.e.h);
                q(this.b.e.i);
                return;
            }
            if (q1 == 1) {
                this.h.e = te0.a.RIGHT;
                while (i < xbVar.U0) {
                    v60 v60Var3 = xbVar.T0[i];
                    if (p1 || v60Var3.T() != 8) {
                        te0 te0Var2 = v60Var3.e.i;
                        te0Var2.k.add(this.h);
                        this.h.l.add(te0Var2);
                    }
                    i++;
                }
                q(this.b.e.h);
                q(this.b.e.i);
                return;
            }
            if (q1 == 2) {
                this.h.e = te0.a.TOP;
                while (i < xbVar.U0) {
                    v60 v60Var4 = xbVar.T0[i];
                    if (p1 || v60Var4.T() != 8) {
                        te0 te0Var3 = v60Var4.f.h;
                        te0Var3.k.add(this.h);
                        this.h.l.add(te0Var3);
                    }
                    i++;
                }
                q(this.b.f.h);
                q(this.b.f.i);
                return;
            }
            if (q1 != 3) {
                return;
            }
            this.h.e = te0.a.BOTTOM;
            while (i < xbVar.U0) {
                v60 v60Var5 = xbVar.T0[i];
                if (p1 || v60Var5.T() != 8) {
                    te0 te0Var4 = v60Var5.f.i;
                    te0Var4.k.add(this.h);
                    this.h.l.add(te0Var4);
                }
                i++;
            }
            q(this.b.f.h);
            q(this.b.f.i);
        }
    }

    @Override // defpackage.zd3
    public void e() {
        v60 v60Var = this.b;
        if (v60Var instanceof xb) {
            int q1 = ((xb) v60Var).q1();
            if (q1 == 0 || q1 == 1) {
                this.b.h1(this.h.g);
            } else {
                this.b.i1(this.h.g);
            }
        }
    }

    @Override // defpackage.zd3
    void f() {
        this.c = null;
        this.h.c();
    }

    @Override // defpackage.zd3
    boolean m() {
        return false;
    }
}
