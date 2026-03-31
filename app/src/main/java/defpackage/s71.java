package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.zip.Adler32;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class s71 implements xi3 {
    private final Context a;
    private final em0 b;
    private final tj2 c;

    public s71(Context context, em0 em0Var, tj2 tj2Var) {
        this.a = context;
        this.b = em0Var;
        this.c = tj2Var;
    }

    private boolean d(JobScheduler jobScheduler, int i, int i2) {
        Iterator<JobInfo> it = jobScheduler.getAllPendingJobs().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            JobInfo next = it.next();
            int i3 = next.getExtras().getInt("attemptNumber");
            if (next.getId() == i) {
                if (i3 >= i2) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.xi3
    public void a(p43 p43Var, int i) {
        b(p43Var, i, false);
    }

    @Override // defpackage.xi3
    public void b(p43 p43Var, int i, boolean z) {
        ComponentName componentName = new ComponentName(this.a, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) this.a.getSystemService("jobscheduler");
        int c = c(p43Var);
        if (!z && d(jobScheduler, c, i)) {
            je1.b("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", p43Var);
            return;
        }
        long H = this.b.H(p43Var);
        JobInfo.Builder c2 = this.c.c(new JobInfo.Builder(c, componentName), p43Var.d(), H, i);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i);
        persistableBundle.putString("backendName", p43Var.b());
        persistableBundle.putInt("priority", g62.a(p43Var.d()));
        if (p43Var.c() != null) {
            persistableBundle.putString("extras", Base64.encodeToString(p43Var.c(), 0));
        }
        c2.setExtras(persistableBundle);
        je1.c("JobInfoScheduler", "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", p43Var, Integer.valueOf(c), Long.valueOf(this.c.g(p43Var.d(), H, i)), Long.valueOf(H), Integer.valueOf(i));
        jobScheduler.schedule(c2.build());
    }

    int c(p43 p43Var) {
        Adler32 adler32 = new Adler32();
        adler32.update(this.a.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(p43Var.b().getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(g62.a(p43Var.d())).array());
        if (p43Var.c() != null) {
            adler32.update(p43Var.c());
        }
        return (int) adler32.getValue();
    }
}
