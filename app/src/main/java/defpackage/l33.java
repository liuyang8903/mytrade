package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Build;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.j;
import androidx.work.impl.utils.ForceStopRunnable;
import defpackage.e91;
import java.util.List;
import java.util.UUID;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class l33 extends i33 {
    private static final String m = e91.i("WorkManagerImpl");
    private static l33 n = null;
    private static l33 o = null;
    private static final Object p = new Object();
    private Context b;
    private androidx.work.a c;
    private WorkDatabase d;
    private hn2 e;
    private List f;
    private mx1 g;
    private sw1 h;
    private boolean i = false;
    private BroadcastReceiver.PendingResult j;
    private final br2 k;
    private final l80 l;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class a {
        static boolean a(Context context) {
            boolean isDeviceProtectedStorage;
            isDeviceProtectedStorage = context.isDeviceProtectedStorage();
            return isDeviceProtectedStorage;
        }
    }

    public l33(Context context, androidx.work.a aVar, hn2 hn2Var, WorkDatabase workDatabase, List list, mx1 mx1Var, br2 br2Var) {
        Context applicationContext = context.getApplicationContext();
        if (Build.VERSION.SDK_INT >= 24 && a.a(applicationContext)) {
            throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
        }
        e91.h(new e91.a(aVar.j()));
        this.b = applicationContext;
        this.e = hn2Var;
        this.d = workDatabase;
        this.g = mx1Var;
        this.k = br2Var;
        this.c = aVar;
        this.f = list;
        l80 f = j.f(hn2Var);
        this.l = f;
        this.h = new sw1(this.d);
        androidx.work.impl.a.e(list, this.g, hn2Var.c(), this.d, aVar);
        this.e.d(new ForceStopRunnable(applicationContext, this));
        ku2.c(f, this.b, aVar, workDatabase);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0018, code lost:
    
        r3 = r3.getApplicationContext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x001e, code lost:
    
        if (defpackage.l33.o != null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0020, code lost:
    
        defpackage.l33.o = androidx.work.impl.j.c(r3, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0026, code lost:
    
        defpackage.l33.n = defpackage.l33.o;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void g(android.content.Context r3, androidx.work.a r4) {
        /*
            java.lang.Object r0 = defpackage.l33.p
            monitor-enter(r0)
            l33 r1 = defpackage.l33.n     // Catch: java.lang.Throwable -> L14
            if (r1 == 0) goto L16
            l33 r2 = defpackage.l33.o     // Catch: java.lang.Throwable -> L14
            if (r2 != 0) goto Lc
            goto L16
        Lc:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L14
            java.lang.String r4 = "WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information."
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L14
            throw r3     // Catch: java.lang.Throwable -> L14
        L14:
            r3 = move-exception
            goto L2c
        L16:
            if (r1 != 0) goto L2a
            android.content.Context r3 = r3.getApplicationContext()     // Catch: java.lang.Throwable -> L14
            l33 r1 = defpackage.l33.o     // Catch: java.lang.Throwable -> L14
            if (r1 != 0) goto L26
            l33 r3 = androidx.work.impl.j.c(r3, r4)     // Catch: java.lang.Throwable -> L14
            defpackage.l33.o = r3     // Catch: java.lang.Throwable -> L14
        L26:
            l33 r3 = defpackage.l33.o     // Catch: java.lang.Throwable -> L14
            defpackage.l33.n = r3     // Catch: java.lang.Throwable -> L14
        L2a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            return
        L2c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l33.g(android.content.Context, androidx.work.a):void");
    }

    public static /* synthetic */ qu2 h(l33 l33Var) {
        if (Build.VERSION.SDK_INT >= 23) {
            fm2.a(l33Var.j());
        }
        l33Var.r().K().A();
        androidx.work.impl.a.f(l33Var.k(), l33Var.r(), l33Var.p());
        return qu2.a;
    }

    public static l33 l() {
        synchronized (p) {
            try {
                l33 l33Var = n;
                if (l33Var != null) {
                    return l33Var;
                }
                return o;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static l33 m(Context context) {
        l33 l;
        synchronized (p) {
            try {
                l = l();
                if (l == null) {
                    context.getApplicationContext();
                    throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return l;
    }

    @Override // defpackage.i33
    public n23 b(List list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("beginWith needs at least one OneTimeWorkRequest.");
        }
        return new p23(this, list);
    }

    @Override // defpackage.i33
    public rr1 d(List list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
        }
        return new p23(this, list).a();
    }

    @Override // defpackage.i33
    public vn0 f(UUID uuid) {
        return c43.a(r().K(), uuid);
    }

    public rr1 i(UUID uuid) {
        return si.e(uuid, this);
    }

    public Context j() {
        return this.b;
    }

    public androidx.work.a k() {
        return this.c;
    }

    public sw1 n() {
        return this.h;
    }

    public mx1 o() {
        return this.g;
    }

    public List p() {
        return this.f;
    }

    public br2 q() {
        return this.k;
    }

    public WorkDatabase r() {
        return this.d;
    }

    public hn2 s() {
        return this.e;
    }

    public void t() {
        synchronized (p) {
            try {
                this.i = true;
                BroadcastReceiver.PendingResult pendingResult = this.j;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.j = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void u() {
        zq2.a(k().n(), "ReschedulingWork", new jr0() { // from class: j33
            @Override // defpackage.jr0
            public final Object b() {
                return l33.h(l33.this);
            }
        });
    }

    public void v(BroadcastReceiver.PendingResult pendingResult) {
        synchronized (p) {
            try {
                BroadcastReceiver.PendingResult pendingResult2 = this.j;
                if (pendingResult2 != null) {
                    pendingResult2.finish();
                }
                this.j = pendingResult;
                if (this.i) {
                    pendingResult.finish();
                    this.j = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void w(x23 x23Var, int i) {
        this.e.d(new ii2(this.g, new gh2(x23Var), true, i));
    }
}
