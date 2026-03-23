package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class k63 implements Runnable {
    final /* synthetic */ int m;
    final /* synthetic */ n63 n;

    k63(n63 n63Var, int i) {
        this.n = n63Var;
        this.m = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.n.l(this.m);
    }
}
