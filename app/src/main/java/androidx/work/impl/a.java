package androidx.work.impl;

import android.content.Context;
import android.os.Build;
import androidx.work.impl.a;
import androidx.work.impl.background.systemjob.SystemJobService;
import defpackage.aj3;
import defpackage.bj3;
import defpackage.ge1;
import defpackage.ky2;
import defpackage.l02;
import defpackage.l10;
import defpackage.q62;
import defpackage.qm0;
import defpackage.sj2;
import defpackage.uh3;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class a {
    private static final String a = ge1.i("Schedulers");

    public static /* synthetic */ void b(List list, uh3 uh3Var, androidx.work.a aVar, WorkDatabase workDatabase) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((sj2) it.next()).d(uh3Var.b());
        }
        f(aVar, workDatabase, list);
    }

    static sj2 c(Context context, WorkDatabase workDatabase, androidx.work.a aVar) {
        ky2 ky2Var = new ky2(context, workDatabase, aVar);
        l02.c(context, SystemJobService.class, true);
        ge1.e().a(a, "Created SystemJobScheduler and enabled SystemJobService");
        return ky2Var;
    }

    private static void d(bj3 bj3Var, l10 l10Var, List list) {
        if (list.size() > 0) {
            long a2 = l10Var.a();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                bj3Var.c(((aj3) it.next()).a, a2);
            }
        }
    }

    public static void e(final List list, q62 q62Var, final Executor executor, final WorkDatabase workDatabase, final androidx.work.a aVar) {
        q62Var.e(new qm0() { // from class: wj2
            @Override // defpackage.qm0
            public final void b(uh3 uh3Var, boolean z) {
                executor.execute(new Runnable() { // from class: xj2
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.b(r1, uh3Var, r3, r4);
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
        bj3 W = workDatabase.W();
        workDatabase.h();
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                list2 = W.o();
                d(W, aVar.a(), list2);
            } else {
                list2 = null;
            }
            List g = W.g(aVar.h());
            d(W, aVar.a(), g);
            if (list2 != null) {
                g.addAll(list2);
            }
            List z = W.z(200);
            workDatabase.P();
            workDatabase.p();
            if (g.size() > 0) {
                aj3[] aj3VarArr = (aj3[]) g.toArray(new aj3[g.size()]);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    sj2 sj2Var = (sj2) it.next();
                    if (sj2Var.c()) {
                        sj2Var.e(aj3VarArr);
                    }
                }
            }
            if (z.size() > 0) {
                aj3[] aj3VarArr2 = (aj3[]) z.toArray(new aj3[z.size()]);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    sj2 sj2Var2 = (sj2) it2.next();
                    if (!sj2Var2.c()) {
                        sj2Var2.e(aj3VarArr2);
                    }
                }
            }
        } catch (Throwable th) {
            workDatabase.p();
            throw th;
        }
    }
}
