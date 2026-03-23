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

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class x21 implements x33 {
    private final Context a;
    private final rj0 b;
    private final c92 c;

    public x21(Context context, rj0 rj0Var, c92 c92Var) {
        this.a = context;
        this.b = rj0Var;
        this.c = c92Var;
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

    @Override // defpackage.x33
    public void a(zr2 zr2Var, int i) {
        b(zr2Var, i, false);
    }

    @Override // defpackage.x33
    public void b(zr2 zr2Var, int i, boolean z) {
        ComponentName componentName = new ComponentName(this.a, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) this.a.getSystemService("jobscheduler");
        int c = c(zr2Var);
        if (!z && d(jobScheduler, c, i)) {
            h91.b("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", zr2Var);
            return;
        }
        long z2 = this.b.z(zr2Var);
        JobInfo.Builder c2 = this.c.c(new JobInfo.Builder(c, componentName), zr2Var.d(), z2, i);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i);
        persistableBundle.putString("backendName", zr2Var.b());
        persistableBundle.putInt("priority", cx1.a(zr2Var.d()));
        if (zr2Var.c() != null) {
            persistableBundle.putString("extras", Base64.encodeToString(zr2Var.c(), 0));
        }
        c2.setExtras(persistableBundle);
        h91.c("JobInfoScheduler", "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", zr2Var, Integer.valueOf(c), Long.valueOf(this.c.g(zr2Var.d(), z2, i)), Long.valueOf(z2), Integer.valueOf(i));
        jobScheduler.schedule(c2.build());
    }

    int c(zr2 zr2Var) {
        Adler32 adler32 = new Adler32();
        adler32.update(this.a.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(zr2Var.b().getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(cx1.a(zr2Var.d())).array());
        if (zr2Var.c() != null) {
            adler32.update(zr2Var.c());
        }
        return (int) adler32.getValue();
    }
}
