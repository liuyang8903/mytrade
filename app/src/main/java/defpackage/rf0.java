package defpackage;

import defpackage.te0;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class rf0 extends te0 {
    public int m;

    public rf0(zd3 zd3Var) {
        super(zd3Var);
        if (zd3Var instanceof c11) {
            this.e = te0.a.HORIZONTAL_DIMENSION;
        } else {
            this.e = te0.a.VERTICAL_DIMENSION;
        }
    }

    @Override // defpackage.te0
    public void d(int i) {
        if (this.j) {
            return;
        }
        this.j = true;
        this.g = i;
        for (je0 je0Var : this.k) {
            je0Var.a(je0Var);
        }
    }
}
