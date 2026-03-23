package defpackage;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class mb implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {
    private static final mb q = new mb();
    private final AtomicBoolean m = new AtomicBoolean();
    private final AtomicBoolean n = new AtomicBoolean();
    private final ArrayList o = new ArrayList();
    private boolean p = false;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface a {
        void a(boolean z);
    }

    private mb() {
    }

    public static mb d() {
        return q;
    }

    public static void e(Application application) {
        mb mbVar = q;
        synchronized (mbVar) {
            try {
                if (!mbVar.p) {
                    application.registerActivityLifecycleCallbacks(mbVar);
                    application.registerComponentCallbacks(mbVar);
                    mbVar.p = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void h(boolean z) {
        synchronized (q) {
            try {
                ArrayList arrayList = this.o;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((a) obj).a(z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void c(a aVar) {
        synchronized (q) {
            this.o.add(aVar);
        }
    }

    public boolean f() {
        return this.m.get();
    }

    public boolean g(boolean z) {
        if (!this.n.get()) {
            if (hx1.b()) {
                return z;
            }
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (!this.n.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                this.m.set(true);
            }
        }
        return f();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        AtomicBoolean atomicBoolean = this.n;
        boolean compareAndSet = this.m.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (compareAndSet) {
            h(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        AtomicBoolean atomicBoolean = this.n;
        boolean compareAndSet = this.m.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (compareAndSet) {
            h(false);
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        if (i == 20 && this.m.compareAndSet(false, true)) {
            this.n.set(true);
            h(true);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
