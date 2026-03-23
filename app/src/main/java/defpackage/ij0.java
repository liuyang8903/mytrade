package defpackage;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class ij0 implements rj2, vy1 {
    private final Map a = new HashMap();
    private Queue b = new ArrayDeque();
    private final Executor c;

    ij0(Executor executor) {
        this.c = executor;
    }

    private synchronized Set e(fj0 fj0Var) {
        throw null;
    }

    @Override // defpackage.rj2
    public synchronized void a(Class cls, Executor executor, jj0 jj0Var) {
        try {
            lw1.b(cls);
            lw1.b(jj0Var);
            lw1.b(executor);
            if (!this.a.containsKey(cls)) {
                this.a.put(cls, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.a.get(cls)).put(jj0Var, executor);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.rj2
    public void b(Class cls, jj0 jj0Var) {
        a(cls, this.c, jj0Var);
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
                g03.a(it.next());
                f(null);
            }
        }
    }

    public void f(final fj0 fj0Var) {
        lw1.b(fj0Var);
        synchronized (this) {
            try {
                Queue queue = this.b;
                if (queue != null) {
                    queue.add(fj0Var);
                    return;
                }
                for (final Map.Entry entry : e(fj0Var)) {
                    ((Executor) entry.getValue()).execute(new Runnable(entry, fj0Var) { // from class: hj0
                        public final /* synthetic */ Map.Entry m;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((jj0) this.m.getKey()).a(null);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
