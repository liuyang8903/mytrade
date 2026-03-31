package defpackage;

import android.app.job.JobInfo;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.impl.background.systemjob.SystemJobService;
import defpackage.x60;
import java.util.Iterator;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class iy2 {
    private static final String d = ge1.i("SystemJobInfoConverter");
    private final ComponentName a;
    private final l10 b;
    private final boolean c;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[yt1.values().length];
            a = iArr;
            try {
                iArr[yt1.m.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[yt1.n.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[yt1.o.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[yt1.p.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[yt1.q.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    iy2(Context context, l10 l10Var, boolean z) {
        this.b = l10Var;
        this.a = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
        this.c = z;
    }

    private static JobInfo.TriggerContentUri b(x60.c cVar) {
        boolean b = cVar.b();
        hy2.a();
        return gy2.a(cVar.a(), b ? 1 : 0);
    }

    static int c(yt1 yt1Var) {
        int i = a.a[yt1Var.ordinal()];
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
        ge1.e().a(d, "API version too low. Cannot convert network type value " + yt1Var);
        return 1;
    }

    static void d(JobInfo.Builder builder, yt1 yt1Var) {
        if (Build.VERSION.SDK_INT < 30 || yt1Var != yt1.r) {
            builder.setRequiredNetworkType(c(yt1Var));
        } else {
            builder.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
        }
    }

    JobInfo a(aj3 aj3Var, int i) {
        String l;
        x60 x60Var = aj3Var.j;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", aj3Var.a);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", aj3Var.g());
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", aj3Var.o());
        JobInfo.Builder extras = new JobInfo.Builder(i, this.a).setRequiresCharging(x60Var.i()).setRequiresDeviceIdle(x60Var.j()).setExtras(persistableBundle);
        NetworkRequest d2 = x60Var.d();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 28 || d2 == null) {
            d(extras, x60Var.f());
        } else {
            jy2.a(extras, d2);
        }
        if (!x60Var.j()) {
            extras.setBackoffCriteria(aj3Var.m, aj3Var.l == sb.n ? 0 : 1);
        }
        long max = Math.max(aj3Var.c() - this.b.a(), 0L);
        if (i2 <= 28) {
            extras.setMinimumLatency(max);
        } else if (max > 0) {
            extras.setMinimumLatency(max);
        } else if (!aj3Var.q && this.c) {
            extras.setImportantWhileForeground(true);
        }
        if (i2 >= 24 && x60Var.g()) {
            Iterator it = x60Var.c().iterator();
            while (it.hasNext()) {
                extras.addTriggerContentUri(b((x60.c) it.next()));
            }
            extras.setTriggerContentUpdateDelay(x60Var.b());
            extras.setTriggerContentMaxDelay(x60Var.a());
        }
        extras.setPersisted(false);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            extras.setRequiresBatteryNotLow(x60Var.h());
            extras.setRequiresStorageNotLow(x60Var.k());
        }
        boolean z = aj3Var.k > 0;
        boolean z2 = max > 0;
        if (i3 >= 31 && aj3Var.q && !z && !z2) {
            extras.setExpedited(true);
        }
        if (i3 >= 35 && (l = aj3Var.l()) != null) {
            extras.setTraceTag(l);
        }
        return extras.build();
    }
}
