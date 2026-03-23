package defpackage;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Build;
import android.util.Log;
import defpackage.ar0;
import defpackage.ik2;
import java.io.File;
import java.util.UUID;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ar0 implements ik2 {
    public static final a t = new a(null);
    private final Context m;
    private final String n;
    private final ik2.a o;
    private final boolean p;
    private final boolean q;
    private final t51 r;
    private boolean s;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b {
        private zq0 a;

        public b(zq0 zq0Var) {
            this.a = zq0Var;
        }

        public final zq0 a() {
            return this.a;
        }

        public final void b(zq0 zq0Var) {
            this.a = zq0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class c extends SQLiteOpenHelper {
        public static final C0062c t = new C0062c(null);
        private final Context m;
        private final b n;
        private final ik2.a o;
        private final boolean p;
        private boolean q;
        private final ex1 r;
        private boolean s;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        private static final class a extends RuntimeException {
            private final b m;
            private final Throwable n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar, Throwable th) {
                super(th);
                v11.e(bVar, "callbackName");
                v11.e(th, "cause");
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

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        public enum b {
            ON_CONFIGURE,
            ON_CREATE,
            ON_UPGRADE,
            ON_DOWNGRADE,
            ON_OPEN
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: ar0$c$c, reason: collision with other inner class name */
        public static final class C0062c {
            public /* synthetic */ C0062c(sa0 sa0Var) {
                this();
            }

            public final zq0 a(b bVar, SQLiteDatabase sQLiteDatabase) {
                v11.e(bVar, "refHolder");
                v11.e(sQLiteDatabase, "sqLiteDatabase");
                zq0 a = bVar.a();
                if (a != null && a.c(sQLiteDatabase)) {
                    return a;
                }
                zq0 zq0Var = new zq0(sQLiteDatabase);
                bVar.b(zq0Var);
                return zq0Var;
            }

            private C0062c() {
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        public /* synthetic */ class d {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[b.values().length];
                try {
                    iArr[b.ON_CONFIGURE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[b.ON_CREATE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[b.ON_UPGRADE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[b.ON_DOWNGRADE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[b.ON_OPEN.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, String str, final b bVar, final ik2.a aVar, boolean z) {
            super(context, str, null, aVar.a, new DatabaseErrorHandler() { // from class: br0
                @Override // android.database.DatabaseErrorHandler
                public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                    ar0.c.b(ik2.a.this, bVar, sQLiteDatabase);
                }
            });
            String str2;
            v11.e(context, "context");
            v11.e(bVar, "dbRef");
            v11.e(aVar, "callback");
            this.m = context;
            this.n = bVar;
            this.o = aVar;
            this.p = z;
            if (str == null) {
                str2 = UUID.randomUUID().toString();
                v11.d(str2, "randomUUID().toString()");
            } else {
                str2 = str;
            }
            this.r = new ex1(str2, context.getCacheDir(), false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(ik2.a aVar, b bVar, SQLiteDatabase sQLiteDatabase) {
            v11.e(aVar, "$callback");
            v11.e(bVar, "$dbRef");
            C0062c c0062c = t;
            v11.d(sQLiteDatabase, "dbObj");
            aVar.c(c0062c.a(bVar, sQLiteDatabase));
        }

        private final SQLiteDatabase e(boolean z) {
            if (z) {
                SQLiteDatabase writableDatabase = super.getWritableDatabase();
                v11.d(writableDatabase, "{\n                super.…eDatabase()\n            }");
                return writableDatabase;
            }
            SQLiteDatabase readableDatabase = super.getReadableDatabase();
            v11.d(readableDatabase, "{\n                super.…eDatabase()\n            }");
            return readableDatabase;
        }

        private final SQLiteDatabase g(boolean z) {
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
                return e(z);
            } catch (Throwable unused) {
                super.close();
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException unused2) {
                }
                try {
                    return e(z);
                } catch (Throwable th) {
                    super.close();
                    if (th instanceof a) {
                        a aVar = th;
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
                        if (!(cause instanceof SQLiteException)) {
                            throw cause;
                        }
                    } else {
                        if (!(th instanceof SQLiteException)) {
                            throw th;
                        }
                        if (databaseName == null || !this.p) {
                            throw th;
                        }
                    }
                    this.m.deleteDatabase(databaseName);
                    try {
                        return e(z);
                    } catch (a e) {
                        throw e.getCause();
                    }
                }
            }
        }

        public final hk2 c(boolean z) {
            hk2 d2;
            try {
                this.r.b((this.s || getDatabaseName() == null) ? false : true);
                this.q = false;
                SQLiteDatabase g = g(z);
                if (this.q) {
                    close();
                    d2 = c(z);
                } else {
                    d2 = d(g);
                }
                this.r.d();
                return d2;
            } catch (Throwable th) {
                this.r.d();
                throw th;
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
        public void close() {
            try {
                ex1.c(this.r, false, 1, null);
                super.close();
                this.n.b(null);
                this.s = false;
            } finally {
                this.r.d();
            }
        }

        public final zq0 d(SQLiteDatabase sQLiteDatabase) {
            v11.e(sQLiteDatabase, "sqLiteDatabase");
            return t.a(this.n, sQLiteDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onConfigure(SQLiteDatabase sQLiteDatabase) {
            v11.e(sQLiteDatabase, "db");
            if (!this.q && this.o.a != sQLiteDatabase.getVersion()) {
                sQLiteDatabase.setMaxSqlCacheSize(1);
            }
            try {
                this.o.b(d(sQLiteDatabase));
            } catch (Throwable th) {
                throw new a(b.ON_CONFIGURE, th);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            v11.e(sQLiteDatabase, "sqLiteDatabase");
            try {
                this.o.d(d(sQLiteDatabase));
            } catch (Throwable th) {
                throw new a(b.ON_CREATE, th);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            v11.e(sQLiteDatabase, "db");
            this.q = true;
            try {
                this.o.e(d(sQLiteDatabase), i, i2);
            } catch (Throwable th) {
                throw new a(b.ON_DOWNGRADE, th);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(SQLiteDatabase sQLiteDatabase) {
            v11.e(sQLiteDatabase, "db");
            if (!this.q) {
                try {
                    this.o.f(d(sQLiteDatabase));
                } catch (Throwable th) {
                    throw new a(b.ON_OPEN, th);
                }
            }
            this.s = true;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            v11.e(sQLiteDatabase, "sqLiteDatabase");
            this.q = true;
            try {
                this.o.g(d(sQLiteDatabase), i, i2);
            } catch (Throwable th) {
                throw new a(b.ON_UPGRADE, th);
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class d extends z41 implements jr0 {
        d() {
            super(0);
        }

        @Override // defpackage.jr0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final c b() {
            c cVar;
            if (Build.VERSION.SDK_INT < 23 || ar0.this.n == null || !ar0.this.p) {
                cVar = new c(ar0.this.m, ar0.this.n, new b(null), ar0.this.o, ar0.this.q);
            } else {
                cVar = new c(ar0.this.m, new File(ek2.a(ar0.this.m), ar0.this.n).getAbsolutePath(), new b(null), ar0.this.o, ar0.this.q);
            }
            ck2.d(cVar, ar0.this.s);
            return cVar;
        }
    }

    public ar0(Context context, String str, ik2.a aVar, boolean z, boolean z2) {
        v11.e(context, "context");
        v11.e(aVar, "callback");
        this.m = context;
        this.n = str;
        this.o = aVar;
        this.p = z;
        this.q = z2;
        this.r = w51.a(new d());
    }

    private final c j() {
        return (c) this.r.getValue();
    }

    @Override // defpackage.ik2
    public hk2 H() {
        return j().c(true);
    }

    @Override // defpackage.ik2, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.r.a()) {
            j().close();
        }
    }

    @Override // defpackage.ik2
    public String getDatabaseName() {
        return this.n;
    }

    @Override // defpackage.ik2
    public void setWriteAheadLoggingEnabled(boolean z) {
        if (this.r.a()) {
            ck2.d(j(), z);
        }
        this.s = z;
    }
}
