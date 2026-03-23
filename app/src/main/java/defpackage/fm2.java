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
import defpackage.z23;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class fm2 implements b92 {
    private static final String r = e91.i("SystemJobScheduler");
    private final Context m;
    private final JobScheduler n;
    private final dm2 o;
    private final WorkDatabase p;
    private final a q;

    public fm2(Context context, WorkDatabase workDatabase, a aVar) {
        this(context, workDatabase, aVar, j31.c(context), new dm2(context, aVar.a(), aVar.s()));
    }

    public static void a(Context context) {
        if (Build.VERSION.SDK_INT >= 34) {
            j31.c(context).cancelAll();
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
            e91.e().d(r, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i)), th);
        }
    }

    private static List f(Context context, JobScheduler jobScheduler, String str) {
        List<JobInfo> g = g(context, jobScheduler);
        if (g == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(2);
        for (JobInfo jobInfo : g) {
            x23 h = h(jobInfo);
            if (h != null && str.equals(h.b())) {
                arrayList.add(Integer.valueOf(jobInfo.getId()));
            }
        }
        return arrayList;
    }

    static List g(Context context, JobScheduler jobScheduler) {
        List<JobInfo> b = j31.b(jobScheduler);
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

    private static x23 h(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (!extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new x23(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    public static boolean i(Context context, WorkDatabase workDatabase) {
        JobScheduler c = j31.c(context);
        List<JobInfo> g = g(context, c);
        List a = workDatabase.H().a();
        boolean z = false;
        HashSet hashSet = new HashSet(g != null ? g.size() : 0);
        if (g != null && !g.isEmpty()) {
            for (JobInfo jobInfo : g) {
                x23 h = h(jobInfo);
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
                e91.e().a(r, "Reconciling jobs");
                z = true;
                break;
            }
        }
        if (!z) {
            return z;
        }
        workDatabase.e();
        try {
            b43 K = workDatabase.K();
            Iterator it2 = a.iterator();
            while (it2.hasNext()) {
                K.c((String) it2.next(), -1L);
            }
            workDatabase.D();
            workDatabase.i();
            return z;
        } catch (Throwable th) {
            workDatabase.i();
            throw th;
        }
    }

    @Override // defpackage.b92
    public boolean c() {
        return true;
    }

    @Override // defpackage.b92
    public void d(String str) {
        List f = f(this.m, this.n, str);
        if (f == null || f.isEmpty()) {
            return;
        }
        Iterator it = f.iterator();
        while (it.hasNext()) {
            b(this.n, ((Integer) it.next()).intValue());
        }
        this.p.H().f(str);
    }

    @Override // defpackage.b92
    public void e(a43... a43VarArr) {
        List f;
        xx0 xx0Var = new xx0(this.p);
        for (a43 a43Var : a43VarArr) {
            this.p.e();
            try {
                a43 r2 = this.p.K().r(a43Var.a);
                if (r2 == null) {
                    e91.e().k(r, "Skipping scheduling " + a43Var.a + " because it's no longer in the DB");
                    this.p.D();
                } else if (r2.b != z23.c.ENQUEUED) {
                    e91.e().k(r, "Skipping scheduling " + a43Var.a + " because it is no longer enqueued");
                    this.p.D();
                } else {
                    x23 a = g43.a(a43Var);
                    ml2 b = this.p.H().b(a);
                    int e = b != null ? b.c : xx0Var.e(this.q.i(), this.q.g());
                    if (b == null) {
                        this.p.H().d(ql2.a(a, e));
                    }
                    j(a43Var, e);
                    if (Build.VERSION.SDK_INT == 23 && (f = f(this.m, this.n, a43Var.a)) != null) {
                        int indexOf = f.indexOf(Integer.valueOf(e));
                        if (indexOf >= 0) {
                            f.remove(indexOf);
                        }
                        j(a43Var, !f.isEmpty() ? ((Integer) f.get(0)).intValue() : xx0Var.e(this.q.i(), this.q.g()));
                    }
                    this.p.D();
                }
            } finally {
                this.p.i();
            }
        }
    }

    public void j(a43 a43Var, int i) {
        JobInfo a = this.o.a(a43Var, i);
        e91 e = e91.e();
        String str = r;
        e.a(str, "Scheduling work ID " + a43Var.a + "Job ID " + i);
        try {
            if (this.n.schedule(a) == 0) {
                e91.e().k(str, "Unable to schedule work ID " + a43Var.a);
                if (a43Var.q && a43Var.r == js1.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    a43Var.q = false;
                    e91.e().a(str, String.format("Scheduling a non-expedited job (work ID %s)", a43Var.a));
                    j(a43Var, i);
                }
            }
        } catch (IllegalStateException e2) {
            String a2 = j31.a(this.m, this.p, this.q);
            e91.e().c(r, a2);
            IllegalStateException illegalStateException = new IllegalStateException(a2, e2);
            t50 l = this.q.l();
            if (l == null) {
                throw illegalStateException;
            }
            l.accept(illegalStateException);
        } catch (Throwable th) {
            e91.e().d(r, "Unable to schedule " + a43Var, th);
        }
    }

    public fm2(Context context, WorkDatabase workDatabase, a aVar, JobScheduler jobScheduler, dm2 dm2Var) {
        this.m = context;
        this.n = jobScheduler;
        this.o = dm2Var;
        this.p = workDatabase;
        this.q = aVar;
    }
}
