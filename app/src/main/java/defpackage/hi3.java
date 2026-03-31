package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Build;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.b;
import androidx.work.impl.utils.ForceStopRunnable;
import defpackage.ge1;
import java.util.List;
import java.util.UUID;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class hi3 extends ei3 {
    private static final String m = ge1.i("WorkManagerImpl");
    private static hi3 n = null;
    private static hi3 o = null;
    private static final Object p = new Object();
    private Context b;
    private androidx.work.a c;
    private WorkDatabase d;
    private kz2 e;
    private List f;
    private q62 g;
    private m52 h;
    private boolean i = false;
    private BroadcastReceiver.PendingResult j;
    private final n33 k;
    private final w90 l;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class a {
        static boolean a(Context context) {
            boolean isDeviceProtectedStorage;
            isDeviceProtectedStorage = context.isDeviceProtectedStorage();
            return isDeviceProtectedStorage;
        }
    }

    public hi3(Context context, androidx.work.a aVar, kz2 kz2Var, WorkDatabase workDatabase, List list, q62 q62Var, n33 n33Var) {
        Context applicationContext = context.getApplicationContext();
        if (Build.VERSION.SDK_INT >= 24 && a.a(applicationContext)) {
            throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
        }
        ge1.h(new ge1.a(aVar.j()));
        this.b = applicationContext;
        this.e = kz2Var;
        this.d = workDatabase;
        this.g = q62Var;
        this.k = n33Var;
        this.c = aVar;
        this.f = list;
        w90 f = b.f(kz2Var);
        this.l = f;
        this.h = new m52(this.d);
        androidx.work.impl.a.e(list, this.g, kz2Var.c(), this.d, aVar);
        this.e.d(new ForceStopRunnable(applicationContext, this));
        u73.c(f, this.b, aVar, workDatabase);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0018, code lost:
    
        r3 = r3.getApplicationContext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x001e, code lost:
    
        if (defpackage.hi3.o != null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0020, code lost:
    
        defpackage.hi3.o = androidx.work.impl.b.c(r3, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0026, code lost:
    
        defpackage.hi3.n = defpackage.hi3.o;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void g(android.content.Context r3, androidx.work.a r4) {
        /*
            java.lang.Object r0 = defpackage.hi3.p
            monitor-enter(r0)
            hi3 r1 = defpackage.hi3.n     // Catch: java.lang.Throwable -> L14
            if (r1 == 0) goto L16
            hi3 r2 = defpackage.hi3.o     // Catch: java.lang.Throwable -> L14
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
            hi3 r1 = defpackage.hi3.o     // Catch: java.lang.Throwable -> L14
            if (r1 != 0) goto L26
            hi3 r3 = androidx.work.impl.b.c(r3, r4)     // Catch: java.lang.Throwable -> L14
            defpackage.hi3.o = r3     // Catch: java.lang.Throwable -> L14
        L26:
            hi3 r3 = defpackage.hi3.o     // Catch: java.lang.Throwable -> L14
            defpackage.hi3.n = r3     // Catch: java.lang.Throwable -> L14
        L2a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            return
        L2c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hi3.g(android.content.Context, androidx.work.a):void");
    }

    public static /* synthetic */ b83 h(hi3 hi3Var) {
        ky2.a(hi3Var.j());
        hi3Var.r().W().A();
        androidx.work.impl.a.f(hi3Var.k(), hi3Var.r(), hi3Var.p());
        return b83.a;
    }

    public static hi3 l() {
        synchronized (p) {
            try {
                hi3 hi3Var = n;
                if (hi3Var != null) {
                    return hi3Var;
                }
                return o;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static hi3 m(Context context) {
        hi3 l;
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

    @Override // defpackage.ei3
    public tg3 b(List list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("beginWith needs at least one OneTimeWorkRequest.");
        }
        return new vg3(this, list);
    }

    @Override // defpackage.ei3
    public rz1 d(List list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
        }
        return new vg3(this, list).a();
    }

    @Override // defpackage.ei3
    public nr0 f(UUID uuid) {
        return cj3.a(r().W(), uuid);
    }

    public rz1 i(UUID uuid) {
        return ij.e(uuid, this);
    }

    public Context j() {
        return this.b;
    }

    public androidx.work.a k() {
        return this.c;
    }

    public m52 n() {
        return this.h;
    }

    public q62 o() {
        return this.g;
    }

    public List p() {
        return this.f;
    }

    public n33 q() {
        return this.k;
    }

    public WorkDatabase r() {
        return this.d;
    }

    public kz2 s() {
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
        l33.a(k().n(), "ReschedulingWork", new lv0() { // from class: fi3
            @Override // defpackage.lv0
            public final Object invoke() {
                return hi3.h(hi3.this);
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

    public void w(uh3 uh3Var, int i) {
        this.e.d(new cu2(this.g, new qs2(uh3Var), true, i));
    }
}
