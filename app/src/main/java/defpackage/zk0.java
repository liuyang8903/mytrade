package defpackage;

import android.os.Build;
import androidx.work.a;
import androidx.work.b;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class zk0 {
    public static final void a(WorkDatabase workDatabase, a aVar, vg3 vg3Var) {
        int i;
        k61.e(workDatabase, "workDatabase");
        k61.e(aVar, "configuration");
        k61.e(vg3Var, "continuation");
        if (Build.VERSION.SDK_INT < 24) {
            return;
        }
        List o = j20.o(vg3Var);
        int i2 = 0;
        while (!o.isEmpty()) {
            vg3 vg3Var2 = (vg3) j20.D(o);
            List i3 = vg3Var2.i();
            k61.d(i3, "getWork(...)");
            if (dy1.a(i3) && i3.isEmpty()) {
                i = 0;
            } else {
                Iterator it = i3.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (((wi3) it.next()).d().j.g() && (i = i + 1) < 0) {
                        j20.r();
                    }
                }
            }
            i2 += i;
            List h = vg3Var2.h();
            if (h != null) {
                o.addAll(h);
            }
        }
        if (i2 == 0) {
            return;
        }
        int x = workDatabase.W().x();
        int b = aVar.b();
        if (x + i2 <= b) {
            return;
        }
        throw new IllegalArgumentException("Too many workers with contentUriTriggers are enqueued:\ncontentUriTrigger workers limit: " + b + ";\nalready enqueued count: " + x + ";\ncurrent enqueue operation count: " + i2 + ".\nTo address this issue you can: \n1. enqueue less workers or batch some of workers with content uri triggers together;\n2. increase limit via Configuration.Builder.setContentUriTriggerWorkersLimit;\nPlease beware that workers with content uri triggers immediately occupy slots in JobScheduler so no updates to content uris are missed.");
    }

    public static final aj3 b(aj3 aj3Var) {
        k61.e(aj3Var, "workSpec");
        x60 x60Var = aj3Var.j;
        String str = aj3Var.c;
        if (k61.a(str, ConstraintTrackingWorker.class.getName()) || !(x60Var.h() || x60Var.k())) {
            return aj3Var;
        }
        b a = new b.a().c(aj3Var.e).h("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME", str).a();
        String name = ConstraintTrackingWorker.class.getName();
        k61.d(name, "getName(...)");
        return aj3.e(aj3Var, null, null, name, null, a, null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 0L, 0, 0, null, null, 33554411, null);
    }

    public static final aj3 c(aj3 aj3Var) {
        k61.e(aj3Var, "workSpec");
        boolean g = aj3Var.e.g("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME", String.class);
        boolean g2 = aj3Var.e.g("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_PACKAGE_NAME", String.class);
        boolean g3 = aj3Var.e.g("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_CLASS_NAME", String.class);
        if (g || !g2 || !g3) {
            return aj3Var;
        }
        return aj3.e(aj3Var, null, null, "androidx.work.multiprocess.RemoteListenableDelegatingWorker", null, new b.a().c(aj3Var.e).h("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME", aj3Var.c).a(), null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 0L, 0, 0, null, null, 33554411, null);
    }

    public static final aj3 d(List list, aj3 aj3Var) {
        k61.e(list, "schedulers");
        k61.e(aj3Var, "workSpec");
        aj3 c = c(aj3Var);
        return Build.VERSION.SDK_INT <= 25 ? b(c) : c;
    }
}
