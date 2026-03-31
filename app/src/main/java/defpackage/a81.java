package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class a81 {
    public static final a81 a = new a81();

    private a81() {
    }

    public final List a(JobScheduler jobScheduler) {
        k61.e(jobScheduler, "jobScheduler");
        List<JobInfo> allPendingJobs = jobScheduler.getAllPendingJobs();
        k61.d(allPendingJobs, "getAllPendingJobs(...)");
        return allPendingJobs;
    }
}
