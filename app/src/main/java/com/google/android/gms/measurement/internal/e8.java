package com.google.android.gms.measurement.internal;

import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import defpackage.w64;
import defpackage.x42;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class e8 {
    private final Context a;

    public e8(Context context) {
        x42.l(context);
        this.a = context;
    }

    private final j3 k() {
        return n4.H(this.a, null, null).b();
    }

    public final int a(final Intent intent, int i, final int i2) {
        n4 H = n4.H(this.a, null, null);
        final j3 b = H.b();
        if (intent == null) {
            b.w().a("AppMeasurementService started with null intent");
            return 2;
        }
        String action = intent.getAction();
        H.d();
        b.v().c("Local AppMeasurementService called. startId, action", Integer.valueOf(i2), action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            h(new Runnable() { // from class: com.google.android.gms.measurement.internal.c8
                @Override // java.lang.Runnable
                public final void run() {
                    e8.this.c(i2, b, intent);
                }
            });
        }
        return 2;
    }

    public final IBinder b(Intent intent) {
        if (intent == null) {
            k().r().a("onBind called with null intent");
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new f5(d9.f0(this.a), null);
        }
        k().w().b("onBind received unknown action", action);
        return null;
    }

    final /* synthetic */ void c(int i, j3 j3Var, Intent intent) {
        if (((w64) this.a).a(i)) {
            j3Var.v().b("Local AppMeasurementService processed last upload request. StartId", Integer.valueOf(i));
            k().v().a("Completed wakeful intent.");
            ((w64) this.a).b(intent);
        }
    }

    final /* synthetic */ void d(j3 j3Var, JobParameters jobParameters) {
        j3Var.v().a("AppMeasurementJobService processed last upload request.");
        ((w64) this.a).c(jobParameters, false);
    }

    public final void e() {
        n4 H = n4.H(this.a, null, null);
        j3 b = H.b();
        H.d();
        b.v().a("Local AppMeasurementService is starting up");
    }

    public final void f() {
        n4 H = n4.H(this.a, null, null);
        j3 b = H.b();
        H.d();
        b.v().a("Local AppMeasurementService is shutting down");
    }

    public final void g(Intent intent) {
        if (intent == null) {
            k().r().a("onRebind called with null intent");
        } else {
            k().v().b("onRebind called. action", intent.getAction());
        }
    }

    public final void h(Runnable runnable) {
        d9 f0 = d9.f0(this.a);
        f0.a().z(new d8(this, f0, runnable));
    }

    public final boolean i(final JobParameters jobParameters) {
        n4 H = n4.H(this.a, null, null);
        final j3 b = H.b();
        String string = jobParameters.getExtras().getString("action");
        H.d();
        b.v().b("Local AppMeasurementJobService called. action", string);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(string)) {
            return true;
        }
        h(new Runnable() { // from class: com.google.android.gms.measurement.internal.b8
            @Override // java.lang.Runnable
            public final void run() {
                e8.this.d(b, jobParameters);
            }
        });
        return true;
    }

    public final boolean j(Intent intent) {
        if (intent == null) {
            k().r().a("onUnbind called with null intent");
            return true;
        }
        k().v().b("onUnbind called for intent. action", intent.getAction());
        return true;
    }
}
