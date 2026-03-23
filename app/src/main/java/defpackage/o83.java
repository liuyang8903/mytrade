package defpackage;

import android.content.Context;
import com.google.android.gms.common.internal.TelemetryData;
import defpackage.cn2;
import defpackage.ot0;
import defpackage.u5;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class o83 extends ot0 implements pn2 {
    private static final u5.g k;
    private static final u5.a l;
    private static final u5 m;
    public static final /* synthetic */ int n = 0;

    static {
        u5.g gVar = new u5.g();
        k = gVar;
        j83 j83Var = new j83();
        l = j83Var;
        m = new u5("ClientTelemetry.API", j83Var, gVar);
    }

    public o83(Context context, qn2 qn2Var) {
        super(context, m, qn2Var, ot0.a.c);
    }

    @Override // defpackage.pn2
    public final bn2 a(final TelemetryData telemetryData) {
        cn2.a a = cn2.a();
        a.d(u73.a);
        a.c(false);
        a.b(new a42() { // from class: f83
            @Override // defpackage.a42
            public final void accept(Object obj, Object obj2) {
                int i = o83.n;
                ((c83) ((s83) obj).C()).W(TelemetryData.this);
                ((dn2) obj2).c(null);
            }
        });
        return d(a.a());
    }
}
