package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.a;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import defpackage.vh3;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ky2 implements sj2 {
    private static final String r = ge1.i("SystemJobScheduler");
    private final Context m;
    private final JobScheduler n;
    private final iy2 o;
    private final WorkDatabase p;
    private final a q;

    public ky2(Context context, WorkDatabase workDatabase, a aVar) {
        this(context, workDatabase, aVar, d81.c(context), new iy2(context, aVar.a(), aVar.s()));
    }

    public static void a(Context context) {
        if (Build.VERSION.SDK_INT >= 34) {
            d81.c(context).cancelAll();
        }
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        List g = g(context, jobScheduler);
        if (g == null || g.isEmpty()) {
            return;
        }
        Iterator it = g.iterator();
        while (it.hasNext()) {
            b(jobScheduler, ((JobInfo) it.next()).getId());
        }
    }

    private static void b(JobScheduler jobScheduler, int i) {
        try {
            jobScheduler.cancel(i);
        } catch (Throwable th) {
            ge1.e().d(r, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i)), th);
        }
    }

    private static List f(Context context, JobScheduler jobScheduler, String str) {
        List<JobInfo> g = g(context, jobScheduler);
        if (g == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(2);
        for (JobInfo jobInfo : g) {
            uh3 h = h(jobInfo);
            if (h != null && str.equals(h.b())) {
                arrayList.add(Integer.valueOf(jobInfo.getId()));
            }
        }
        return arrayList;
    }

    static List g(Context context, JobScheduler jobScheduler) {
        List<JobInfo> b = d81.b(jobScheduler);
        if (b == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(b.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : b) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    private static uh3 h(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (!extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new uh3(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    public static boolean i(Context context, WorkDatabase workDatabase) {
        JobScheduler c = d81.c(context);
        List<JobInfo> g = g(context, c);
        List a = workDatabase.T().a();
        boolean z = false;
        HashSet hashSet = new HashSet(g != null ? g.size() : 0);
        if (g != null && !g.isEmpty()) {
            for (JobInfo jobInfo : g) {
                uh3 h = h(jobInfo);
                if (h != null) {
                    hashSet.add(h.b());
                } else {
                    b(c, jobInfo.getId());
                }
            }
        }
        Iterator it = a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (!hashSet.contains((String) it.next())) {
                ge1.e().a(r, "Reconciling jobs");
                z = true;
                break;
            }
        }
        if (!z) {
            return z;
        }
        workDatabase.h();
        try {
            bj3 W = workDatabase.W();
            Iterator it2 = a.iterator();
            while (it2.hasNext()) {
                W.c((String) it2.next(), -1L);
            }
            workDatabase.P();
            workDatabase.p();
            return z;
        } catch (Throwable th) {
            workDatabase.p();
            throw th;
        }
    }

    @Override // defpackage.sj2
    public boolean c() {
        return true;
    }

    @Override // defpackage.sj2
    public void d(String str) {
        List f = f(this.m, this.n, str);
        if (f == null || f.isEmpty()) {
            return;
        }
        Iterator it = f.iterator();
        while (it.hasNext()) {
            b(this.n, ((Integer) it.next()).intValue());
        }
        this.p.T().d(str);
    }

    @Override // defpackage.sj2
    public void e(aj3... aj3VarArr) {
        List f;
        h21 h21Var = new h21(this.p);
        for (aj3 aj3Var : aj3VarArr) {
            this.p.h();
            try {
                aj3 r2 = this.p.W().r(aj3Var.a);
                if (r2 == null) {
                    ge1.e().k(r, "Skipping scheduling " + aj3Var.a + " because it's no longer in the DB");
                    this.p.P();
                } else if (r2.b != vh3.c.m) {
                    ge1.e().k(r, "Skipping scheduling " + aj3Var.a + " because it is no longer enqueued");
                    this.p.P();
                } else {
                    uh3 a = hk3.a(aj3Var);
                    ox2 b = this.p.T().b(a);
                    int b2 = b != null ? b.c : h21Var.b(this.q.i(), this.q.g());
                    if (b == null) {
                        this.p.T().c(wx2.a(a, b2));
                    }
                    j(aj3Var, b2);
                    if (Build.VERSION.SDK_INT == 23 && (f = f(this.m, this.n, aj3Var.a)) != null) {
                        int indexOf = f.indexOf(Integer.valueOf(b2));
                        if (indexOf >= 0) {
                            f.remove(indexOf);
                        }
                        j(aj3Var, !f.isEmpty() ? ((Integer) f.get(0)).intValue() : h21Var.b(this.q.i(), this.q.g()));
                    }
                    this.p.P();
                }
            } finally {
                this.p.p();
            }
        }
    }

    public void j(aj3 aj3Var, int i) {
        JobInfo a = this.o.a(aj3Var, i);
        ge1 e = ge1.e();
        String str = r;
        e.a(str, "Scheduling work ID " + aj3Var.a + "Job ID " + i);
        try {
            if (this.n.schedule(a) == 0) {
                ge1.e().k(str, "Unable to schedule work ID " + aj3Var.a);
                if (aj3Var.q && aj3Var.r == j02.m) {
                    aj3Var.q = false;
                    ge1.e().a(str, String.format("Scheduling a non-expedited job (work ID %s)", aj3Var.a));
                    j(aj3Var, i);
                }
            }
        } catch (IllegalStateException e2) {
            String a2 = d81.a(this.m, this.p, this.q);
            ge1.e().c(r, a2);
            IllegalStateException illegalStateException = new IllegalStateException(a2, e2);
            a70 l = this.q.l();
            if (l == null) {
                throw illegalStateException;
            }
            l.accept(illegalStateException);
        } catch (Throwable th) {
            ge1.e().d(r, "Unable to schedule " + aj3Var, th);
        }
    }

    public ky2(Context context, WorkDatabase workDatabase, a aVar, JobScheduler jobScheduler, iy2 iy2Var) {
        this.m = context;
        this.n = jobScheduler;
        this.o = iy2Var;
        this.p = workDatabase;
        this.q = aVar;
    }
}
