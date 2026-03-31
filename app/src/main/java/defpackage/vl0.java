package defpackage;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class vl0 implements qv2, g82 {
    private final Map a = new HashMap();
    private Queue b = new ArrayDeque();
    private final Executor c;

    vl0(Executor executor) {
        this.c = executor;
    }

    private synchronized Set e(sl0 sl0Var) {
        throw null;
    }

    @Override // defpackage.qv2
    public synchronized void a(Class cls, Executor executor, wl0 wl0Var) {
        try {
            y42.b(cls);
            y42.b(wl0Var);
            y42.b(executor);
            if (!this.a.containsKey(cls)) {
                this.a.put(cls, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.a.get(cls)).put(wl0Var, executor);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.qv2
    public void b(Class cls, wl0 wl0Var) {
        a(cls, this.c, wl0Var);
    }

    void d() {
        Queue queue;
        synchronized (this) {
            try {
                queue = this.b;
                if (queue != null) {
                    this.b = null;
                } else {
                    queue = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (queue != null) {
            Iterator it = queue.iterator();
            while (it.hasNext()) {
                he3.a(it.next());
                f(null);
            }
        }
    }

    public void f(final sl0 sl0Var) {
        y42.b(sl0Var);
        synchronized (this) {
            try {
                Queue queue = this.b;
                if (queue != null) {
                    queue.add(sl0Var);
                    return;
                }
                for (final Map.Entry entry : e(sl0Var)) {
                    ((Executor) entry.getValue()).execute(new Runnable(entry, sl0Var) { // from class: ul0
                        public final /* synthetic */ Map.Entry m;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((wl0) this.m.getKey()).a(null);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
