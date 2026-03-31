package defpackage;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import defpackage.cv0;
import defpackage.hw2;
import java.io.File;
import java.util.UUID;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class cv0 implements hw2 {
    public static final a t = new a(null);
    private final Context m;
    private final String n;
    private final hw2.a o;
    private final boolean p;
    private final boolean q;
    private final ra1 r;
    private boolean s;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b {
        private av0 a;

        public b(av0 av0Var) {
            this.a = av0Var;
        }

        public final av0 a() {
            return this.a;
        }

        public final void b(av0 av0Var) {
            this.a = av0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class c extends SQLiteOpenHelper {
        public static final C0086c t = new C0086c(null);
        private final Context m;
        private final b n;
        private final hw2.a o;
        private final boolean p;
        private boolean q;
        private final i62 r;
        private boolean s;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        private static final class a extends RuntimeException {
            private final b m;
            private final Throwable n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar, Throwable th) {
                super(th);
                k61.e(bVar, "callbackName");
                k61.e(th, "cause");
                this.m = bVar;
                this.n = th;
            }

            public final b a() {
                return this.m;
            }

            @Override // java.lang.Throwable
            public Throwable getCause() {
                return this.n;
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        public static final class b {
            public static final b m = new b("ON_CONFIGURE", 0);
            public static final b n = new b("ON_CREATE", 1);
            public static final b o = new b("ON_UPGRADE", 2);
            public static final b p = new b("ON_DOWNGRADE", 3);
            public static final b q = new b("ON_OPEN", 4);
            private static final /* synthetic */ b[] r;
            private static final /* synthetic */ ll0 s;

            static {
                b[] d = d();
                r = d;
                s = ml0.a(d);
            }

            private b(String str, int i) {
            }

            private static final /* synthetic */ b[] d() {
                return new b[]{m, n, o, p, q};
            }

            public static b valueOf(String str) {
                return (b) Enum.valueOf(b.class, str);
            }

            public static b[] values() {
                return (b[]) r.clone();
            }
        }

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: cv0$c$c, reason: collision with other inner class name */
        public static final class C0086c {
            public /* synthetic */ C0086c(qc0 qc0Var) {
                this();
            }

            public final av0 a(b bVar, SQLiteDatabase sQLiteDatabase) {
                k61.e(bVar, "refHolder");
                k61.e(sQLiteDatabase, "sqLiteDatabase");
                av0 a = bVar.a();
                if (a != null && a.w(sQLiteDatabase)) {
                    return a;
                }
                av0 av0Var = new av0(sQLiteDatabase);
                bVar.b(av0Var);
                return av0Var;
            }

            private C0086c() {
            }
        }

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        public /* synthetic */ class d {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[b.values().length];
                try {
                    iArr[b.m.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[b.n.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[b.o.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[b.p.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[b.q.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, String str, final b bVar, final hw2.a aVar, boolean z) {
            super(context, str, null, aVar.a, new DatabaseErrorHandler() { // from class: dv0
                @Override // android.database.DatabaseErrorHandler
                public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                    cv0.c.c(hw2.a.this, bVar, sQLiteDatabase);
                }
            });
            String str2;
            k61.e(context, "context");
            k61.e(bVar, "dbRef");
            k61.e(aVar, "callback");
            this.m = context;
            this.n = bVar;
            this.o = aVar;
            this.p = z;
            if (str == null) {
                str2 = UUID.randomUUID().toString();
                k61.d(str2, "toString(...)");
            } else {
                str2 = str;
            }
            this.r = new i62(str2, context.getCacheDir(), false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(hw2.a aVar, b bVar, SQLiteDatabase sQLiteDatabase) {
            C0086c c0086c = t;
            k61.b(sQLiteDatabase);
            aVar.c(c0086c.a(bVar, sQLiteDatabase));
        }

        private final SQLiteDatabase j(boolean z) {
            if (z) {
                SQLiteDatabase writableDatabase = super.getWritableDatabase();
                k61.b(writableDatabase);
                return writableDatabase;
            }
            SQLiteDatabase readableDatabase = super.getReadableDatabase();
            k61.b(readableDatabase);
            return readableDatabase;
        }

        private final SQLiteDatabase l(boolean z) {
            File parentFile;
            String databaseName = getDatabaseName();
            boolean z2 = this.s;
            if (databaseName != null && !z2 && (parentFile = this.m.getDatabasePath(databaseName).getParentFile()) != null) {
                parentFile.mkdirs();
                if (!parentFile.isDirectory()) {
                    Log.w("SupportSQLite", "Invalid database parent file, not a directory: " + parentFile);
                }
            }
            try {
                return j(z);
            } catch (Throwable unused) {
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException unused2) {
                }
                try {
                    return j(z);
                } catch (Throwable th) {
                    th = th;
                    if (th instanceof a) {
                        a aVar = (a) th;
                        Throwable cause = aVar.getCause();
                        int i = d.a[aVar.a().ordinal()];
                        if (i == 1) {
                            throw cause;
                        }
                        if (i == 2) {
                            throw cause;
                        }
                        if (i == 3) {
                            throw cause;
                        }
                        if (i == 4) {
                            throw cause;
                        }
                        if (i != 5) {
                            throw new yv1();
                        }
                        if (!(cause instanceof SQLiteException)) {
                            throw cause;
                        }
                        th = cause;
                    }
                    if (!(th instanceof SQLiteException) || databaseName == null || !this.p) {
                        throw th;
                    }
                    this.m.deleteDatabase(databaseName);
                    try {
                        return j(z);
                    } catch (a e) {
                        throw e.getCause();
                    }
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
        public void close() {
            try {
                i62.c(this.r, false, 1, null);
                super.close();
                this.n.b(null);
                this.s = false;
            } finally {
                this.r.d();
            }
        }

        public final fw2 e(boolean z) {
            fw2 g;
            try {
                this.r.b((this.s || getDatabaseName() == null) ? false : true);
                this.q = false;
                SQLiteDatabase l = l(z);
                if (this.q) {
                    close();
                    g = e(z);
                } else {
                    g = g(l);
                }
                this.r.d();
                return g;
            } catch (Throwable th) {
                this.r.d();
                throw th;
            }
        }

        public final av0 g(SQLiteDatabase sQLiteDatabase) {
            k61.e(sQLiteDatabase, "sqLiteDatabase");
            return t.a(this.n, sQLiteDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onConfigure(SQLiteDatabase sQLiteDatabase) {
            k61.e(sQLiteDatabase, "db");
            if (!this.q && this.o.a != sQLiteDatabase.getVersion()) {
                sQLiteDatabase.setMaxSqlCacheSize(1);
            }
            try {
                this.o.b(g(sQLiteDatabase));
            } catch (Throwable th) {
                throw new a(b.m, th);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            k61.e(sQLiteDatabase, "sqLiteDatabase");
            try {
                this.o.d(g(sQLiteDatabase));
            } catch (Throwable th) {
                throw new a(b.n, th);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            k61.e(sQLiteDatabase, "db");
            this.q = true;
            try {
                this.o.e(g(sQLiteDatabase), i, i2);
            } catch (Throwable th) {
                throw new a(b.p, th);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(SQLiteDatabase sQLiteDatabase) {
            k61.e(sQLiteDatabase, "db");
            if (!this.q) {
                try {
                    this.o.f(g(sQLiteDatabase));
                } catch (Throwable th) {
                    throw new a(b.q, th);
                }
            }
            this.s = true;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            k61.e(sQLiteDatabase, "sqLiteDatabase");
            this.q = true;
            try {
                this.o.g(g(sQLiteDatabase), i, i2);
            } catch (Throwable th) {
                throw new a(b.o, th);
            }
        }
    }

    public cv0(Context context, String str, hw2.a aVar, boolean z, boolean z2) {
        k61.e(context, "context");
        k61.e(aVar, "callback");
        this.m = context;
        this.n = str;
        this.o = aVar;
        this.p = z;
        this.q = z2;
        this.r = va1.a(new lv0() { // from class: bv0
            @Override // defpackage.lv0
            public final Object invoke() {
                cv0.c e;
                e = cv0.e(cv0.this);
                return e;
            }
        });
    }

    private final c c() {
        return (c) this.r.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c e(cv0 cv0Var) {
        c cVar;
        if (cv0Var.n == null || !cv0Var.p) {
            cVar = new c(cv0Var.m, cv0Var.n, new b(null), cv0Var.o, cv0Var.q);
        } else {
            cVar = new c(cv0Var.m, new File(bw2.a(cv0Var.m), cv0Var.n).getAbsolutePath(), new b(null), cv0Var.o, cv0Var.q);
        }
        cVar.setWriteAheadLoggingEnabled(cv0Var.s);
        return cVar;
    }

    @Override // defpackage.hw2
    public fw2 O() {
        return c().e(true);
    }

    @Override // defpackage.hw2, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.r.a()) {
            c().close();
        }
    }

    @Override // defpackage.hw2
    public String getDatabaseName() {
        return this.n;
    }

    @Override // defpackage.hw2
    public void setWriteAheadLoggingEnabled(boolean z) {
        if (this.r.a()) {
            c().setWriteAheadLoggingEnabled(z);
        }
        this.s = z;
    }
}
