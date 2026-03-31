package defpackage;

import defpackage.we2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class cf2 extends z71 {
    private final oj q;

    public cf2(oj ojVar) {
        this.q = ojVar;
    }

    @Override // defpackage.z71
    public boolean w() {
        return false;
    }

    @Override // defpackage.z71
    public void x(Throwable th) {
        Object n0 = v().n0();
        if (n0 instanceof f40) {
            oj ojVar = this.q;
            we2.a aVar = we2.n;
            ojVar.resumeWith(we2.b(bf2.a(((f40) n0).a)));
        } else {
            oj ojVar2 = this.q;
            we2.a aVar2 = we2.n;
            ojVar2.resumeWith(we2.b(f81.h(n0)));
        }
    }
}
