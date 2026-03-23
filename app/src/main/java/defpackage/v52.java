package defpackage;

import android.database.Cursor;
import defpackage.ik2;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class v52 extends ik2.a {
    public static final a g = new a(null);
    private ba0 c;
    private final b d;
    private final String e;
    private final String f;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        public final boolean a(hk2 hk2Var) {
            v11.e(hk2Var, "db");
            Cursor J = hk2Var.J("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
            try {
                boolean z = false;
                if (J.moveToFirst()) {
                    if (J.getInt(0) == 0) {
                        z = true;
                    }
                }
                v00.a(J, null);
                return z;
            } finally {
            }
        }

        public final boolean b(hk2 hk2Var) {
            v11.e(hk2Var, "db");
            Cursor J = hk2Var.J("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
            try {
                boolean z = false;
                if (J.moveToFirst()) {
                    if (J.getInt(0) != 0) {
                        z = true;
                    }
                }
                v00.a(J, null);
                return z;
            } finally {
            }
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static abstract class b {
        public final int a;

        public b(int i) {
            this.a = i;
        }

        public abstract void a(hk2 hk2Var);

        public abstract void b(hk2 hk2Var);

        public abstract void c(hk2 hk2Var);

        public abstract void d(hk2 hk2Var);

        public abstract void e(hk2 hk2Var);

        public abstract void f(hk2 hk2Var);

        public abstract c g(hk2 hk2Var);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class c {
        public final boolean a;
        public final String b;

        public c(boolean z, String str) {
            this.a = z;
            this.b = str;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v52(ba0 ba0Var, b bVar, String str, String str2) {
        super(bVar.a);
        v11.e(ba0Var, "configuration");
        v11.e(bVar, "delegate");
        v11.e(str, "identityHash");
        v11.e(str2, "legacyHash");
        this.c = ba0Var;
        this.d = bVar;
        this.e = str;
        this.f = str2;
    }

    private final void h(hk2 hk2Var) {
        if (!g.b(hk2Var)) {
            c g2 = this.d.g(hk2Var);
            if (g2.a) {
                this.d.e(hk2Var);
                j(hk2Var);
                return;
            } else {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + g2.b);
            }
        }
        Cursor i = hk2Var.i(new yf2("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
        try {
            String string = i.moveToFirst() ? i.getString(0) : null;
            v00.a(i, null);
            if (v11.a(this.e, string) || v11.a(this.f, string)) {
                return;
            }
            throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + this.e + ", found: " + string);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                v00.a(i, th);
                throw th2;
            }
        }
    }

    private final void i(hk2 hk2Var) {
        hk2Var.o("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
    }

    private final void j(hk2 hk2Var) {
        i(hk2Var);
        hk2Var.o(u52.a(this.e));
    }

    @Override // ik2.a
    public void b(hk2 hk2Var) {
        v11.e(hk2Var, "db");
        super.b(hk2Var);
    }

    @Override // ik2.a
    public void d(hk2 hk2Var) {
        v11.e(hk2Var, "db");
        boolean a2 = g.a(hk2Var);
        this.d.a(hk2Var);
        if (!a2) {
            c g2 = this.d.g(hk2Var);
            if (!g2.a) {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + g2.b);
            }
        }
        j(hk2Var);
        this.d.c(hk2Var);
    }

    @Override // ik2.a
    public void e(hk2 hk2Var, int i, int i2) {
        v11.e(hk2Var, "db");
        g(hk2Var, i, i2);
    }

    @Override // ik2.a
    public void f(hk2 hk2Var) {
        v11.e(hk2Var, "db");
        super.f(hk2Var);
        h(hk2Var);
        this.d.d(hk2Var);
        this.c = null;
    }

    @Override // ik2.a
    public void g(hk2 hk2Var, int i, int i2) {
        List d;
        v11.e(hk2Var, "db");
        ba0 ba0Var = this.c;
        if (ba0Var == null || (d = ba0Var.d.d(i, i2)) == null) {
            ba0 ba0Var2 = this.c;
            if (ba0Var2 != null && !ba0Var2.a(i, i2)) {
                this.d.b(hk2Var);
                this.d.a(hk2Var);
                return;
            }
            throw new IllegalStateException("A migration from " + i + " to " + i2 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
        }
        this.d.f(hk2Var);
        Iterator it = d.iterator();
        while (it.hasNext()) {
            ((rf1) it.next()).a(hk2Var);
        }
        c g2 = this.d.g(hk2Var);
        if (g2.a) {
            this.d.e(hk2Var);
            j(hk2Var);
        } else {
            throw new IllegalStateException("Migration didn't properly handle: " + g2.b);
        }
    }
}
