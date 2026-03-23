package androidx.work.impl;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import defpackage.b92;
import defpackage.br2;
import defpackage.c80;
import defpackage.e02;
import defpackage.es0;
import defpackage.h33;
import defpackage.hn2;
import defpackage.j10;
import defpackage.ju0;
import defpackage.l33;
import defpackage.l80;
import defpackage.m33;
import defpackage.m80;
import defpackage.mc2;
import defpackage.ms0;
import defpackage.mx1;
import defpackage.v11;
import defpackage.v22;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class j {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    /* synthetic */ class a extends ms0 implements es0 {
        public static final a v = new a();

        a() {
            super(6, j.class, "createSchedulers", "createSchedulers(Landroid/content/Context;Landroidx/work/Configuration;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/constraints/trackers/Trackers;Landroidx/work/impl/Processor;)Ljava/util/List;", 1);
        }

        @Override // defpackage.es0
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public final List q(Context context, androidx.work.a aVar, hn2 hn2Var, WorkDatabase workDatabase, br2 br2Var, mx1 mx1Var) {
            v11.e(context, "p0");
            v11.e(aVar, "p1");
            v11.e(hn2Var, "p2");
            v11.e(workDatabase, "p3");
            v11.e(br2Var, "p4");
            v11.e(mx1Var, "p5");
            return j.b(context, aVar, hn2Var, workDatabase, br2Var, mx1Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List b(Context context, androidx.work.a aVar, hn2 hn2Var, WorkDatabase workDatabase, br2 br2Var, mx1 mx1Var) {
        b92 c = androidx.work.impl.a.c(context, workDatabase, aVar);
        v11.d(c, "createBestAvailableBackg…kDatabase, configuration)");
        return j10.k(c, new ju0(context, aVar, br2Var, mx1Var, new h33(mx1Var, hn2Var), hn2Var));
    }

    public static final l33 c(Context context, androidx.work.a aVar) {
        v11.e(context, "context");
        v11.e(aVar, "configuration");
        return e(context, aVar, null, null, null, null, null, v22.M0, null);
    }

    public static final l33 d(Context context, androidx.work.a aVar, hn2 hn2Var, WorkDatabase workDatabase, br2 br2Var, mx1 mx1Var, es0 es0Var) {
        v11.e(context, "context");
        v11.e(aVar, "configuration");
        v11.e(hn2Var, "workTaskExecutor");
        v11.e(workDatabase, "workDatabase");
        v11.e(br2Var, "trackers");
        v11.e(mx1Var, "processor");
        v11.e(es0Var, "schedulersCreator");
        return new l33(context.getApplicationContext(), aVar, hn2Var, workDatabase, (List) es0Var.q(context, aVar, hn2Var, workDatabase, br2Var, mx1Var), mx1Var, br2Var);
    }

    public static /* synthetic */ l33 e(Context context, androidx.work.a aVar, hn2 hn2Var, WorkDatabase workDatabase, br2 br2Var, mx1 mx1Var, es0 es0Var, int i, Object obj) {
        br2 br2Var2;
        if ((i & 4) != 0) {
            hn2Var = new m33(aVar.m());
        }
        hn2 hn2Var2 = hn2Var;
        if ((i & 8) != 0) {
            WorkDatabase.a aVar2 = WorkDatabase.p;
            Context applicationContext = context.getApplicationContext();
            v11.d(applicationContext, "context.applicationContext");
            mc2 c = hn2Var2.c();
            v11.d(c, "workTaskExecutor.serialTaskExecutor");
            workDatabase = aVar2.b(applicationContext, c, aVar.a(), context.getResources().getBoolean(e02.a));
        }
        if ((i & 16) != 0) {
            Context applicationContext2 = context.getApplicationContext();
            v11.d(applicationContext2, "context.applicationContext");
            br2Var2 = new br2(applicationContext2, hn2Var2, null, null, null, null, 60, null);
        } else {
            br2Var2 = br2Var;
        }
        return d(context, aVar, hn2Var2, workDatabase, br2Var2, (i & 32) != 0 ? new mx1(context.getApplicationContext(), aVar, hn2Var2, workDatabase) : mx1Var, (i & 64) != 0 ? a.v : es0Var);
    }

    public static final l80 f(hn2 hn2Var) {
        v11.e(hn2Var, "taskExecutor");
        c80 a2 = hn2Var.a();
        v11.d(a2, "taskExecutor.taskCoroutineDispatcher");
        return m80.a(a2);
    }
}
