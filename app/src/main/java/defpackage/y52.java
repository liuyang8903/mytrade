package defpackage;

import com.google.android.gms.common.internal.RootTelemetryConfiguration;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class y52 {
    private static y52 b;
    private static final RootTelemetryConfiguration c = new RootTelemetryConfiguration(0, false, false, 0, 0);
    private RootTelemetryConfiguration a;

    private y52() {
    }

    public static synchronized y52 b() {
        y52 y52Var;
        synchronized (y52.class) {
            try {
                if (b == null) {
                    b = new y52();
                }
                y52Var = b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return y52Var;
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
        if (rootTelemetryConfiguration2 == null || rootTelemetryConfiguration2.i0() < rootTelemetryConfiguration.i0()) {
            this.a = rootTelemetryConfiguration;
        }
    }
}
