package androidx.work.impl;

import android.content.Context;
import android.os.Build;
import androidx.work.impl.a;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import androidx.work.impl.background.systemjob.SystemJobService;
import defpackage.a43;
import defpackage.b43;
import defpackage.b92;
import defpackage.ck0;
import defpackage.e91;
import defpackage.fm2;
import defpackage.ls1;
import defpackage.mx1;
import defpackage.s00;
import defpackage.x23;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class a {
    private static final String a = e91.i("Schedulers");

    public static /* synthetic */ void b(List list, x23 x23Var, androidx.work.a aVar, WorkDatabase workDatabase) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((b92) it.next()).d(x23Var.b());
        }
        f(aVar, workDatabase, list);
    }

    static b92 c(Context context, WorkDatabase workDatabase, androidx.work.a aVar) {
        if (Build.VERSION.SDK_INT >= 23) {
            fm2 fm2Var = new fm2(context, workDatabase, aVar);
            ls1.c(context, SystemJobService.class, true);
            e91.e().a(a, "Created SystemJobScheduler and enabled SystemJobService");
            return fm2Var;
        }
        b92 g = g(context, aVar.a());
        if (g != null) {
            return g;
        }
        androidx.work.impl.background.systemalarm.f fVar = new androidx.work.impl.background.systemalarm.f(context);
        ls1.c(context, SystemAlarmService.class, true);
        e91.e().a(a, "Created SystemAlarmScheduler");
        return fVar;
    }

    private static void d(b43 b43Var, s00 s00Var, List list) {
        if (list.size() > 0) {
            long a2 = s00Var.a();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                b43Var.c(((a43) it.next()).a, a2);
            }
        }
    }

    public static void e(final List list, mx1 mx1Var, final Executor executor, final WorkDatabase workDatabase, final androidx.work.a aVar) {
        mx1Var.e(new ck0() { // from class: f92
            @Override // defpackage.ck0
            public final void b(x23 x23Var, boolean z) {
                executor.execute(new Runnable() { // from class: g92
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.b(r1, x23Var, r3, r4);
                    }
                });
            }
        });
    }

    public static void f(androidx.work.a aVar, WorkDatabase workDatabase, List list) {
        List list2;
        if (list == null || list.size() == 0) {
            return;
        }
        b43 K = workDatabase.K();
        workDatabase.e();
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                list2 = K.o();
                d(K, aVar.a(), list2);
            } else {
                list2 = null;
            }
            List g = K.g(aVar.h());
            d(K, aVar.a(), g);
            if (list2 != null) {
                g.addAll(list2);
            }
            List z = K.z(200);
            workDatabase.D();
            workDatabase.i();
            if (g.size() > 0) {
                a43[] a43VarArr = (a43[]) g.toArray(new a43[g.size()]);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    b92 b92Var = (b92) it.next();
                    if (b92Var.c()) {
                        b92Var.e(a43VarArr);
                    }
                }
            }
            if (z.size() > 0) {
                a43[] a43VarArr2 = (a43[]) z.toArray(new a43[z.size()]);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    b92 b92Var2 = (b92) it2.next();
                    if (!b92Var2.c()) {
                        b92Var2.e(a43VarArr2);
                    }
                }
            }
        } catch (Throwable th) {
            workDatabase.i();
            throw th;
        }
    }

    private static b92 g(Context context, s00 s00Var) {
        try {
            b92 b92Var = (b92) Class.forName("androidx.work.impl.background.gcm.GcmScheduler").getConstructor(Context.class, s00.class).newInstance(context, s00Var);
            e91.e().a(a, "Created androidx.work.impl.background.gcm.GcmScheduler");
            return b92Var;
        } catch (Throwable th) {
            e91.e().b(a, "Unable to create GCM Scheduler", th);
            return null;
        }
    }
}
