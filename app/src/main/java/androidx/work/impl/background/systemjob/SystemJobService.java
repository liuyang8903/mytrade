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
import defpackage.bi3;
import defpackage.di3;
import defpackage.ge1;
import defpackage.hi3;
import defpackage.q62;
import defpackage.qm0;
import defpackage.qs2;
import defpackage.rs2;
import defpackage.ss2;
import defpackage.uh3;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class SystemJobService extends JobService implements qm0 {
    private static final String q = ge1.i("SystemJobService");
    private hi3 m;
    private final Map n = new HashMap();
    private final ss2 o = rs2.c(false);
    private bi3 p;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class a {
        static String[] a(JobParameters jobParameters) {
            return jobParameters.getTriggeredContentAuthorities();
        }

        static Uri[] b(JobParameters jobParameters) {
            return jobParameters.getTriggeredContentUris();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class b {
        static Network a(JobParameters jobParameters) {
            return jobParameters.getNetwork();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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

    private static uh3 d(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new uh3(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // defpackage.qm0
    public void b(uh3 uh3Var, boolean z) {
        a("onExecuted");
        ge1.e().a(q, uh3Var.b() + " executed on JobScheduler");
        JobParameters jobParameters = (JobParameters) this.n.remove(uh3Var);
        this.o.c(uh3Var);
        if (jobParameters != null) {
            jobFinished(jobParameters, z);
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            hi3 m = hi3.m(getApplicationContext());
            this.m = m;
            q62 o = m.o();
            this.p = new di3(o, this.m.s());
            o.e(this);
        } catch (IllegalStateException e) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e);
            }
            ge1.e().k(q, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.");
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        hi3 hi3Var = this.m;
        if (hi3Var != null) {
            hi3Var.o().m(this);
        }
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        WorkerParameters.a aVar;
        a("onStartJob");
        if (this.m == null) {
            ge1.e().a(q, "WorkManager is not initialized; requesting retry.");
            jobFinished(jobParameters, true);
            return false;
        }
        uh3 d = d(jobParameters);
        if (d == null) {
            ge1.e().c(q, "WorkSpec id not found!");
            return false;
        }
        if (this.n.containsKey(d)) {
            ge1.e().a(q, "Job is already being executed by SystemJobService: " + d);
            return false;
        }
        ge1.e().a(q, "onStartJob for " + d);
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
            ge1.e().a(q, "WorkManager is not initialized; requesting retry.");
            return true;
        }
        uh3 d = d(jobParameters);
        if (d == null) {
            ge1.e().c(q, "WorkSpec id not found!");
            return false;
        }
        ge1.e().a(q, "onStopJob for " + d);
        this.n.remove(d);
        qs2 c2 = this.o.c(d);
        if (c2 != null) {
            this.p.d(c2, Build.VERSION.SDK_INT >= 31 ? c.a(jobParameters) : -512);
        }
        return !this.m.o().j(d.b());
    }
}
