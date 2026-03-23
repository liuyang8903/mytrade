package androidx.work.impl;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import defpackage.ag1;
import defpackage.b43;
import defpackage.bg1;
import defpackage.cr0;
import defpackage.i00;
import defpackage.ik2;
import defpackage.j43;
import defpackage.n33;
import defpackage.n42;
import defpackage.ol2;
import defpackage.p33;
import defpackage.pc0;
import defpackage.qw1;
import defpackage.s00;
import defpackage.s33;
import defpackage.s52;
import defpackage.sa0;
import defpackage.sf1;
import defpackage.t52;
import defpackage.tf1;
import defpackage.uf1;
import defpackage.v11;
import defpackage.vf1;
import defpackage.wf1;
import defpackage.xf1;
import defpackage.yf1;
import defpackage.zf1;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class WorkDatabase extends t52 {
    public static final a p = new a(null);

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ik2 c(Context context, ik2.b bVar) {
            v11.e(bVar, "configuration");
            ik2.b.a a = ik2.b.f.a(context);
            a.d(bVar.b).c(bVar.c).e(true).a(true);
            return new cr0().a(a.b());
        }

        public final WorkDatabase b(final Context context, Executor executor, s00 s00Var, boolean z) {
            v11.e(context, "context");
            v11.e(executor, "queryExecutor");
            v11.e(s00Var, "clock");
            return (WorkDatabase) (z ? s52.c(context, WorkDatabase.class).c() : s52.a(context, WorkDatabase.class, "androidx.work.workdb").f(new ik2.c() { // from class: q23
                @Override // ik2.c
                public final ik2 a(ik2.b bVar) {
                    ik2 c;
                    c = WorkDatabase.a.c(context, bVar);
                    return c;
                }
            })).g(executor).a(new i00(s00Var)).b(wf1.c).b(new n42(context, 2, 3)).b(xf1.c).b(yf1.c).b(new n42(context, 5, 6)).b(zf1.c).b(ag1.c).b(bg1.c).b(new n33(context)).b(new n42(context, 10, 11)).b(sf1.c).b(tf1.c).b(uf1.c).b(vf1.c).b(new n42(context, 21, 22)).e().d();
        }

        private a() {
        }
    }

    public abstract pc0 F();

    public abstract qw1 G();

    public abstract ol2 H();

    public abstract p33 I();

    public abstract s33 J();

    public abstract b43 K();

    public abstract j43 L();
}
