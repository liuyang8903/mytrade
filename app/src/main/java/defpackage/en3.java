package defpackage;

import android.os.SystemClock;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.b;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class en3 implements jy1 {
    private final zx0 a;
    private final int b;
    private final d6 c;
    private final long d;
    private final long e;

    en3(zx0 zx0Var, int i, d6 d6Var, long j, long j2, String str, String str2) {
        this.a = zx0Var;
        this.b = i;
        this.c = d6Var;
        this.d = j;
        this.e = j2;
    }

    static en3 b(zx0 zx0Var, int i, d6 d6Var) {
        boolean z;
        if (!zx0Var.e()) {
            return null;
        }
        RootTelemetryConfiguration a = zf2.b().a();
        if (a == null) {
            z = true;
        } else {
            if (!a.o0()) {
                return null;
            }
            z = a.p0();
            rm3 t = zx0Var.t(d6Var);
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
                    z = c.q0();
                }
            }
        }
        return new en3(zx0Var, i, d6Var, z ? System.currentTimeMillis() : 0L, z ? SystemClock.elapsedRealtime() : 0L, null, null);
    }

    private static ConnectionTelemetryConfiguration c(rm3 rm3Var, b bVar, int i) {
        int[] n0;
        int[] o0;
        ConnectionTelemetryConfiguration G = bVar.G();
        if (G == null || !G.p0() || ((n0 = G.n0()) != null ? !e8.b(n0, i) : !((o0 = G.o0()) == null || !e8.b(o0, i))) || rm3Var.t() >= G.m0()) {
            return null;
        }
        return G;
    }

    @Override // defpackage.jy1
    public final void a(gz2 gz2Var) {
        rm3 t;
        int i;
        int i2;
        int i3;
        int m0;
        long j;
        long j2;
        if (this.a.e()) {
            RootTelemetryConfiguration a = zf2.b().a();
            if ((a == null || a.o0()) && (t = this.a.t(this.c)) != null && (t.v() instanceof b)) {
                b bVar = (b) t.v();
                int i4 = 0;
                boolean z = this.d > 0;
                int y = bVar.y();
                int i5 = 100;
                if (a != null) {
                    z &= a.p0();
                    int m02 = a.m0();
                    int n0 = a.n0();
                    i = a.q0();
                    if (bVar.I() && !bVar.e()) {
                        ConnectionTelemetryConfiguration c = c(t, bVar, this.b);
                        if (c == null) {
                            return;
                        }
                        boolean z2 = c.q0() && this.d > 0;
                        n0 = c.m0();
                        z = z2;
                    }
                    i3 = m02;
                    i2 = n0;
                } else {
                    i = 0;
                    i2 = 100;
                    i3 = 5000;
                }
                zx0 zx0Var = this.a;
                int i6 = -1;
                if (gz2Var.m()) {
                    m0 = 0;
                } else {
                    if (!gz2Var.k()) {
                        Exception h = gz2Var.h();
                        if (h instanceof a6) {
                            Status a2 = ((a6) h).a();
                            i5 = a2.n0();
                            ConnectionResult m03 = a2.m0();
                            if (m03 != null) {
                                m0 = m03.m0();
                                i4 = i5;
                            }
                        } else {
                            i4 = 101;
                            m0 = -1;
                        }
                    }
                    i4 = i5;
                    m0 = -1;
                }
                if (z) {
                    long j3 = this.d;
                    long j4 = this.e;
                    long currentTimeMillis = System.currentTimeMillis();
                    i6 = (int) (SystemClock.elapsedRealtime() - j4);
                    j2 = currentTimeMillis;
                    j = j3;
                } else {
                    j = 0;
                    j2 = 0;
                }
                zx0Var.C(new MethodInvocation(this.b, i4, m0, j, j2, null, null, y, i6), i, i3, i2);
            }
        }
    }
}
