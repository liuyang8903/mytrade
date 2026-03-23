package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract class ni3 implements Runnable {
    final long m;
    final long n;
    final boolean o;
    final /* synthetic */ gj3 p;

    ni3(gj3 gj3Var, boolean z) {
        this.p = gj3Var;
        this.m = gj3Var.b.a();
        this.n = gj3Var.b.b();
        this.o = z;
    }

    abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        z = this.p.g;
        if (z) {
            b();
            return;
        }
        try {
            a();
        } catch (Exception e) {
            this.p.h(e, false, this.o);
            b();
        }
    }

    protected void b() {
    }
}
