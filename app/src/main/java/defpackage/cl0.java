package defpackage;

import android.app.Activity;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Consumer;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class cl0 implements d03 {
    private final WindowLayoutComponent a;
    private final ReentrantLock b;
    private final Map c;
    private final Map d;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class a implements Consumer {
        private final Activity a;
        private final ReentrantLock b;
        private d23 c;
        private final Set d;

        public a(Activity activity) {
            v11.e(activity, "activity");
            this.a = activity;
            this.b = new ReentrantLock();
            this.d = new LinkedHashSet();
        }

        @Override // java.util.function.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(WindowLayoutInfo windowLayoutInfo) {
            v11.e(windowLayoutInfo, "value");
            ReentrantLock reentrantLock = this.b;
            reentrantLock.lock();
            try {
                this.c = dl0.a.b(this.a, windowLayoutInfo);
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    ((t50) it.next()).accept(this.c);
                }
                qu2 qu2Var = qu2.a;
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }

        public final void b(t50 t50Var) {
            v11.e(t50Var, "listener");
            ReentrantLock reentrantLock = this.b;
            reentrantLock.lock();
            try {
                d23 d23Var = this.c;
                if (d23Var != null) {
                    t50Var.accept(d23Var);
                }
                this.d.add(t50Var);
            } finally {
                reentrantLock.unlock();
            }
        }

        public final boolean c() {
            return this.d.isEmpty();
        }

        public final void d(t50 t50Var) {
            v11.e(t50Var, "listener");
            ReentrantLock reentrantLock = this.b;
            reentrantLock.lock();
            try {
                this.d.remove(t50Var);
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    public cl0(WindowLayoutComponent windowLayoutComponent) {
        v11.e(windowLayoutComponent, "component");
        this.a = windowLayoutComponent;
        this.b = new ReentrantLock();
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
    }

    @Override // defpackage.d03
    public void a(Activity activity, Executor executor, t50 t50Var) {
        qu2 qu2Var;
        v11.e(activity, "activity");
        v11.e(executor, "executor");
        v11.e(t50Var, "callback");
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            a aVar = (a) this.c.get(activity);
            if (aVar == null) {
                qu2Var = null;
            } else {
                aVar.b(t50Var);
                this.d.put(t50Var, activity);
                qu2Var = qu2.a;
            }
            if (qu2Var == null) {
                a aVar2 = new a(activity);
                this.c.put(activity, aVar2);
                this.d.put(t50Var, activity);
                aVar2.b(t50Var);
                this.a.addWindowLayoutInfoListener(activity, bl0.a(aVar2));
            }
            qu2 qu2Var2 = qu2.a;
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // defpackage.d03
    public void b(t50 t50Var) {
        v11.e(t50Var, "callback");
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            Activity activity = (Activity) this.d.get(t50Var);
            if (activity == null) {
                reentrantLock.unlock();
                return;
            }
            a aVar = (a) this.c.get(activity);
            if (aVar == null) {
                reentrantLock.unlock();
                return;
            }
            aVar.d(t50Var);
            if (aVar.c()) {
                this.a.removeWindowLayoutInfoListener(bl0.a(aVar));
            }
            qu2 qu2Var = qu2.a;
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
