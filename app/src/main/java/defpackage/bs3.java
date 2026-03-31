package defpackage;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class bs3 implements gs3 {
    private final CountDownLatch a = new CountDownLatch(1);

    /* synthetic */ bs3(yr3 yr3Var) {
    }

    @Override // defpackage.yy1
    public final void a(Object obj) {
        this.a.countDown();
    }

    public final void b() {
        this.a.await();
    }

    @Override // defpackage.hy1
    public final void c() {
        this.a.countDown();
    }

    @Override // defpackage.oy1
    public final void d(Exception exc) {
        this.a.countDown();
    }

    public final boolean e(long j, TimeUnit timeUnit) {
        return this.a.await(j, timeUnit);
    }
}
