package defpackage;

import android.app.job.JobScheduler;
import android.content.Context;
import android.os.Build;
import androidx.work.a;
import androidx.work.impl.WorkDatabase;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class d81 {
    private static final String a;

    static {
        String i = ge1.i("SystemJobScheduler");
        k61.d(i, "tagWithPrefix(...)");
        a = i;
    }

    public static final String a(Context context, WorkDatabase workDatabase, a aVar) {
        String str;
        k61.e(context, "context");
        k61.e(workDatabase, "workDatabase");
        k61.e(aVar, "configuration");
        int i = Build.VERSION.SDK_INT;
        int i2 = i >= 31 ? 150 : 100;
        int size = workDatabase.W().j().size();
        String str2 = "<faulty JobScheduler failed to getPendingJobs>";
        if (i >= 34) {
            JobScheduler c = c(context);
            List b = b(c);
            if (b != null) {
                List g = ky2.g(context, c);
                int size2 = g != null ? b.size() - g.size() : 0;
                String str3 = null;
                if (size2 == 0) {
                    str = null;
                } else {
                    str = size2 + " of which are not owned by WorkManager";
                }
                Object systemService = context.getSystemService("jobscheduler");
                k61.c(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
                List g2 = ky2.g(context, (JobScheduler) systemService);
                int size3 = g2 != null ? g2.size() : 0;
                if (size3 != 0) {
                    str3 = size3 + " from WorkManager in the default namespace";
                }
                str2 = j20.c0(j20.n(b.size() + " jobs in \"androidx.work.systemjobscheduler\" namespace", str, str3), ",\n", null, null, 0, null, null, 62, null);
            }
        } else {
            List g3 = ky2.g(context, c(context));
            if (g3 != null) {
                str2 = g3.size() + " jobs from WorkManager";
            }
        }
        return "JobScheduler " + i2 + " job limit exceeded.\nIn JobScheduler there are " + str2 + ".\nThere are " + size + " jobs tracked by WorkManager's database;\nthe Configuration limit is " + aVar.h() + '.';
    }

    public static final List b(JobScheduler jobScheduler) {
        k61.e(jobScheduler, "<this>");
        try {
            return a81.a.a(jobScheduler);
        } catch (Throwable th) {
            ge1.e().d(a, "getAllPendingJobs() is not reliable on this device.", th);
            return null;
        }
    }

    public static final JobScheduler c(Context context) {
        k61.e(context, "<this>");
        Object systemService = context.getSystemService("jobscheduler");
        k61.c(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
        JobScheduler jobScheduler = (JobScheduler) systemService;
        return Build.VERSION.SDK_INT >= 34 ? c81.a.a(jobScheduler) : jobScheduler;
    }
}
