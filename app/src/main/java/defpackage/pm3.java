package defpackage;

import defpackage.v5;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class pm3 implements Runnable {
    final /* synthetic */ qm3 m;

    pm3(qm3 qm3Var) {
        this.m = qm3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v5.f fVar;
        v5.f fVar2;
        rm3 rm3Var = this.m.a;
        fVar = rm3Var.f;
        fVar2 = rm3Var.f;
        fVar.d(fVar2.getClass().getName().concat(" disconnecting because it was signed out."));
    }
}
