package defpackage;

import android.os.SystemClock;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class pc0 implements j10 {
    private static final pc0 a = new pc0();

    private pc0() {
    }

    public static j10 d() {
        return a;
    }

    @Override // defpackage.j10
    public final long a() {
        return System.currentTimeMillis();
    }

    @Override // defpackage.j10
    public final long b() {
        return SystemClock.elapsedRealtime();
    }

    @Override // defpackage.j10
    public final long c() {
        return System.nanoTime();
    }
}
