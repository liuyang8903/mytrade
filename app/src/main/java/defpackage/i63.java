package defpackage;

import defpackage.mb;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class i63 implements mb.a {
    final /* synthetic */ vt0 a;

    i63(vt0 vt0Var) {
        this.a = vt0Var;
    }

    @Override // mb.a
    public final void a(boolean z) {
        vt0 vt0Var = this.a;
        vt0Var.n.sendMessage(vt0Var.n.obtainMessage(1, Boolean.valueOf(z)));
    }
}
