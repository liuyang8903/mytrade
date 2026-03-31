package defpackage;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import android.util.Pair;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public interface hw2 extends Closeable {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static abstract class a {
        public static final C0102a b = new C0102a(null);
        public final int a;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: hw2$a$a, reason: collision with other inner class name */
        public static final class C0102a {
            public /* synthetic */ C0102a(qc0 qc0Var) {
                this();
            }

            private C0102a() {
            }
        }

        public a(int i) {
            this.a = i;
        }

        private final void a(String str) {
            if (vu2.x(str, ":memory:", true)) {
                return;
            }
            int length = str.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = k61.g(str.charAt(!z ? i : length), 32) <= 0;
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
                SQLiteDatabase.deleteDatabase(new File(str));
            } catch (Exception e) {
                Log.w("SupportSQLite", "delete failed: ", e);
            }
        }

        public void b(fw2 fw2Var) {
            k61.e(fw2Var, "db");
        }

        public void c(fw2 fw2Var) {
            k61.e(fw2Var, "db");
            Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + fw2Var + ".path");
            if (!fw2Var.isOpen()) {
                String Z = fw2Var.Z();
                if (Z != null) {
                    a(Z);
                    return;
                }
                return;
            }
            List list = null;
            try {
                try {
                    list = fw2Var.o();
                } finally {
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            Object obj = ((Pair) it.next()).second;
                            k61.d(obj, "second");
                            a((String) obj);
                        }
                    } else {
                        String Z2 = fw2Var.Z();
                        if (Z2 != null) {
                            a(Z2);
                        }
                    }
                }
            } catch (SQLiteException unused) {
            }
            try {
                fw2Var.close();
            } catch (IOException unused2) {
            }
            if (list != null) {
                return;
            }
        }

        public abstract void d(fw2 fw2Var);

        public abstract void e(fw2 fw2Var, int i, int i2);

        public abstract void f(fw2 fw2Var);

        public abstract void g(fw2 fw2Var, int i, int i2);
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b {
        public static final C0103b f = new C0103b(null);
        public final Context a;
        public final String b;
        public final a c;
        public final boolean d;
        public final boolean e;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        public static class a {
            private final Context a;
            private String b;
            private a c;
            private boolean d;
            private boolean e;

            public a(Context context) {
                k61.e(context, "context");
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
                k61.e(aVar, "callback");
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

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: hw2$b$b, reason: collision with other inner class name */
        public static final class C0103b {
            public /* synthetic */ C0103b(qc0 qc0Var) {
                this();
            }

            public final a a(Context context) {
                k61.e(context, "context");
                return new a(context);
            }

            private C0103b() {
            }
        }

        public b(Context context, String str, a aVar, boolean z, boolean z2) {
            k61.e(context, "context");
            k61.e(aVar, "callback");
            this.a = context;
            this.b = str;
            this.c = aVar;
            this.d = z;
            this.e = z2;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface c {
        hw2 a(b bVar);
    }

    fw2 O();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    String getDatabaseName();

    void setWriteAheadLoggingEnabled(boolean z);
}
