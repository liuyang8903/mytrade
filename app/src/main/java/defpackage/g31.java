package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class g31 {
    public static final g31 a = new g31();

    private g31() {
    }

    public final List a(JobScheduler jobScheduler) {
        v11.e(jobScheduler, "jobScheduler");
        List<JobInfo> allPendingJobs = jobScheduler.getAllPendingJobs();
        v11.d(allPendingJobs, "jobScheduler.allPendingJobs");
        return allPendingJobs;
    }
}
