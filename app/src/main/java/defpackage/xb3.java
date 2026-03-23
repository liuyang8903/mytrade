package defpackage;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class xb3 implements cc3 {
    private final CountDownLatch a = new CountDownLatch(1);

    /* synthetic */ xb3(ub3 ub3Var) {
    }

    @Override // defpackage.xq1
    public final void a(Object obj) {
        this.a.countDown();
    }

    public final void b() {
        this.a.await();
    }

    @Override // defpackage.gq1
    public final void c() {
        this.a.countDown();
    }

    @Override // defpackage.nq1
    public final void d(Exception exc) {
        this.a.countDown();
    }

    public final boolean e(long j, TimeUnit timeUnit) {
        return this.a.await(j, timeUnit);
    }
}
