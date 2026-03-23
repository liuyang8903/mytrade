package androidx.work.impl.background.systemalarm;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import androidx.work.impl.WorkDatabase;
import defpackage.e91;
import defpackage.ml2;
import defpackage.ol2;
import defpackage.ql2;
import defpackage.x23;
import defpackage.xx0;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract class a {
    private static final String a = e91.i("Alarms");

    public static void a(Context context, WorkDatabase workDatabase, x23 x23Var) {
        ol2 H = workDatabase.H();
        ml2 b = H.b(x23Var);
        if (b != null) {
            b(context, x23Var, b.c);
            e91.e().a(a, "Removing SystemIdInfo for workSpecId (" + x23Var + ")");
            H.c(x23Var);
        }
    }

    private static void b(Context context, x23 x23Var, int i) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i, b.c(context, x23Var), Build.VERSION.SDK_INT >= 23 ? 603979776 : 536870912);
        if (service == null || alarmManager == null) {
            return;
        }
        e91.e().a(a, "Cancelling existing alarm with (workSpecId, systemId) (" + x23Var + ", " + i + ")");
        alarmManager.cancel(service);
    }

    public static void c(Context context, WorkDatabase workDatabase, x23 x23Var, long j) {
        ol2 H = workDatabase.H();
        ml2 b = H.b(x23Var);
        if (b != null) {
            b(context, x23Var, b.c);
            d(context, x23Var, b.c, j);
        } else {
            int c = new xx0(workDatabase).c();
            H.d(ql2.a(x23Var, c));
            d(context, x23Var, c, j);
        }
    }

    private static void d(Context context, x23 x23Var, int i, long j) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i, b.c(context, x23Var), Build.VERSION.SDK_INT >= 23 ? 201326592 : 134217728);
        if (alarmManager != null) {
            alarmManager.setExact(0, j, service);
        }
    }
}
