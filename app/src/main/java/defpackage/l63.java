package defpackage;

import defpackage.u5;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class l63 implements Runnable {
    final /* synthetic */ m63 m;

    l63(m63 m63Var) {
        this.m = m63Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u5.f fVar;
        u5.f fVar2;
        n63 n63Var = this.m.a;
        fVar = n63Var.f;
        fVar2 = n63Var.f;
        fVar.d(fVar2.getClass().getName().concat(" disconnecting because it was signed out."));
    }
}
