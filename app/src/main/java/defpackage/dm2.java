package defpackage;

import android.app.job.JobInfo;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.impl.background.systemjob.SystemJobService;
import defpackage.q50;
import java.util.Iterator;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class dm2 {
    private static final String d = e91.i("SystemJobInfoConverter");
    private final ComponentName a;
    private final s00 b;
    private final boolean c;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[mn1.values().length];
            a = iArr;
            try {
                iArr[mn1.NOT_REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[mn1.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[mn1.UNMETERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[mn1.NOT_ROAMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[mn1.METERED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    dm2(Context context, s00 s00Var, boolean z) {
        this.b = s00Var;
        this.a = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
        this.c = z;
    }

    private static JobInfo.TriggerContentUri b(q50.c cVar) {
        boolean b = cVar.b();
        sl2.a();
        return cm2.a(cVar.a(), b ? 1 : 0);
    }

    static int c(mn1 mn1Var) {
        int i = a.a[mn1Var.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 3) {
            return 2;
        }
        if (i != 4) {
            if (i == 5 && Build.VERSION.SDK_INT >= 26) {
                return 4;
            }
        } else if (Build.VERSION.SDK_INT >= 24) {
            return 3;
        }
        e91.e().a(d, "API version too low. Cannot convert network type value " + mn1Var);
        return 1;
    }

    static void d(JobInfo.Builder builder, mn1 mn1Var) {
        if (Build.VERSION.SDK_INT < 30 || mn1Var != mn1.TEMPORARILY_UNMETERED) {
            builder.setRequiredNetworkType(c(mn1Var));
        } else {
            builder.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
        }
    }

    JobInfo a(a43 a43Var, int i) {
        String k;
        q50 q50Var = a43Var.j;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", a43Var.a);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", a43Var.f());
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", a43Var.n());
        JobInfo.Builder extras = new JobInfo.Builder(i, this.a).setRequiresCharging(q50Var.i()).setRequiresDeviceIdle(q50Var.j()).setExtras(persistableBundle);
        NetworkRequest d2 = q50Var.d();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 28 || d2 == null) {
            d(extras, q50Var.f());
        } else {
            em2.a(extras, d2);
        }
        if (!q50Var.j()) {
            extras.setBackoffCriteria(a43Var.m, a43Var.l == ob.LINEAR ? 0 : 1);
        }
        long max = Math.max(a43Var.c() - this.b.a(), 0L);
        if (i2 <= 28) {
            extras.setMinimumLatency(max);
        } else if (max > 0) {
            extras.setMinimumLatency(max);
        } else if (!a43Var.q && this.c) {
            extras.setImportantWhileForeground(true);
        }
        if (i2 >= 24 && q50Var.g()) {
            Iterator it = q50Var.c().iterator();
            while (it.hasNext()) {
                extras.addTriggerContentUri(b((q50.c) it.next()));
            }
            extras.setTriggerContentUpdateDelay(q50Var.b());
            extras.setTriggerContentMaxDelay(q50Var.a());
        }
        extras.setPersisted(false);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            extras.setRequiresBatteryNotLow(q50Var.h());
            extras.setRequiresStorageNotLow(q50Var.k());
        }
        boolean z = a43Var.k > 0;
        boolean z2 = max > 0;
        if (i3 >= 31 && a43Var.q && !z && !z2) {
            extras.setExpedited(true);
        }
        if (i3 >= 35 && (k = a43Var.k()) != null) {
            extras.setTraceTag(k);
        }
        return extras.build();
    }
}
