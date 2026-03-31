package defpackage;

import defpackage.we2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class df2 extends z71 {
    private final s80 q;

    public df2(s80 s80Var) {
        this.q = s80Var;
    }

    @Override // defpackage.z71
    public boolean w() {
        return false;
    }

    @Override // defpackage.z71
    public void x(Throwable th) {
        s80 s80Var = this.q;
        we2.a aVar = we2.n;
        s80Var.resumeWith(we2.b(b83.a));
    }
}
