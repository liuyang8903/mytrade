package defpackage;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import android.util.Pair;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public interface ik2 extends Closeable {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static abstract class a {
        public static final C0103a b = new C0103a(null);
        public final int a;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: ik2$a$a, reason: collision with other inner class name */
        public static final class C0103a {
            public /* synthetic */ C0103a(sa0 sa0Var) {
                this();
            }

            private C0103a() {
            }
        }

        public a(int i) {
            this.a = i;
        }

        private final void a(String str) {
            if (yi2.r(str, ":memory:", true)) {
                return;
            }
            int length = str.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = v11.g(str.charAt(!z ? i : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            if (str.subSequence(i, length + 1).toString().length() == 0) {
                return;
            }
            Log.w("SupportSQLite", "deleting the database file: " + str);
            try {
                ck2.a(new File(str));
            } catch (Exception e) {
                Log.w("SupportSQLite", "delete failed: ", e);
            }
        }

        public void b(hk2 hk2Var) {
            v11.e(hk2Var, "db");
        }

        public void c(hk2 hk2Var) {
            v11.e(hk2Var, "db");
            Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + hk2Var + ".path");
            if (!hk2Var.isOpen()) {
                String T = hk2Var.T();
                if (T != null) {
                    a(T);
                    return;
                }
                return;
            }
            List list = null;
            try {
                try {
                    list = hk2Var.l();
                } finally {
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            Object obj = ((Pair) it.next()).second;
                            v11.d(obj, "p.second");
                            a((String) obj);
                        }
                    } else {
                        String T2 = hk2Var.T();
                        if (T2 != null) {
                            a(T2);
                        }
                    }
                }
            } catch (SQLiteException unused) {
            }
            try {
                hk2Var.close();
            } catch (IOException unused2) {
            }
            if (list != null) {
                return;
            }
        }

        public abstract void d(hk2 hk2Var);

        public abstract void e(hk2 hk2Var, int i, int i2);

        public void f(hk2 hk2Var) {
            v11.e(hk2Var, "db");
        }

        public abstract void g(hk2 hk2Var, int i, int i2);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b {
        public static final C0104b f = new C0104b(null);
        public final Context a;
        public final String b;
        public final a c;
        public final boolean d;
        public final boolean e;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        public static class a {
            private final Context a;
            private String b;
            private a c;
            private boolean d;
            private boolean e;

            public a(Context context) {
                v11.e(context, "context");
                this.a = context;
            }

            public a a(boolean z) {
                this.e = z;
                return this;
            }

            public b b() {
                String str;
                a aVar = this.c;
                if (aVar == null) {
                    throw new IllegalArgumentException("Must set a callback to create the configuration.");
                }
                if (this.d && ((str = this.b) == null || str.length() == 0)) {
                    throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
                }
                return new b(this.a, this.b, aVar, this.d, this.e);
            }

            public a c(a aVar) {
                v11.e(aVar, "callback");
                this.c = aVar;
                return this;
            }

            public a d(String str) {
                this.b = str;
                return this;
            }

            public a e(boolean z) {
                this.d = z;
                return this;
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: ik2$b$b, reason: collision with other inner class name */
        public static final class C0104b {
            public /* synthetic */ C0104b(sa0 sa0Var) {
                this();
            }

            public final a a(Context context) {
                v11.e(context, "context");
                return new a(context);
            }

            private C0104b() {
            }
        }

        public b(Context context, String str, a aVar, boolean z, boolean z2) {
            v11.e(context, "context");
            v11.e(aVar, "callback");
            this.a = context;
            this.b = str;
            this.c = aVar;
            this.d = z;
            this.e = z2;
        }

        public static final a a(Context context) {
            return f.a(context);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface c {
        ik2 a(b bVar);
    }

    hk2 H();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    String getDatabaseName();

    void setWriteAheadLoggingEnabled(boolean z);
}
