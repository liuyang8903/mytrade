package defpackage;

import defpackage.tc0;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class pd0 extends tc0 {
    public int m;

    public pd0(c03 c03Var) {
        super(c03Var);
        if (c03Var instanceof pw0) {
            this.e = tc0.a.HORIZONTAL_DIMENSION;
        } else {
            this.e = tc0.a.VERTICAL_DIMENSION;
        }
    }

    @Override // defpackage.tc0
    public void d(int i) {
        if (this.j) {
            return;
        }
        this.j = true;
        this.g = i;
        for (nc0 nc0Var : this.k) {
            nc0Var.a(nc0Var);
        }
    }
}
