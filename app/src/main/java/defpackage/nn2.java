package defpackage;

import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class nn2 {
    public static final String a = gm2.e("kotlinx.coroutines.scheduler.default.name", "DefaultDispatcher");
    public static final long b;
    public static final int c;
    public static final int d;
    public static final long e;
    public static e92 f;
    public static final en2 g;
    public static final en2 h;

    static {
        long f2;
        int e2;
        int e3;
        long f3;
        f2 = im2.f("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 0L, 0L, 12, null);
        b = f2;
        e2 = im2.e("kotlinx.coroutines.scheduler.core.pool.size", z22.a(gm2.a(), 2), 1, 0, 8, null);
        c = e2;
        e3 = im2.e("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4, null);
        d = e3;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f3 = im2.f("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 0L, 0L, 12, null);
        e = timeUnit.toNanos(f3);
        f = pi1.a;
        g = new fn2(0);
        h = new fn2(1);
    }
}
