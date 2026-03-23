package defpackage;

import android.app.job.JobScheduler;
import android.content.Context;
import android.os.Build;
import androidx.work.a;
import androidx.work.impl.WorkDatabase;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class j31 {
    private static final String a;

    static {
        String i = e91.i("SystemJobScheduler");
        v11.d(i, "tagWithPrefix(\"SystemJobScheduler\")");
        a = i;
    }

    public static final String a(Context context, WorkDatabase workDatabase, a aVar) {
        String str;
        v11.e(context, "context");
        v11.e(workDatabase, "workDatabase");
        v11.e(aVar, "configuration");
        int i = Build.VERSION.SDK_INT;
        int i2 = i >= 31 ? 150 : 100;
        int size = workDatabase.K().j().size();
        String str2 = "<faulty JobScheduler failed to getPendingJobs>";
        if (i >= 34) {
            JobScheduler c = c(context);
            List b = b(c);
            if (b != null) {
                List g = fm2.g(context, c);
                int size2 = g != null ? b.size() - g.size() : 0;
                String str3 = null;
                if (size2 == 0) {
                    str = null;
                } else {
                    str = size2 + " of which are not owned by WorkManager";
                }
                Object systemService = context.getSystemService("jobscheduler");
                v11.c(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
                List g2 = fm2.g(context, (JobScheduler) systemService);
                int size3 = g2 != null ? g2.size() : 0;
                if (size3 != 0) {
                    str3 = size3 + " from WorkManager in the default namespace";
                }
                str2 = j10.X(j10.l(b.size() + " jobs in \"androidx.work.systemjobscheduler\" namespace", str, str3), ",\n", null, null, 0, null, null, 62, null);
            }
        } else {
            List g3 = fm2.g(context, c(context));
            if (g3 != null) {
                str2 = g3.size() + " jobs from WorkManager";
            }
        }
        return "JobScheduler " + i2 + " job limit exceeded.\nIn JobScheduler there are " + str2 + ".\nThere are " + size + " jobs tracked by WorkManager's database;\nthe Configuration limit is " + aVar.h() + '.';
    }

    public static final List b(JobScheduler jobScheduler) {
        v11.e(jobScheduler, "<this>");
        try {
            return g31.a.a(jobScheduler);
        } catch (Throwable th) {
            e91.e().d(a, "getAllPendingJobs() is not reliable on this device.", th);
            return null;
        }
    }

    public static final JobScheduler c(Context context) {
        v11.e(context, "<this>");
        Object systemService = context.getSystemService("jobscheduler");
        v11.c(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
        JobScheduler jobScheduler = (JobScheduler) systemService;
        return Build.VERSION.SDK_INT >= 34 ? i31.a.a(jobScheduler) : jobScheduler;
    }
}
