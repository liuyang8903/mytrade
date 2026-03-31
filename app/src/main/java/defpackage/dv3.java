package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class dv3 extends Thread {
    private final WeakReference m;
    private final long n;
    final CountDownLatch o = new CountDownLatch(1);
    boolean p = false;

    public dv3(z3 z3Var, long j) {
        this.m = new WeakReference(z3Var);
        this.n = j;
        start();
    }

    private final void a() {
        z3 z3Var = (z3) this.m.get();
        if (z3Var != null) {
            z3Var.c();
            this.p = true;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            if (this.o.await(this.n, TimeUnit.MILLISECONDS)) {
                return;
            }
            a();
        } catch (InterruptedException unused) {
            a();
        }
    }
}
