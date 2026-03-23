package com.google.android.gms.measurement.internal;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.PersistableBundle;
import defpackage.fg3;
import defpackage.gg3;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class r8 extends t8 {
    private final AlarmManager d;
    private n e;
    private Integer f;

    protected r8(d9 d9Var) {
        super(d9Var);
        this.d = (AlarmManager) this.a.f().getSystemService("alarm");
    }

    private final int o() {
        if (this.f == null) {
            this.f = Integer.valueOf("measurement".concat(String.valueOf(this.a.f().getPackageName())).hashCode());
        }
        return this.f.intValue();
    }

    private final PendingIntent p() {
        Context f = this.a.f();
        return PendingIntent.getBroadcast(f, 0, new Intent().setClassName(f, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), fg3.a);
    }

    private final n q() {
        if (this.e == null) {
            this.e = new q8(this, this.b.c0());
        }
        return this.e;
    }

    private final void r() {
        JobScheduler jobScheduler = (JobScheduler) this.a.f().getSystemService("jobscheduler");
        if (jobScheduler != null) {
            jobScheduler.cancel(o());
        }
    }

    @Override // com.google.android.gms.measurement.internal.t8
    protected final boolean l() {
        AlarmManager alarmManager = this.d;
        if (alarmManager != null) {
            alarmManager.cancel(p());
        }
        if (Build.VERSION.SDK_INT < 24) {
            return false;
        }
        r();
        return false;
    }

    public final void m() {
        i();
        this.a.b().v().a("Unscheduling upload");
        AlarmManager alarmManager = this.d;
        if (alarmManager != null) {
            alarmManager.cancel(p());
        }
        q().b();
        if (Build.VERSION.SDK_INT >= 24) {
            r();
        }
    }

    public final void n(long j) {
        i();
        this.a.d();
        Context f = this.a.f();
        if (!k9.Y(f)) {
            this.a.b().q().a("Receiver not registered/enabled");
        }
        if (!k9.Z(f, false)) {
            this.a.b().q().a("Service not registered/enabled");
        }
        m();
        this.a.b().v().b("Scheduling upload, millis", Long.valueOf(j));
        long b = this.a.c().b() + j;
        this.a.z();
        if (j < Math.max(0L, ((Long) z2.y.a(null)).longValue()) && !q().e()) {
            q().d(j);
        }
        this.a.d();
        if (Build.VERSION.SDK_INT < 24) {
            AlarmManager alarmManager = this.d;
            if (alarmManager != null) {
                this.a.z();
                alarmManager.setInexactRepeating(2, b, Math.max(((Long) z2.t.a(null)).longValue(), j), p());
                return;
            }
            return;
        }
        Context f2 = this.a.f();
        ComponentName componentName = new ComponentName(f2, "com.google.android.gms.measurement.AppMeasurementJobService");
        int o = o();
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("action", "com.google.android.gms.measurement.UPLOAD");
        gg3.a(f2, new JobInfo.Builder(o, componentName).setMinimumLatency(j).setOverrideDeadline(j + j).setExtras(persistableBundle).build(), "com.google.android.gms", "UploadAlarm");
    }
}
