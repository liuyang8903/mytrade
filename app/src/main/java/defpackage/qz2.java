package defpackage;

import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class qz2 {
    public static final String a = ly2.e("kotlinx.coroutines.scheduler.default.name", "DefaultDispatcher");
    public static final long b;
    public static final int c;
    public static final int d;
    public static final long e;
    public static vj2 f;

    static {
        long f2;
        int e2;
        int e3;
        long f3;
        f2 = ny2.f("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 0L, 0L, 12, null);
        b = f2;
        e2 = ny2.e("kotlinx.coroutines.scheduler.core.pool.size", jc2.a(ly2.a(), 2), 1, 0, 8, null);
        c = e2;
        e3 = ny2.e("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4, null);
        d = e3;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f3 = ny2.f("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 0L, 0L, 12, null);
        e = timeUnit.toNanos(f3);
        f = xo1.a;
    }

    public static final fz2 b(Runnable runnable, long j, boolean z) {
        return new nz2(runnable, j, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String c(boolean z) {
        return z ? "Blocking" : "Non-blocking";
    }
}
