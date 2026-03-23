package defpackage;

import androidx.work.impl.WorkDatabase;
import defpackage.si;
import defpackage.z23;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class si {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends z41 implements jr0 {
        final /* synthetic */ l33 n;
        final /* synthetic */ UUID o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(l33 l33Var, UUID uuid) {
            super(0);
            this.n = l33Var;
            this.o = uuid;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(l33 l33Var, UUID uuid) {
            String uuid2 = uuid.toString();
            v11.d(uuid2, "id.toString()");
            si.d(l33Var, uuid2);
        }

        @Override // defpackage.jr0
        public /* bridge */ /* synthetic */ Object b() {
            d();
            return qu2.a;
        }

        public final void d() {
            WorkDatabase r = this.n.r();
            v11.d(r, "workManagerImpl.workDatabase");
            final l33 l33Var = this.n;
            final UUID uuid = this.o;
            r.C(new Runnable() { // from class: ri
                @Override // java.lang.Runnable
                public final void run() {
                    si.a.e(l33.this, uuid);
                }
            });
            si.i(this.n);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(l33 l33Var, String str) {
        WorkDatabase r = l33Var.r();
        v11.d(r, "workManagerImpl.workDatabase");
        h(r, str);
        mx1 o = l33Var.o();
        v11.d(o, "workManagerImpl.processor");
        o.q(str, 1);
        Iterator it = l33Var.p().iterator();
        while (it.hasNext()) {
            ((b92) it.next()).d(str);
        }
    }

    public static final rr1 e(UUID uuid, l33 l33Var) {
        v11.e(uuid, "id");
        v11.e(l33Var, "workManagerImpl");
        yq2 n = l33Var.k().n();
        mc2 c = l33Var.s().c();
        v11.d(c, "workManagerImpl.workTask…ecutor.serialTaskExecutor");
        return vr1.c(n, "CancelWorkById", c, new a(l33Var, uuid));
    }

    public static final void f(final String str, final l33 l33Var) {
        v11.e(str, "name");
        v11.e(l33Var, "workManagerImpl");
        final WorkDatabase r = l33Var.r();
        v11.d(r, "workManagerImpl.workDatabase");
        r.C(new Runnable() { // from class: qi
            @Override // java.lang.Runnable
            public final void run() {
                si.g(WorkDatabase.this, str, l33Var);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(WorkDatabase workDatabase, String str, l33 l33Var) {
        Iterator it = workDatabase.K().n(str).iterator();
        while (it.hasNext()) {
            d(l33Var, (String) it.next());
        }
    }

    private static final void h(WorkDatabase workDatabase, String str) {
        b43 K = workDatabase.K();
        pc0 F = workDatabase.F();
        List m = j10.m(str);
        while (!m.isEmpty()) {
            String str2 = (String) j10.A(m);
            z23.c q = K.q(str2);
            if (q != z23.c.SUCCEEDED && q != z23.c.FAILED) {
                K.u(str2);
            }
            m.addAll(F.a(str2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(l33 l33Var) {
        androidx.work.impl.a.f(l33Var.k(), l33Var.r(), l33Var.p());
    }
}
