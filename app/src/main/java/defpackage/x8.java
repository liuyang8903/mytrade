package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class x8 {
    private final AtomicInteger a;

    public x8(int i) {
        this.a = new AtomicInteger(i);
    }

    public final int a() {
        return this.a.decrementAndGet();
    }

    public final int b() {
        return this.a.get();
    }

    public final int c() {
        return this.a.getAndIncrement();
    }

    public final int d() {
        return this.a.incrementAndGet();
    }
}
