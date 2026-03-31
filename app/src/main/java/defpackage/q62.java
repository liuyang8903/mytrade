package defpackage;

import android.content.Context;
import android.os.PowerManager;
import androidx.work.WorkerParameters;
import androidx.work.a;
import androidx.work.impl.WorkDatabase;
import defpackage.dl3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class q62 implements et0 {
    private static final String l = ge1.i("Processor");
    private Context b;
    private a c;
    private kz2 d;
    private WorkDatabase e;
    private Map g = new HashMap();
    private Map f = new HashMap();
    private Set i = new HashSet();
    private final List j = new ArrayList();
    private PowerManager.WakeLock a = null;
    private final Object k = new Object();
    private Map h = new HashMap();

    public q62(Context context, a aVar, kz2 kz2Var, WorkDatabase workDatabase) {
        this.b = context;
        this.c = aVar;
        this.d = kz2Var;
        this.e = workDatabase;
    }

    public static /* synthetic */ aj3 b(q62 q62Var, ArrayList arrayList, String str) {
        arrayList.addAll(q62Var.e.X().b(str));
        return q62Var.e.W().r(str);
    }

    public static /* synthetic */ void c(q62 q62Var, uh3 uh3Var, boolean z) {
        synchronized (q62Var.k) {
            try {
                Iterator it = q62Var.j.iterator();
                while (it.hasNext()) {
                    ((qm0) it.next()).b(uh3Var, z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ void d(q62 q62Var, mc1 mc1Var, dl3 dl3Var) {
        boolean z;
        q62Var.getClass();
        try {
            z = ((Boolean) mc1Var.get()).booleanValue();
        } catch (InterruptedException | ExecutionException unused) {
            z = true;
        }
        q62Var.l(dl3Var, z);
    }

    private dl3 f(String str) {
        dl3 dl3Var = (dl3) this.f.remove(str);
        boolean z = dl3Var != null;
        if (!z) {
            dl3Var = (dl3) this.g.remove(str);
        }
        this.h.remove(str);
        if (z) {
            q();
        }
        return dl3Var;
    }

    private dl3 h(String str) {
        dl3 dl3Var = (dl3) this.f.get(str);
        return dl3Var == null ? (dl3) this.g.get(str) : dl3Var;
    }

    private static boolean i(String str, dl3 dl3Var, int i) {
        if (dl3Var == null) {
            ge1.e().a(l, "WorkerWrapper could not be found for " + str);
            return false;
        }
        dl3Var.o(i);
        ge1.e().a(l, "WorkerWrapper interrupted for " + str);
        return true;
    }

    private void l(dl3 dl3Var, boolean z) {
        synchronized (this.k) {
            try {
                uh3 l2 = dl3Var.l();
                String b = l2.b();
                if (h(b) == dl3Var) {
                    f(b);
                }
                ge1.e().a(l, getClass().getSimpleName() + " " + b + " executed; reschedule = " + z);
                Iterator it = this.j.iterator();
                while (it.hasNext()) {
                    ((qm0) it.next()).b(l2, z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void n(final uh3 uh3Var, final boolean z) {
        this.d.b().execute(new Runnable() { // from class: p62
            @Override // java.lang.Runnable
            public final void run() {
                q62.c(q62.this, uh3Var, z);
            }
        });
    }

    private void q() {
        synchronized (this.k) {
            try {
                if (this.f.isEmpty()) {
                    try {
                        this.b.startService(androidx.work.impl.foreground.a.g(this.b));
                    } catch (Throwable th) {
                        ge1.e().d(l, "Unable to stop foreground service", th);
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

    @Override // defpackage.et0
    public void a(String str, dt0 dt0Var) {
        synchronized (this.k) {
            try {
                ge1.e().f(l, "Moving WorkSpec (" + str + ") to the foreground");
                dl3 dl3Var = (dl3) this.g.remove(str);
                if (dl3Var != null) {
                    if (this.a == null) {
                        PowerManager.WakeLock a = qd3.a(this.b, "ProcessorForegroundLck");
                        this.a = a;
                        a.acquire();
                    }
                    this.f.put(str, dl3Var);
                    i80.m(this.b, androidx.work.impl.foreground.a.f(this.b, dl3Var.l(), dt0Var));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e(qm0 qm0Var) {
        synchronized (this.k) {
            this.j.add(qm0Var);
        }
    }

    public aj3 g(String str) {
        synchronized (this.k) {
            try {
                dl3 h = h(str);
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

    public void m(qm0 qm0Var) {
        synchronized (this.k) {
            this.j.remove(qm0Var);
        }
    }

    public boolean o(qs2 qs2Var, WorkerParameters.a aVar) {
        Throwable th;
        uh3 a = qs2Var.a();
        final String b = a.b();
        final ArrayList arrayList = new ArrayList();
        aj3 aj3Var = (aj3) this.e.N(new Callable() { // from class: n62
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return q62.b(q62.this, arrayList, b);
            }
        });
        if (aj3Var == null) {
            ge1.e().k(l, "Didn't find WorkSpec for id " + a);
            n(a, false);
            return false;
        }
        synchronized (this.k) {
            try {
                try {
                    try {
                        if (k(b)) {
                            Set set = (Set) this.h.get(b);
                            if (((qs2) set.iterator().next()).a().a() == a.a()) {
                                set.add(qs2Var);
                                ge1.e().a(l, "Work " + a + " is already enqueued for processing");
                            } else {
                                n(a, false);
                            }
                            return false;
                        }
                        if (aj3Var.g() != a.a()) {
                            n(a, false);
                            return false;
                        }
                        final dl3 a2 = new dl3.a(this.b, this.c, this.d, this, this.e, aj3Var, arrayList).k(aVar).a();
                        final mc1 q = a2.q();
                        q.d(new Runnable() { // from class: o62
                            @Override // java.lang.Runnable
                            public final void run() {
                                q62.d(q62.this, q, a2);
                            }
                        }, this.d.b());
                        this.g.put(b, a2);
                        HashSet hashSet = new HashSet();
                        hashSet.add(qs2Var);
                        this.h.put(b, hashSet);
                        ge1.e().a(l, getClass().getSimpleName() + ": processing " + a);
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

    public boolean p(String str, int i) {
        dl3 f;
        synchronized (this.k) {
            ge1.e().a(l, "Processor cancelling " + str);
            this.i.add(str);
            f = f(str);
        }
        return i(str, f, i);
    }

    public boolean r(qs2 qs2Var, int i) {
        dl3 f;
        String b = qs2Var.a().b();
        synchronized (this.k) {
            f = f(b);
        }
        return i(b, f, i);
    }

    public boolean s(qs2 qs2Var, int i) {
        String b = qs2Var.a().b();
        synchronized (this.k) {
            try {
                if (this.f.get(b) == null) {
                    Set set = (Set) this.h.get(b);
                    if (set != null && set.contains(qs2Var)) {
                        return i(b, f(b), i);
                    }
                    return false;
                }
                ge1.e().a(l, "Ignored stopWork. WorkerWrapper " + b + " is in foreground");
                return false;
            } finally {
            }
        }
    }
}
