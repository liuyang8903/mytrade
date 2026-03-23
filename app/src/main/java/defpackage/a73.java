package defpackage;

import android.os.SystemClock;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.b;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class a73 implements iq1 {
    private final vt0 a;
    private final int b;
    private final c6 c;
    private final long d;
    private final long e;

    a73(vt0 vt0Var, int i, c6 c6Var, long j, long j2, String str, String str2) {
        this.a = vt0Var;
        this.b = i;
        this.c = c6Var;
        this.d = j;
        this.e = j2;
    }

    static a73 b(vt0 vt0Var, int i, c6 c6Var) {
        boolean z;
        if (!vt0Var.e()) {
            return null;
        }
        RootTelemetryConfiguration a = y52.b().a();
        if (a == null) {
            z = true;
        } else {
            if (!a.g0()) {
                return null;
            }
            z = a.h0();
            n63 t = vt0Var.t(c6Var);
            if (t != null) {
                if (!(t.v() instanceof b)) {
                    return null;
                }
                b bVar = (b) t.v();
                if (bVar.I() && !bVar.e()) {
                    ConnectionTelemetryConfiguration c = c(t, bVar, i);
                    if (c == null) {
                        return null;
                    }
                    t.G();
                    z = c.i0();
                }
            }
        }
        return new a73(vt0Var, i, c6Var, z ? System.currentTimeMillis() : 0L, z ? SystemClock.elapsedRealtime() : 0L, null, null);
    }

    private static ConnectionTelemetryConfiguration c(n63 n63Var, b bVar, int i) {
        int[] d0;
        int[] g0;
        ConnectionTelemetryConfiguration G = bVar.G();
        if (G == null || !G.h0() || ((d0 = G.d0()) != null ? !h8.b(d0, i) : !((g0 = G.g0()) == null || !h8.b(g0, i))) || n63Var.t() >= G.c0()) {
            return null;
        }
        return G;
    }

    @Override // defpackage.iq1
    public final void a(bn2 bn2Var) {
        n63 t;
        int i;
        int i2;
        int i3;
        int i4;
        int c0;
        long j;
        long j2;
        int i5;
        if (this.a.e()) {
            RootTelemetryConfiguration a = y52.b().a();
            if ((a == null || a.g0()) && (t = this.a.t(this.c)) != null && (t.v() instanceof b)) {
                b bVar = (b) t.v();
                boolean z = this.d > 0;
                int y = bVar.y();
                if (a != null) {
                    z &= a.h0();
                    int c02 = a.c0();
                    int d0 = a.d0();
                    i = a.i0();
                    if (bVar.I() && !bVar.e()) {
                        ConnectionTelemetryConfiguration c = c(t, bVar, this.b);
                        if (c == null) {
                            return;
                        }
                        boolean z2 = c.i0() && this.d > 0;
                        d0 = c.c0();
                        z = z2;
                    }
                    i2 = c02;
                    i3 = d0;
                } else {
                    i = 0;
                    i2 = 5000;
                    i3 = 100;
                }
                vt0 vt0Var = this.a;
                if (bn2Var.m()) {
                    i4 = 0;
                    c0 = 0;
                } else {
                    if (bn2Var.k()) {
                        i4 = 100;
                    } else {
                        Exception h = bn2Var.h();
                        if (h instanceof z5) {
                            Status a2 = ((z5) h).a();
                            int d02 = a2.d0();
                            ConnectionResult c03 = a2.c0();
                            if (c03 == null) {
                                i4 = d02;
                            } else {
                                c0 = c03.c0();
                                i4 = d02;
                            }
                        } else {
                            i4 = o22.T0;
                        }
                    }
                    c0 = -1;
                }
                if (z) {
                    long j3 = this.d;
                    long j4 = this.e;
                    j = j3;
                    j2 = System.currentTimeMillis();
                    i5 = (int) (SystemClock.elapsedRealtime() - j4);
                } else {
                    j = 0;
                    j2 = 0;
                    i5 = -1;
                }
                vt0Var.C(new MethodInvocation(this.b, i4, c0, j, j2, null, null, y, i5), i, i2, i3);
            }
        }
    }
}
