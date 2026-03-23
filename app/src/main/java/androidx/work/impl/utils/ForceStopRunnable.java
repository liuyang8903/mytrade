package androidx.work.impl.utils;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.a;
import defpackage.a43;
import defpackage.b43;
import defpackage.dp0;
import defpackage.e91;
import defpackage.ew2;
import defpackage.fm2;
import defpackage.ix1;
import defpackage.l33;
import defpackage.s23;
import defpackage.s33;
import defpackage.sw1;
import defpackage.t50;
import defpackage.z23;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ForceStopRunnable implements Runnable {
    private static final String q = e91.i("ForceStopRunnable");
    private static final long r = TimeUnit.DAYS.toMillis(3650);
    private final Context m;
    private final l33 n;
    private final sw1 o;
    private int p = 0;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class BroadcastReceiver extends android.content.BroadcastReceiver {
        private static final String a = e91.i("ForceStopRunnable$Rcvr");

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || !"ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
                return;
            }
            e91.e().j(a, "Rescheduling alarm that keeps track of force-stops.");
            ForceStopRunnable.g(context);
        }
    }

    public ForceStopRunnable(Context context, l33 l33Var) {
        this.m = context.getApplicationContext();
        this.n = l33Var;
        this.o = l33Var.n();
    }

    static Intent c(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        return intent;
    }

    private static PendingIntent d(Context context, int i) {
        return PendingIntent.getBroadcast(context, -1, c(context), i);
    }

    static void g(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent d = d(context, Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728);
        long currentTimeMillis = System.currentTimeMillis() + r;
        if (alarmManager != null) {
            alarmManager.setExact(0, currentTimeMillis, d);
        }
    }

    public boolean a() {
        boolean i = Build.VERSION.SDK_INT >= 23 ? fm2.i(this.m, this.n.r()) : false;
        WorkDatabase r2 = this.n.r();
        b43 K = r2.K();
        s33 J = r2.J();
        r2.e();
        try {
            List<a43> m = K.m();
            boolean z = (m == null || m.isEmpty()) ? false : true;
            if (z) {
                for (a43 a43Var : m) {
                    K.i(z23.c.ENQUEUED, a43Var.a);
                    K.h(a43Var.a, -512);
                    K.c(a43Var.a, -1L);
                }
            }
            J.b();
            r2.D();
            r2.i();
            return z || i;
        } catch (Throwable th) {
            r2.i();
            throw th;
        }
    }

    public void b() {
        boolean a = a();
        if (h()) {
            e91.e().a(q, "Rescheduling Workers.");
            this.n.u();
            this.n.n().e(false);
        } else if (e()) {
            e91.e().a(q, "Application was force-stopped, rescheduling.");
            this.n.u();
            this.o.d(this.n.k().a().a());
        } else if (a) {
            e91.e().a(q, "Found unfinished work, scheduling it.");
            a.f(this.n.k(), this.n.r(), this.n.p());
        }
    }

    public boolean e() {
        List historicalProcessExitReasons;
        int reason;
        long timestamp;
        try {
            int i = Build.VERSION.SDK_INT;
            PendingIntent d = d(this.m, i >= 31 ? 570425344 : 536870912);
            if (i >= 30) {
                if (d != null) {
                    d.cancel();
                }
                historicalProcessExitReasons = ((ActivityManager) this.m.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                    long a = this.o.a();
                    for (int i2 = 0; i2 < historicalProcessExitReasons.size(); i2++) {
                        ApplicationExitInfo a2 = dp0.a(historicalProcessExitReasons.get(i2));
                        reason = a2.getReason();
                        if (reason == 10) {
                            timestamp = a2.getTimestamp();
                            if (timestamp >= a) {
                                return true;
                            }
                        }
                    }
                }
            } else if (d == null) {
                g(this.m);
                return true;
            }
            return false;
        } catch (IllegalArgumentException e) {
            e = e;
            e91.e().l(q, "Ignoring exception", e);
            return true;
        } catch (SecurityException e2) {
            e = e2;
            e91.e().l(q, "Ignoring exception", e);
            return true;
        }
    }

    public boolean f() {
        androidx.work.a k = this.n.k();
        if (TextUtils.isEmpty(k.c())) {
            e91.e().a(q, "The default process name was not specified.");
            return true;
        }
        boolean b = ix1.b(this.m, k);
        e91.e().a(q, "Is default app process = " + b);
        return b;
    }

    public boolean h() {
        return this.n.n().b();
    }

    public void i(long j) {
        try {
            Thread.sleep(j);
        } catch (InterruptedException unused) {
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        int i;
        try {
            if (f()) {
                while (true) {
                    try {
                        s23.d(this.m);
                        e91.e().a(q, "Performing cleanup operations.");
                        try {
                            b();
                            break;
                        } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteFullException | SQLiteTableLockedException e) {
                            i = this.p + 1;
                            this.p = i;
                            if (i >= 3) {
                                String str = ew2.a(this.m) ? "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store." : "WorkManager can't be accessed from direct boot, because credential encrypted storage isn't accessible.\nDon't access or initialise WorkManager from directAware components. See https://developer.android.com/training/articles/direct-boot";
                                e91 e2 = e91.e();
                                String str2 = q;
                                e2.d(str2, str, e);
                                IllegalStateException illegalStateException = new IllegalStateException(str, e);
                                t50 e3 = this.n.k().e();
                                if (e3 == null) {
                                    throw illegalStateException;
                                }
                                e91.e().b(str2, "Routing exception to the specified exception handler", illegalStateException);
                                e3.accept(illegalStateException);
                            } else {
                                e91.e().b(q, "Retrying after " + (i * 300), e);
                                i(((long) this.p) * 300);
                            }
                        }
                        e91.e().b(q, "Retrying after " + (i * 300), e);
                        i(((long) this.p) * 300);
                    } catch (SQLiteException e4) {
                        e91.e().c(q, "Unexpected SQLite exception during migrations");
                        IllegalStateException illegalStateException2 = new IllegalStateException("Unexpected SQLite exception during migrations", e4);
                        t50 e5 = this.n.k().e();
                        if (e5 == null) {
                            throw illegalStateException2;
                        }
                        e5.accept(illegalStateException2);
                    }
                }
            }
        } finally {
            this.n.t();
        }
    }
}
