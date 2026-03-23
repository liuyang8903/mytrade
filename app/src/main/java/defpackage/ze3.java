package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class ze3 extends Thread {
    private final WeakReference m;
    private final long n;
    final CountDownLatch o = new CountDownLatch(1);
    boolean p = false;

    public ze3(f4 f4Var, long j) {
        this.m = new WeakReference(f4Var);
        this.n = j;
        start();
    }

    private final void a() {
        f4 f4Var = (f4) this.m.get();
        if (f4Var != null) {
            f4Var.c();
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
