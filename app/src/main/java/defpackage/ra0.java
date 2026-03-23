package defpackage;

import android.os.SystemClock;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ra0 implements q00 {
    private static final ra0 a = new ra0();

    private ra0() {
    }

    public static q00 d() {
        return a;
    }

    @Override // defpackage.q00
    public final long a() {
        return System.currentTimeMillis();
    }

    @Override // defpackage.q00
    public final long b() {
        return SystemClock.elapsedRealtime();
    }

    @Override // defpackage.q00
    public final long c() {
        return System.nanoTime();
    }
}
