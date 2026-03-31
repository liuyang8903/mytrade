package androidx.work.impl.workers;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.c;
import androidx.work.impl.WorkDatabase;
import defpackage.bj3;
import defpackage.ef0;
import defpackage.ge1;
import defpackage.hi3;
import defpackage.k61;
import defpackage.kk3;
import defpackage.li3;
import defpackage.qx2;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class DiagnosticsWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        k61.e(context, "context");
        k61.e(workerParameters, "parameters");
    }

    @Override // androidx.work.Worker
    public c.a q() {
        String str;
        String str2;
        String d;
        String str3;
        String str4;
        String d2;
        String str5;
        String str6;
        String d3;
        hi3 m = hi3.m(a());
        k61.d(m, "getInstance(...)");
        WorkDatabase r = m.r();
        k61.d(r, "getWorkDatabase(...)");
        bj3 W = r.W();
        li3 U = r.U();
        kk3 X = r.X();
        qx2 T = r.T();
        List f = W.f(m.k().a().a() - TimeUnit.DAYS.toMillis(1L));
        List m2 = W.m();
        List z = W.z(200);
        if (!f.isEmpty()) {
            ge1 e = ge1.e();
            str5 = ef0.a;
            e.f(str5, "Recently completed work:\n\n");
            ge1 e2 = ge1.e();
            str6 = ef0.a;
            d3 = ef0.d(U, X, T, f);
            e2.f(str6, d3);
        }
        if (!m2.isEmpty()) {
            ge1 e3 = ge1.e();
            str3 = ef0.a;
            e3.f(str3, "Running work:\n\n");
            ge1 e4 = ge1.e();
            str4 = ef0.a;
            d2 = ef0.d(U, X, T, m2);
            e4.f(str4, d2);
        }
        if (!z.isEmpty()) {
            ge1 e5 = ge1.e();
            str = ef0.a;
            e5.f(str, "Enqueued work:\n\n");
            ge1 e6 = ge1.e();
            str2 = ef0.a;
            d = ef0.d(U, X, T, z);
            e6.f(str2, d);
        }
        c.a c = c.a.c();
        k61.d(c, "success(...)");
        return c;
    }
}
