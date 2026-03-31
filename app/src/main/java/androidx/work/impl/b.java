package androidx.work.impl;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import defpackage.di3;
import defpackage.fc2;
import defpackage.gw0;
import defpackage.hi3;
import defpackage.ii3;
import defpackage.j20;
import defpackage.k61;
import defpackage.kz2;
import defpackage.m90;
import defpackage.n33;
import defpackage.nn2;
import defpackage.ny0;
import defpackage.o92;
import defpackage.ow0;
import defpackage.q62;
import defpackage.sj2;
import defpackage.w90;
import defpackage.x90;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class b {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final /* synthetic */ class a extends ow0 implements gw0 {
        public static final a v = new a();

        a() {
            super(6, b.class, "createSchedulers", "createSchedulers(Landroid/content/Context;Landroidx/work/Configuration;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/constraints/trackers/Trackers;Landroidx/work/impl/Processor;)Ljava/util/List;", 1);
        }

        @Override // defpackage.gw0
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public final List l(Context context, androidx.work.a aVar, kz2 kz2Var, WorkDatabase workDatabase, n33 n33Var, q62 q62Var) {
            k61.e(context, "p0");
            k61.e(aVar, "p1");
            k61.e(kz2Var, "p2");
            k61.e(workDatabase, "p3");
            k61.e(n33Var, "p4");
            k61.e(q62Var, "p5");
            return b.b(context, aVar, kz2Var, workDatabase, n33Var, q62Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List b(Context context, androidx.work.a aVar, kz2 kz2Var, WorkDatabase workDatabase, n33 n33Var, q62 q62Var) {
        sj2 c = androidx.work.impl.a.c(context, workDatabase, aVar);
        k61.d(c, "createBestAvailableBackgroundScheduler(...)");
        return j20.m(c, new ny0(context, aVar, n33Var, q62Var, new di3(q62Var, kz2Var), kz2Var));
    }

    public static final hi3 c(Context context, androidx.work.a aVar) {
        k61.e(context, "context");
        k61.e(aVar, "configuration");
        return e(context, aVar, null, null, null, null, null, fc2.M0, null);
    }

    public static final hi3 d(Context context, androidx.work.a aVar, kz2 kz2Var, WorkDatabase workDatabase, n33 n33Var, q62 q62Var, gw0 gw0Var) {
        k61.e(context, "context");
        k61.e(aVar, "configuration");
        k61.e(kz2Var, "workTaskExecutor");
        k61.e(workDatabase, "workDatabase");
        k61.e(n33Var, "trackers");
        k61.e(q62Var, "processor");
        k61.e(gw0Var, "schedulersCreator");
        return new hi3(context.getApplicationContext(), aVar, kz2Var, workDatabase, (List) gw0Var.l(context, aVar, kz2Var, workDatabase, n33Var, q62Var), q62Var, n33Var);
    }

    public static /* synthetic */ hi3 e(Context context, androidx.work.a aVar, kz2 kz2Var, WorkDatabase workDatabase, n33 n33Var, q62 q62Var, gw0 gw0Var, int i, Object obj) {
        n33 n33Var2;
        if ((i & 4) != 0) {
            kz2Var = new ii3(aVar.m());
        }
        kz2 kz2Var2 = kz2Var;
        if ((i & 8) != 0) {
            WorkDatabase.a aVar2 = WorkDatabase.n;
            Context applicationContext = context.getApplicationContext();
            k61.d(applicationContext, "getApplicationContext(...)");
            nn2 c = kz2Var2.c();
            k61.d(c, "getSerialTaskExecutor(...)");
            workDatabase = aVar2.b(applicationContext, c, aVar.a(), context.getResources().getBoolean(o92.a));
        }
        if ((i & 16) != 0) {
            Context applicationContext2 = context.getApplicationContext();
            k61.d(applicationContext2, "getApplicationContext(...)");
            n33Var2 = new n33(applicationContext2, kz2Var2, null, null, null, null, 60, null);
        } else {
            n33Var2 = n33Var;
        }
        return d(context, aVar, kz2Var2, workDatabase, n33Var2, (i & 32) != 0 ? new q62(context.getApplicationContext(), aVar, kz2Var2, workDatabase) : q62Var, (i & 64) != 0 ? a.v : gw0Var);
    }

    public static final w90 f(kz2 kz2Var) {
        k61.e(kz2Var, "taskExecutor");
        m90 a2 = kz2Var.a();
        k61.d(a2, "getTaskCoroutineDispatcher(...)");
        return x90.a(a2);
    }
}
