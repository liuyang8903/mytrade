package defpackage;

import android.app.Activity;
import android.content.Context;
import androidx.window.layout.SidecarCompat;
import defpackage.al0;
import defpackage.pf2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class pf2 implements d03 {
    private static volatile pf2 d;
    private al0 a;
    private final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public static final a c = new a(null);
    private static final ReentrantLock e = new ReentrantLock();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        public final pf2 a(Context context) {
            v11.e(context, "context");
            if (pf2.d == null) {
                ReentrantLock reentrantLock = pf2.e;
                reentrantLock.lock();
                try {
                    if (pf2.d == null) {
                        pf2.d = new pf2(pf2.c.b(context));
                    }
                    qu2 qu2Var = qu2.a;
                    reentrantLock.unlock();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
            pf2 pf2Var = pf2.d;
            v11.b(pf2Var);
            return pf2Var;
        }

        public final al0 b(Context context) {
            v11.e(context, "context");
            try {
                if (c(SidecarCompat.f.c())) {
                    SidecarCompat sidecarCompat = new SidecarCompat(context);
                    if (sidecarCompat.l()) {
                        return sidecarCompat;
                    }
                    return null;
                }
            } catch (Throwable unused) {
            }
            return null;
        }

        public final boolean c(dx2 dx2Var) {
            return dx2Var != null && dx2Var.compareTo(dx2.r.a()) >= 0;
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public final class b implements al0.a {
        final /* synthetic */ pf2 a;

        public b(pf2 pf2Var) {
            v11.e(pf2Var, "this$0");
            this.a = pf2Var;
        }

        @Override // al0.a
        public void a(Activity activity, d23 d23Var) {
            v11.e(activity, "activity");
            v11.e(d23Var, "newLayout");
            Iterator it = this.a.h().iterator();
            while (it.hasNext()) {
                c cVar = (c) it.next();
                if (v11.a(cVar.d(), activity)) {
                    cVar.b(d23Var);
                }
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class c {
        private final Activity a;
        private final Executor b;
        private final t50 c;
        private d23 d;

        public c(Activity activity, Executor executor, t50 t50Var) {
            v11.e(activity, "activity");
            v11.e(executor, "executor");
            v11.e(t50Var, "callback");
            this.a = activity;
            this.b = executor;
            this.c = t50Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(c cVar, d23 d23Var) {
            v11.e(cVar, "this$0");
            v11.e(d23Var, "$newLayoutInfo");
            cVar.c.accept(d23Var);
        }

        public final void b(final d23 d23Var) {
            v11.e(d23Var, "newLayoutInfo");
            this.d = d23Var;
            this.b.execute(new Runnable() { // from class: qf2
                @Override // java.lang.Runnable
                public final void run() {
                    pf2.c.c(pf2.c.this, d23Var);
                }
            });
        }

        public final Activity d() {
            return this.a;
        }

        public final t50 e() {
            return this.c;
        }

        public final d23 f() {
            return this.d;
        }
    }

    public pf2(al0 al0Var) {
        this.a = al0Var;
        al0 al0Var2 = this.a;
        if (al0Var2 == null) {
            return;
        }
        al0Var2.c(new b(this));
    }

    private final void f(Activity activity) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.b;
        if (!cq1.a(copyOnWriteArrayList) || !copyOnWriteArrayList.isEmpty()) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                if (v11.a(((c) it.next()).d(), activity)) {
                    return;
                }
            }
        }
        al0 al0Var = this.a;
        if (al0Var == null) {
            return;
        }
        al0Var.b(activity);
    }

    private final boolean i(Activity activity) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.b;
        if (cq1.a(copyOnWriteArrayList) && copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            if (v11.a(((c) it.next()).d(), activity)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.d03
    public void a(Activity activity, Executor executor, t50 t50Var) {
        d23 d23Var;
        Object obj;
        v11.e(activity, "activity");
        v11.e(executor, "executor");
        v11.e(t50Var, "callback");
        ReentrantLock reentrantLock = e;
        reentrantLock.lock();
        try {
            al0 g = g();
            if (g == null) {
                t50Var.accept(new d23(j10.h()));
                return;
            }
            boolean i = i(activity);
            c cVar = new c(activity, executor, t50Var);
            h().add(cVar);
            if (i) {
                Iterator it = h().iterator();
                while (true) {
                    d23Var = null;
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    } else {
                        obj = it.next();
                        if (v11.a(activity, ((c) obj).d())) {
                            break;
                        }
                    }
                }
                c cVar2 = (c) obj;
                if (cVar2 != null) {
                    d23Var = cVar2.f();
                }
                if (d23Var != null) {
                    cVar.b(d23Var);
                }
            } else {
                g.a(activity);
            }
            qu2 qu2Var = qu2.a;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // defpackage.d03
    public void b(t50 t50Var) {
        v11.e(t50Var, "callback");
        synchronized (e) {
            try {
                if (g() == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = h().iterator();
                while (it.hasNext()) {
                    c cVar = (c) it.next();
                    if (cVar.e() == t50Var) {
                        v11.d(cVar, "callbackWrapper");
                        arrayList.add(cVar);
                    }
                }
                h().removeAll(arrayList);
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    f(((c) obj).d());
                }
                qu2 qu2Var = qu2.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final al0 g() {
        return this.a;
    }

    public final CopyOnWriteArrayList h() {
        return this.b;
    }
}
