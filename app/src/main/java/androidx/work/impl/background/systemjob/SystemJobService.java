package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.net.Network;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.PersistableBundle;
import androidx.work.WorkerParameters;
import defpackage.ck0;
import defpackage.e91;
import defpackage.f33;
import defpackage.gh2;
import defpackage.h33;
import defpackage.hh2;
import defpackage.ih2;
import defpackage.l33;
import defpackage.mx1;
import defpackage.x23;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class SystemJobService extends JobService implements ck0 {
    private static final String q = e91.i("SystemJobService");
    private l33 m;
    private final Map n = new HashMap();
    private final ih2 o = hh2.c(false);
    private f33 p;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class a {
        static String[] a(JobParameters jobParameters) {
            return jobParameters.getTriggeredContentAuthorities();
        }

        static Uri[] b(JobParameters jobParameters) {
            return jobParameters.getTriggeredContentUris();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class b {
        static Network a(JobParameters jobParameters) {
            return jobParameters.getNetwork();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class c {
        static int a(JobParameters jobParameters) {
            return SystemJobService.c(jobParameters.getStopReason());
        }
    }

    private static void a(String str) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    static int c(int i) {
        switch (i) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return i;
            default:
                return -512;
        }
    }

    private static x23 d(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new x23(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // defpackage.ck0
    public void b(x23 x23Var, boolean z) {
        a("onExecuted");
        e91.e().a(q, x23Var.b() + " executed on JobScheduler");
        JobParameters jobParameters = (JobParameters) this.n.remove(x23Var);
        this.o.c(x23Var);
        if (jobParameters != null) {
            jobFinished(jobParameters, z);
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            l33 m = l33.m(getApplicationContext());
            this.m = m;
            mx1 o = m.o();
            this.p = new h33(o, this.m.s());
            o.e(this);
        } catch (IllegalStateException e) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e);
            }
            e91.e().k(q, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.");
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        l33 l33Var = this.m;
        if (l33Var != null) {
            l33Var.o().m(this);
        }
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        WorkerParameters.a aVar;
        a("onStartJob");
        if (this.m == null) {
            e91.e().a(q, "WorkManager is not initialized; requesting retry.");
            jobFinished(jobParameters, true);
            return false;
        }
        x23 d = d(jobParameters);
        if (d == null) {
            e91.e().c(q, "WorkSpec id not found!");
            return false;
        }
        if (this.n.containsKey(d)) {
            e91.e().a(q, "Job is already being executed by SystemJobService: " + d);
            return false;
        }
        e91.e().a(q, "onStartJob for " + d);
        this.n.put(d, jobParameters);
        int i = Build.VERSION.SDK_INT;
        if (i >= 24) {
            aVar = new WorkerParameters.a();
            if (a.b(jobParameters) != null) {
                aVar.b = Arrays.asList(a.b(jobParameters));
            }
            if (a.a(jobParameters) != null) {
                aVar.a = Arrays.asList(a.a(jobParameters));
            }
            if (i >= 28) {
                aVar.c = b.a(jobParameters);
            }
        } else {
            aVar = null;
        }
        this.p.e(this.o.b(d), aVar);
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        a("onStopJob");
        if (this.m == null) {
            e91.e().a(q, "WorkManager is not initialized; requesting retry.");
            return true;
        }
        x23 d = d(jobParameters);
        if (d == null) {
            e91.e().c(q, "WorkSpec id not found!");
            return false;
        }
        e91.e().a(q, "onStopJob for " + d);
        this.n.remove(d);
        gh2 c2 = this.o.c(d);
        if (c2 != null) {
            this.p.d(c2, Build.VERSION.SDK_INT >= 31 ? c.a(jobParameters) : -512);
        }
        return !this.m.o().j(d.b());
    }
}
