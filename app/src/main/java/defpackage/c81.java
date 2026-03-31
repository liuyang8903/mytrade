package defpackage;

import android.app.job.JobScheduler;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class c81 {
    public static final c81 a = new c81();

    private c81() {
    }

    public final JobScheduler a(JobScheduler jobScheduler) {
        JobScheduler forNamespace;
        k61.e(jobScheduler, "jobScheduler");
        forNamespace = jobScheduler.forNamespace("androidx.work.systemjobscheduler");
        k61.d(forNamespace, "forNamespace(...)");
        return forNamespace;
    }
}
