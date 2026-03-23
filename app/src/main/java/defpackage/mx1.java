package defpackage;

import android.content.Context;
import android.os.PowerManager;
import androidx.work.WorkerParameters;
import androidx.work.a;
import androidx.work.impl.WorkDatabase;
import defpackage.y43;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class mx1 implements hp0 {
    private static final String l = e91.i("Processor");
    private Context b;
    private a c;
    private hn2 d;
    private WorkDatabase e;
    private Map g = new HashMap();
    private Map f = new HashMap();
    private Set i = new HashSet();
    private final List j = new ArrayList();
    private PowerManager.WakeLock a = null;
    private final Object k = new Object();
    private Map h = new HashMap();

    public mx1(Context context, a aVar, hn2 hn2Var, WorkDatabase workDatabase) {
        this.b = context;
        this.c = aVar;
        this.d = hn2Var;
        this.e = workDatabase;
    }

    public static /* synthetic */ a43 b(mx1 mx1Var, ArrayList arrayList, String str) {
        arrayList.addAll(mx1Var.e.L().b(str));
        return mx1Var.e.K().r(str);
    }

    public static /* synthetic */ void c(mx1 mx1Var, x23 x23Var, boolean z) {
        synchronized (mx1Var.k) {
            try {
                Iterator it = mx1Var.j.iterator();
                while (it.hasNext()) {
                    ((ck0) it.next()).b(x23Var, z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ void d(mx1 mx1Var, j71 j71Var, y43 y43Var) {
        boolean z;
        mx1Var.getClass();
        try {
            z = ((Boolean) j71Var.get()).booleanValue();
        } catch (InterruptedException | ExecutionException unused) {
            z = true;
        }
        mx1Var.l(y43Var, z);
    }

    private y43 f(String str) {
        y43 y43Var = (y43) this.f.remove(str);
        boolean z = y43Var != null;
        if (!z) {
            y43Var = (y43) this.g.remove(str);
        }
        this.h.remove(str);
        if (z) {
            r();
        }
        return y43Var;
    }

    private y43 h(String str) {
        y43 y43Var = (y43) this.f.get(str);
        return y43Var == null ? (y43) this.g.get(str) : y43Var;
    }

    private static boolean i(String str, y43 y43Var, int i) {
        if (y43Var == null) {
            e91.e().a(l, "WorkerWrapper could not be found for " + str);
            return false;
        }
        y43Var.o(i);
        e91.e().a(l, "WorkerWrapper interrupted for " + str);
        return true;
    }

    private void l(y43 y43Var, boolean z) {
        synchronized (this.k) {
            try {
                x23 l2 = y43Var.l();
                String b = l2.b();
                if (h(b) == y43Var) {
                    f(b);
                }
                e91.e().a(l, getClass().getSimpleName() + " " + b + " executed; reschedule = " + z);
                Iterator it = this.j.iterator();
                while (it.hasNext()) {
                    ((ck0) it.next()).b(l2, z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void n(final x23 x23Var, final boolean z) {
        this.d.b().execute(new Runnable() { // from class: lx1
            @Override // java.lang.Runnable
            public final void run() {
                mx1.c(mx1.this, x23Var, z);
            }
        });
    }

    private void r() {
        synchronized (this.k) {
            try {
                if (this.f.isEmpty()) {
                    try {
                        this.b.startService(androidx.work.impl.foreground.a.g(this.b));
                    } catch (Throwable th) {
                        e91.e().d(l, "Unable to stop foreground service", th);
                    }
                    PowerManager.WakeLock wakeLock = this.a;
                    if (wakeLock != null) {
                        wakeLock.release();
                        this.a = null;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // defpackage.hp0
    public void a(String str, gp0 gp0Var) {
        synchronized (this.k) {
            try {
                e91.e().f(l, "Moving WorkSpec (" + str + ") to the foreground");
                y43 y43Var = (y43) this.g.remove(str);
                if (y43Var != null) {
                    if (this.a == null) {
                        PowerManager.WakeLock b = vz2.b(this.b, "ProcessorForegroundLck");
                        this.a = b;
                        b.acquire();
                    }
                    this.f.put(str, y43Var);
                    c70.o(this.b, androidx.work.impl.foreground.a.f(this.b, y43Var.l(), gp0Var));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e(ck0 ck0Var) {
        synchronized (this.k) {
            this.j.add(ck0Var);
        }
    }

    public a43 g(String str) {
        synchronized (this.k) {
            try {
                y43 h = h(str);
                if (h == null) {
                    return null;
                }
                return h.m();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean j(String str) {
        boolean contains;
        synchronized (this.k) {
            contains = this.i.contains(str);
        }
        return contains;
    }

    public boolean k(String str) {
        boolean z;
        synchronized (this.k) {
            z = h(str) != null;
        }
        return z;
    }

    public void m(ck0 ck0Var) {
        synchronized (this.k) {
            this.j.remove(ck0Var);
        }
    }

    public boolean o(gh2 gh2Var) {
        return p(gh2Var, null);
    }

    public boolean p(gh2 gh2Var, WorkerParameters.a aVar) {
        Throwable th;
        x23 a = gh2Var.a();
        final String b = a.b();
        final ArrayList arrayList = new ArrayList();
        a43 a43Var = (a43) this.e.B(new Callable() { // from class: jx1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return mx1.b(mx1.this, arrayList, b);
            }
        });
        if (a43Var == null) {
            e91.e().k(l, "Didn't find WorkSpec for id " + a);
            n(a, false);
            return false;
        }
        synchronized (this.k) {
            try {
                try {
                    try {
                        if (k(b)) {
                            Set set = (Set) this.h.get(b);
                            if (((gh2) set.iterator().next()).a().a() == a.a()) {
                                set.add(gh2Var);
                                e91.e().a(l, "Work " + a + " is already enqueued for processing");
                            } else {
                                n(a, false);
                            }
                            return false;
                        }
                        if (a43Var.f() != a.a()) {
                            n(a, false);
                            return false;
                        }
                        final y43 a2 = new y43.a(this.b, this.c, this.d, this, this.e, a43Var, arrayList).k(aVar).a();
                        final j71 q = a2.q();
                        q.a(new Runnable() { // from class: kx1
                            @Override // java.lang.Runnable
                            public final void run() {
                                mx1.d(mx1.this, q, a2);
                            }
                        }, this.d.b());
                        this.g.put(b, a2);
                        HashSet hashSet = new HashSet();
                        hashSet.add(gh2Var);
                        this.h.put(b, hashSet);
                        e91.e().a(l, getClass().getSimpleName() + ": processing " + a);
                        return true;
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                th = th;
                throw th;
            }
        }
    }

    public boolean q(String str, int i) {
        y43 f;
        synchronized (this.k) {
            e91.e().a(l, "Processor cancelling " + str);
            this.i.add(str);
            f = f(str);
        }
        return i(str, f, i);
    }

    public boolean s(gh2 gh2Var, int i) {
        y43 f;
        String b = gh2Var.a().b();
        synchronized (this.k) {
            f = f(b);
        }
        return i(b, f, i);
    }

    public boolean t(gh2 gh2Var, int i) {
        String b = gh2Var.a().b();
        synchronized (this.k) {
            try {
                if (this.f.get(b) == null) {
                    Set set = (Set) this.h.get(b);
                    if (set != null && set.contains(gh2Var)) {
                        return i(b, f(b), i);
                    }
                    return false;
                }
                e91.e().a(l, "Ignored stopWork. WorkerWrapper " + b + " is in foreground");
                return false;
            } finally {
            }
        }
    }
}
