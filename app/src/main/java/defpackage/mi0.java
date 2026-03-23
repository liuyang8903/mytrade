package defpackage;

import android.os.Build;
import androidx.work.a;
import androidx.work.b;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class mi0 {
    public static final void a(WorkDatabase workDatabase, a aVar, p23 p23Var) {
        int i;
        v11.e(workDatabase, "workDatabase");
        v11.e(aVar, "configuration");
        v11.e(p23Var, "continuation");
        if (Build.VERSION.SDK_INT < 24) {
            return;
        }
        List m = j10.m(p23Var);
        int i2 = 0;
        while (!m.isEmpty()) {
            p23 p23Var2 = (p23) j10.A(m);
            List i3 = p23Var2.i();
            v11.d(i3, "current.work");
            if (cq1.a(i3) && i3.isEmpty()) {
                i = 0;
            } else {
                Iterator it = i3.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (((w33) it.next()).d().j.g() && (i = i + 1) < 0) {
                        j10.o();
                    }
                }
            }
            i2 += i;
            List h = p23Var2.h();
            if (h != null) {
                m.addAll(h);
            }
        }
        if (i2 == 0) {
            return;
        }
        int x = workDatabase.K().x();
        int b = aVar.b();
        if (x + i2 <= b) {
            return;
        }
        throw new IllegalArgumentException("Too many workers with contentUriTriggers are enqueued:\ncontentUriTrigger workers limit: " + b + ";\nalready enqueued count: " + x + ";\ncurrent enqueue operation count: " + i2 + ".\nTo address this issue you can: \n1. enqueue less workers or batch some of workers with content uri triggers together;\n2. increase limit via Configuration.Builder.setContentUriTriggerWorkersLimit;\nPlease beware that workers with content uri triggers immediately occupy slots in JobScheduler so no updates to content uris are missed.");
    }

    public static final a43 b(a43 a43Var) {
        v11.e(a43Var, "workSpec");
        q50 q50Var = a43Var.j;
        String str = a43Var.c;
        if (v11.a(str, ConstraintTrackingWorker.class.getName()) || !(q50Var.h() || q50Var.k())) {
            return a43Var;
        }
        b a = new b.a().c(a43Var.e).h("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME", str).a();
        String name = ConstraintTrackingWorker.class.getName();
        v11.d(name, "name");
        return a43.e(a43Var, null, null, name, null, a, null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 0L, 0, 0, null, 16777195, null);
    }

    public static final a43 c(a43 a43Var) {
        v11.e(a43Var, "workSpec");
        boolean g = a43Var.e.g("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME", String.class);
        boolean g2 = a43Var.e.g("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_PACKAGE_NAME", String.class);
        boolean g3 = a43Var.e.g("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_CLASS_NAME", String.class);
        if (g || !g2 || !g3) {
            return a43Var;
        }
        return a43.e(a43Var, null, null, "androidx.work.multiprocess.RemoteListenableDelegatingWorker", null, new b.a().c(a43Var.e).h("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME", a43Var.c).a(), null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 0L, 0, 0, null, 16777195, null);
    }

    private static final boolean d(List list, String str) {
        Class<?> cls;
        try {
            cls = Class.forName(str);
        } catch (ClassNotFoundException unused) {
        }
        if (cq1.a(list) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (cls.isAssignableFrom(((b92) it.next()).getClass())) {
                return true;
            }
        }
        return false;
    }

    public static final a43 e(List list, a43 a43Var) {
        v11.e(list, "schedulers");
        v11.e(a43Var, "workSpec");
        a43 c = c(a43Var);
        int i = Build.VERSION.SDK_INT;
        return (23 > i || i >= 26) ? (i > 22 || !d(list, "androidx.work.impl.background.gcm.GcmScheduler")) ? c : b(c) : b(c);
    }
}
