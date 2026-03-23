package androidx.work.impl.workers;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.c;
import androidx.work.impl.WorkDatabase;
import defpackage.b43;
import defpackage.cd0;
import defpackage.e91;
import defpackage.j43;
import defpackage.l33;
import defpackage.ol2;
import defpackage.p33;
import defpackage.v11;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class DiagnosticsWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        v11.e(context, "context");
        v11.e(workerParameters, "parameters");
    }

    @Override // androidx.work.Worker
    public c.a o() {
        String str;
        String str2;
        String d;
        String str3;
        String str4;
        String d2;
        String str5;
        String str6;
        String d3;
        l33 m = l33.m(a());
        v11.d(m, "getInstance(applicationContext)");
        WorkDatabase r = m.r();
        v11.d(r, "workManager.workDatabase");
        b43 K = r.K();
        p33 I = r.I();
        j43 L = r.L();
        ol2 H = r.H();
        List f = K.f(m.k().a().a() - TimeUnit.DAYS.toMillis(1L));
        List m2 = K.m();
        List z = K.z(200);
        if (!f.isEmpty()) {
            e91 e = e91.e();
            str5 = cd0.a;
            e.f(str5, "Recently completed work:\n\n");
            e91 e2 = e91.e();
            str6 = cd0.a;
            d3 = cd0.d(I, L, H, f);
            e2.f(str6, d3);
        }
        if (!m2.isEmpty()) {
            e91 e3 = e91.e();
            str3 = cd0.a;
            e3.f(str3, "Running work:\n\n");
            e91 e4 = e91.e();
            str4 = cd0.a;
            d2 = cd0.d(I, L, H, m2);
            e4.f(str4, d2);
        }
        if (!z.isEmpty()) {
            e91 e5 = e91.e();
            str = cd0.a;
            e5.f(str, "Enqueued work:\n\n");
            e91 e6 = e91.e();
            str2 = cd0.a;
            d = cd0.d(I, L, H, z);
            e6.f(str2, d);
        }
        c.a c = c.a.c();
        v11.d(c, "success()");
        return c;
    }
}
