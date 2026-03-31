package defpackage;

import android.app.Activity;
import android.content.Context;
import androidx.window.layout.SidecarCompat;
import defpackage.on0;
import defpackage.vq2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class vq2 implements ae3 {
    private static volatile vq2 d;
    private on0 a;
    private final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public static final a c = new a(null);
    private static final ReentrantLock e = new ReentrantLock();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        public final vq2 a(Context context) {
            k61.e(context, "context");
            if (vq2.d == null) {
                ReentrantLock reentrantLock = vq2.e;
                reentrantLock.lock();
                try {
                    if (vq2.d == null) {
                        vq2.d = new vq2(vq2.c.b(context));
                    }
                    b83 b83Var = b83.a;
                    reentrantLock.unlock();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
            vq2 vq2Var = vq2.d;
            k61.b(vq2Var);
            return vq2Var;
        }

        public final on0 b(Context context) {
            k61.e(context, "context");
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

        public final boolean c(va3 va3Var) {
            return va3Var != null && va3Var.compareTo(va3.r.a()) >= 0;
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public final class b implements on0.a {
        final /* synthetic */ vq2 a;

        public b(vq2 vq2Var) {
            k61.e(vq2Var, "this$0");
            this.a = vq2Var;
        }

        @Override // on0.a
        public void a(Activity activity, hg3 hg3Var) {
            k61.e(activity, "activity");
            k61.e(hg3Var, "newLayout");
            Iterator it = this.a.h().iterator();
            while (it.hasNext()) {
                c cVar = (c) it.next();
                if (k61.a(cVar.d(), activity)) {
                    cVar.b(hg3Var);
                }
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class c {
        private final Activity a;
        private final Executor b;
        private final a70 c;
        private hg3 d;

        public c(Activity activity, Executor executor, a70 a70Var) {
            k61.e(activity, "activity");
            k61.e(executor, "executor");
            k61.e(a70Var, "callback");
            this.a = activity;
            this.b = executor;
            this.c = a70Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(c cVar, hg3 hg3Var) {
            k61.e(cVar, "this$0");
            k61.e(hg3Var, "$newLayoutInfo");
            cVar.c.accept(hg3Var);
        }

        public final void b(final hg3 hg3Var) {
            k61.e(hg3Var, "newLayoutInfo");
            this.d = hg3Var;
            this.b.execute(new Runnable() { // from class: wq2
                @Override // java.lang.Runnable
                public final void run() {
                    vq2.c.c(vq2.c.this, hg3Var);
                }
            });
        }

        public final Activity d() {
            return this.a;
        }

        public final a70 e() {
            return this.c;
        }

        public final hg3 f() {
            return this.d;
        }
    }

    public vq2(on0 on0Var) {
        this.a = on0Var;
        on0 on0Var2 = this.a;
        if (on0Var2 == null) {
            return;
        }
        on0Var2.c(new b(this));
    }

    private final void f(Activity activity) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.b;
        if (!dy1.a(copyOnWriteArrayList) || !copyOnWriteArrayList.isEmpty()) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                if (k61.a(((c) it.next()).d(), activity)) {
                    return;
                }
            }
        }
        on0 on0Var = this.a;
        if (on0Var == null) {
            return;
        }
        on0Var.b(activity);
    }

    private final boolean i(Activity activity) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.b;
        if (dy1.a(copyOnWriteArrayList) && copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            if (k61.a(((c) it.next()).d(), activity)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ae3
    public void a(Activity activity, Executor executor, a70 a70Var) {
        hg3 hg3Var;
        Object obj;
        k61.e(activity, "activity");
        k61.e(executor, "executor");
        k61.e(a70Var, "callback");
        ReentrantLock reentrantLock = e;
        reentrantLock.lock();
        try {
            on0 g = g();
            if (g == null) {
                a70Var.accept(new hg3(j20.j()));
                return;
            }
            boolean i = i(activity);
            c cVar = new c(activity, executor, a70Var);
            h().add(cVar);
            if (i) {
                Iterator it = h().iterator();
                while (true) {
                    hg3Var = null;
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    } else {
                        obj = it.next();
                        if (k61.a(activity, ((c) obj).d())) {
                            break;
                        }
                    }
                }
                c cVar2 = (c) obj;
                if (cVar2 != null) {
                    hg3Var = cVar2.f();
                }
                if (hg3Var != null) {
                    cVar.b(hg3Var);
                }
            } else {
                g.a(activity);
            }
            b83 b83Var = b83.a;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // defpackage.ae3
    public void b(a70 a70Var) {
        k61.e(a70Var, "callback");
        synchronized (e) {
            try {
                if (g() == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = h().iterator();
                while (it.hasNext()) {
                    c cVar = (c) it.next();
                    if (cVar.e() == a70Var) {
                        k61.d(cVar, "callbackWrapper");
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
                b83 b83Var = b83.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final on0 g() {
        return this.a;
    }

    public final CopyOnWriteArrayList h() {
        return this.b;
    }
}
