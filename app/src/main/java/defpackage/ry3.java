package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class ry3 implements Runnable {
    final long m;
    final long n;
    final boolean o;
    final /* synthetic */ kz3 p;

    ry3(kz3 kz3Var, boolean z) {
        this.p = kz3Var;
        this.m = kz3Var.b.a();
        this.n = kz3Var.b.b();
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
