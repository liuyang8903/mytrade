package defpackage;

import com.google.android.gms.common.internal.RootTelemetryConfiguration;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class zf2 {
    private static zf2 b;
    private static final RootTelemetryConfiguration c = new RootTelemetryConfiguration(0, false, false, 0, 0);
    private RootTelemetryConfiguration a;

    private zf2() {
    }

    public static synchronized zf2 b() {
        zf2 zf2Var;
        synchronized (zf2.class) {
            try {
                if (b == null) {
                    b = new zf2();
                }
                zf2Var = b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zf2Var;
    }

    public RootTelemetryConfiguration a() {
        return this.a;
    }

    public final synchronized void c(RootTelemetryConfiguration rootTelemetryConfiguration) {
        if (rootTelemetryConfiguration == null) {
            this.a = c;
            return;
        }
        RootTelemetryConfiguration rootTelemetryConfiguration2 = this.a;
        if (rootTelemetryConfiguration2 == null || rootTelemetryConfiguration2.q0() < rootTelemetryConfiguration.q0()) {
            this.a = rootTelemetryConfiguration;
        }
    }
}
