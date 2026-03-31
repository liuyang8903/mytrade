package defpackage;

import android.content.Context;
import com.google.android.gms.common.internal.TelemetryData;
import defpackage.hz2;
import defpackage.sx0;
import defpackage.v5;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class so3 extends sx0 implements sz2 {
    private static final v5.g k;
    private static final v5.a l;
    private static final v5 m;
    public static final /* synthetic */ int n = 0;

    static {
        v5.g gVar = new v5.g();
        k = gVar;
        no3 no3Var = new no3();
        l = no3Var;
        m = new v5("ClientTelemetry.API", no3Var, gVar);
    }

    public so3(Context context, tz2 tz2Var) {
        super(context, m, tz2Var, sx0.a.c);
    }

    @Override // defpackage.sz2
    public final gz2 a(final TelemetryData telemetryData) {
        hz2.a a = hz2.a();
        a.d(yn3.a);
        a.c(false);
        a.b(new td2() { // from class: jo3
            @Override // defpackage.td2
            public final void accept(Object obj, Object obj2) {
                int i = so3.n;
                ((go3) ((wo3) obj).C()).W(TelemetryData.this);
                ((iz2) obj2).c(null);
            }
        });
        return d(a.a());
    }
}
