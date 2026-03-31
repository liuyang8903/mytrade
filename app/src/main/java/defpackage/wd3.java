package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class wd3 extends v60 {
    public ArrayList T0 = new ArrayList();

    public void a(v60 v60Var) {
        this.T0.add(v60Var);
        if (v60Var.L() != null) {
            ((wd3) v60Var.L()).o1(v60Var);
        }
        v60Var.X0(this);
    }

    public ArrayList m1() {
        return this.T0;
    }

    public abstract void n1();

    public void o1(v60 v60Var) {
        this.T0.remove(v60Var);
        v60Var.r0();
    }

    public void p1() {
        this.T0.clear();
    }

    @Override // defpackage.v60
    public void r0() {
        this.T0.clear();
        super.r0();
    }

    @Override // defpackage.v60
    public void u0(qi qiVar) {
        super.u0(qiVar);
        int size = this.T0.size();
        for (int i = 0; i < size; i++) {
            ((v60) this.T0.get(i)).u0(qiVar);
        }
    }
}
