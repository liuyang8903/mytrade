package defpackage;

import defpackage.sf2;
import defpackage.vc;
import defpackage.we2;
import defpackage.wf2;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class vc {
    public static final a c = new a(null);
    private boolean a;
    private boolean b;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    protected final class b implements xg2 {
        private final xg2 a;
        final /* synthetic */ vc b;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        static final class a implements nv0 {
            final /* synthetic */ String m;

            a(String str) {
                this.m = str;
            }

            @Override // defpackage.nv0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Void invoke(Throwable th) {
                k61.e(th, "error");
                throw new IllegalStateException("Unable to open database '" + this.m + "'. Was a proper path / name used in Room's database builder?", th);
            }
        }

        public b(vc vcVar, xg2 xg2Var) {
            k61.e(xg2Var, "actual");
            this.b = vcVar;
            this.a = xg2Var;
        }

        private final vg2 c(final String str) {
            pm0 pm0Var = new pm0(str, (this.b.a || this.b.b || k61.a(str, ":memory:")) ? false : true);
            final vc vcVar = this.b;
            return (vg2) pm0Var.b(new lv0() { // from class: wc
                @Override // defpackage.lv0
                public final Object invoke() {
                    vg2 d;
                    d = vc.b.d(vc.this, this, str);
                    return d;
                }
            }, new a(str));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final vg2 d(vc vcVar, b bVar, String str) {
            if (vcVar.b) {
                throw new IllegalStateException("Recursive database initialization detected. Did you try to use the database instance during initialization? Maybe in one of the callbacks?");
            }
            vg2 a2 = bVar.a.a(str);
            if (vcVar.a) {
                vcVar.g(a2);
                return a2;
            }
            try {
                vcVar.b = true;
                vcVar.i(a2);
                return a2;
            } finally {
                vcVar.b = false;
            }
        }

        @Override // defpackage.xg2
        public vg2 a(String str) {
            k61.e(str, "fileName");
            return c(this.b.A(str));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[sf2.d.values().length];
            try {
                iArr[sf2.d.n.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[sf2.d.o.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    private final void B(vg2 vg2Var) {
        l(vg2Var);
        ug2.a(vg2Var, vf2.a(r().c()));
    }

    private final void f(vg2 vg2Var) {
        Object b2;
        wf2.a j;
        if (t(vg2Var)) {
            ci2 l0 = vg2Var.l0("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1");
            try {
                String Q = l0.k0() ? l0.Q(0) : null;
                q9.a(l0, null);
                if (k61.a(r().c(), Q) || k61.a(r().d(), Q)) {
                    return;
                }
                throw new IllegalStateException(("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + r().c() + ", found: " + Q).toString());
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    q9.a(l0, th);
                    throw th2;
                }
            }
        }
        ug2.a(vg2Var, "BEGIN EXCLUSIVE TRANSACTION");
        try {
            we2.a aVar = we2.n;
            j = r().j(vg2Var);
        } catch (Throwable th3) {
            we2.a aVar2 = we2.n;
            b2 = we2.b(bf2.a(th3));
        }
        if (!j.a) {
            throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + j.b).toString());
        }
        r().h(vg2Var);
        B(vg2Var);
        b2 = we2.b(b83.a);
        if (we2.g(b2)) {
            ug2.a(vg2Var, "END TRANSACTION");
        }
        Throwable d = we2.d(b2);
        if (d == null) {
            we2.a(b2);
        } else {
            ug2.a(vg2Var, "ROLLBACK TRANSACTION");
            throw d;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(vg2 vg2Var) {
        k(vg2Var);
        h(vg2Var);
        r().g(vg2Var);
    }

    private final void h(vg2 vg2Var) {
        ci2 l0 = vg2Var.l0("PRAGMA busy_timeout");
        try {
            l0.k0();
            long j = l0.getLong(0);
            q9.a(l0, null);
            if (j < 3000) {
                ug2.a(vg2Var, "PRAGMA busy_timeout = 3000");
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                q9.a(l0, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i(vg2 vg2Var) {
        Object b2;
        j(vg2Var);
        k(vg2Var);
        h(vg2Var);
        ci2 l0 = vg2Var.l0("PRAGMA user_version");
        try {
            l0.k0();
            int i = (int) l0.getLong(0);
            q9.a(l0, null);
            if (i != r().e()) {
                ug2.a(vg2Var, "BEGIN EXCLUSIVE TRANSACTION");
                try {
                    we2.a aVar = we2.n;
                    if (i == 0) {
                        x(vg2Var);
                    } else {
                        y(vg2Var, i, r().e());
                    }
                    ug2.a(vg2Var, "PRAGMA user_version = " + r().e());
                    b2 = we2.b(b83.a);
                } catch (Throwable th) {
                    we2.a aVar2 = we2.n;
                    b2 = we2.b(bf2.a(th));
                }
                if (we2.g(b2)) {
                    ug2.a(vg2Var, "END TRANSACTION");
                }
                Throwable d = we2.d(b2);
                if (d != null) {
                    ug2.a(vg2Var, "ROLLBACK TRANSACTION");
                    throw d;
                }
            }
            z(vg2Var);
        } finally {
        }
    }

    private final void j(vg2 vg2Var) {
        if (o().g == sf2.d.o) {
            ug2.a(vg2Var, "PRAGMA journal_mode = WAL");
        } else {
            ug2.a(vg2Var, "PRAGMA journal_mode = TRUNCATE");
        }
    }

    private final void k(vg2 vg2Var) {
        if (o().g == sf2.d.o) {
            ug2.a(vg2Var, "PRAGMA synchronous = NORMAL");
        } else {
            ug2.a(vg2Var, "PRAGMA synchronous = FULL");
        }
    }

    private final void l(vg2 vg2Var) {
        ug2.a(vg2Var, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
    }

    private final void m(vg2 vg2Var) {
        if (!o().s) {
            r().b(vg2Var);
            return;
        }
        ci2 l0 = vg2Var.l0("SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'");
        try {
            List c2 = j20.c();
            while (l0.k0()) {
                String Q = l0.Q(0);
                if (!vu2.H(Q, "sqlite_", false, 2, null) && !k61.a(Q, "android_metadata")) {
                    c2.add(f53.a(Q, Boolean.valueOf(k61.a(l0.Q(1), "view"))));
                }
            }
            List<i12> a2 = j20.a(c2);
            q9.a(l0, null);
            for (i12 i12Var : a2) {
                String str = (String) i12Var.a();
                if (((Boolean) i12Var.b()).booleanValue()) {
                    ug2.a(vg2Var, "DROP VIEW IF EXISTS " + str);
                } else {
                    ug2.a(vg2Var, "DROP TABLE IF EXISTS " + str);
                }
            }
        } finally {
        }
    }

    private final boolean s(vg2 vg2Var) {
        ci2 l0 = vg2Var.l0("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z = false;
            if (l0.k0()) {
                if (l0.getLong(0) == 0) {
                    z = true;
                }
            }
            q9.a(l0, null);
            return z;
        } finally {
        }
    }

    private final boolean t(vg2 vg2Var) {
        ci2 l0 = vg2Var.l0("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name = 'room_master_table'");
        try {
            boolean z = false;
            if (l0.k0()) {
                if (l0.getLong(0) != 0) {
                    z = true;
                }
            }
            q9.a(l0, null);
            return z;
        } finally {
        }
    }

    private final void u(vg2 vg2Var) {
        Iterator it = n().iterator();
        while (it.hasNext()) {
            ((sf2.b) it.next()).a(vg2Var);
        }
    }

    private final void v(vg2 vg2Var) {
        Iterator it = n().iterator();
        while (it.hasNext()) {
            ((sf2.b) it.next()).c(vg2Var);
        }
    }

    private final void w(vg2 vg2Var) {
        Iterator it = n().iterator();
        while (it.hasNext()) {
            ((sf2.b) it.next()).e(vg2Var);
        }
    }

    public abstract String A(String str);

    protected abstract List n();

    protected abstract zb0 o();

    protected final int p(sf2.d dVar) {
        k61.e(dVar, "<this>");
        int i = c.a[dVar.ordinal()];
        if (i == 1) {
            return 1;
        }
        if (i == 2) {
            return 4;
        }
        throw new IllegalStateException(("Can't get max number of reader for journal mode '" + dVar + '\'').toString());
    }

    protected final int q(sf2.d dVar) {
        k61.e(dVar, "<this>");
        int i = c.a[dVar.ordinal()];
        if (i == 1 || i == 2) {
            return 1;
        }
        throw new IllegalStateException(("Can't get max number of writers for journal mode '" + dVar + '\'').toString());
    }

    protected abstract wf2 r();

    protected final void x(vg2 vg2Var) {
        k61.e(vg2Var, "connection");
        boolean s = s(vg2Var);
        r().a(vg2Var);
        if (!s) {
            wf2.a j = r().j(vg2Var);
            if (!j.a) {
                throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + j.b).toString());
            }
        }
        B(vg2Var);
        r().f(vg2Var);
        u(vg2Var);
    }

    protected final void y(vg2 vg2Var, int i, int i2) {
        k61.e(vg2Var, "connection");
        List b2 = ql1.b(o().d, i, i2);
        if (b2 == null) {
            if (!ql1.d(o(), i, i2)) {
                m(vg2Var);
                v(vg2Var);
                r().a(vg2Var);
                return;
            } else {
                throw new IllegalStateException(("A migration from " + i + " to " + i2 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* functions.").toString());
            }
        }
        r().i(vg2Var);
        Iterator it = b2.iterator();
        while (it.hasNext()) {
            ((pl1) it.next()).a(vg2Var);
        }
        wf2.a j = r().j(vg2Var);
        if (j.a) {
            r().h(vg2Var);
            B(vg2Var);
        } else {
            throw new IllegalStateException(("Migration didn't properly handle: " + j.b).toString());
        }
    }

    protected final void z(vg2 vg2Var) {
        k61.e(vg2Var, "connection");
        f(vg2Var);
        r().g(vg2Var);
        w(vg2Var);
        this.a = true;
    }
}
