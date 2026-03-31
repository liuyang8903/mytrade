package defpackage;

import defpackage.jm2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class s62 extends gk implements t62 {
    public s62(f90 f90Var, ek ekVar) {
        super(f90Var, ekVar, true, true);
    }

    @Override // defpackage.g
    protected void W0(Throwable th, boolean z) {
        if (a1().m(th) || z) {
            return;
        }
        q90.a(getContext(), th);
    }

    @Override // defpackage.g, defpackage.e81, defpackage.p71
    public boolean b() {
        return super.b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.g
    /* renamed from: b1, reason: merged with bridge method [inline-methods] */
    public void X0(b83 b83Var) {
        jm2.a.a(a1(), null, 1, null);
    }

    @Override // defpackage.t62
    public /* bridge */ /* synthetic */ jm2 w() {
        return Z0();
    }
}
