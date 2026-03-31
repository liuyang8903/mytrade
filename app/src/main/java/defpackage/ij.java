package defpackage;

import androidx.work.impl.WorkDatabase;
import androidx.work.impl.a;
import defpackage.vh3;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ij {
    private static final void d(hi3 hi3Var, String str) {
        WorkDatabase r = hi3Var.r();
        k61.d(r, "getWorkDatabase(...)");
        j(r, str);
        q62 o = hi3Var.o();
        k61.d(o, "getProcessor(...)");
        o.p(str, 1);
        Iterator it = hi3Var.p().iterator();
        while (it.hasNext()) {
            ((sj2) it.next()).d(str);
        }
    }

    public static final rz1 e(final UUID uuid, final hi3 hi3Var) {
        k61.e(uuid, "id");
        k61.e(hi3Var, "workManagerImpl");
        k33 n = hi3Var.k().n();
        nn2 c = hi3Var.s().c();
        k61.d(c, "getSerialTaskExecutor(...)");
        return vz1.c(n, "CancelWorkById", c, new lv0() { // from class: fj
            @Override // defpackage.lv0
            public final Object invoke() {
                b83 f;
                f = ij.f(hi3.this, uuid);
                return f;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 f(final hi3 hi3Var, final UUID uuid) {
        WorkDatabase r = hi3Var.r();
        k61.d(r, "getWorkDatabase(...)");
        r.O(new Runnable() { // from class: hj
            @Override // java.lang.Runnable
            public final void run() {
                ij.g(hi3.this, uuid);
            }
        });
        k(hi3Var);
        return b83.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(hi3 hi3Var, UUID uuid) {
        String uuid2 = uuid.toString();
        k61.d(uuid2, "toString(...)");
        d(hi3Var, uuid2);
    }

    public static final void h(final String str, final hi3 hi3Var) {
        k61.e(str, "name");
        k61.e(hi3Var, "workManagerImpl");
        final WorkDatabase r = hi3Var.r();
        k61.d(r, "getWorkDatabase(...)");
        r.O(new Runnable() { // from class: gj
            @Override // java.lang.Runnable
            public final void run() {
                ij.i(WorkDatabase.this, str, hi3Var);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(WorkDatabase workDatabase, String str, hi3 hi3Var) {
        Iterator it = workDatabase.W().n(str).iterator();
        while (it.hasNext()) {
            d(hi3Var, (String) it.next());
        }
    }

    private static final void j(WorkDatabase workDatabase, String str) {
        bj3 W = workDatabase.W();
        le0 R = workDatabase.R();
        List o = j20.o(str);
        while (!o.isEmpty()) {
            String str2 = (String) j20.D(o);
            vh3.c q = W.q(str2);
            if (q != vh3.c.o && q != vh3.c.p) {
                W.u(str2);
            }
            o.addAll(R.a(str2));
        }
    }

    private static final void k(hi3 hi3Var) {
        a.f(hi3Var.k(), hi3Var.r(), hi3Var.p());
    }
}
