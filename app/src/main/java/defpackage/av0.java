package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.database.sqlite.SQLiteStatement;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import android.text.TextUtils;
import java.lang.reflect.Method;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class av0 implements fw2 {
    public static final a n = new a(null);
    private static final String[] o = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};
    private static final String[] p = new String[0];
    private static final ra1 q;
    private static final ra1 r;
    private final SQLiteDatabase m;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Method c() {
            return (Method) av0.r.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Method d() {
            return (Method) av0.q.getValue();
        }

        private a() {
        }
    }

    static {
        ab1 ab1Var = ab1.o;
        q = va1.b(ab1Var, new lv0() { // from class: yu0
            @Override // defpackage.lv0
            public final Object invoke() {
                Method u;
                u = av0.u();
                return u;
            }
        });
        r = va1.b(ab1Var, new lv0() { // from class: zu0
            @Override // defpackage.lv0
            public final Object invoke() {
                Method q2;
                q2 = av0.q();
                return q2;
            }
        });
    }

    public av0(SQLiteDatabase sQLiteDatabase) {
        k61.e(sQLiteDatabase, "delegate");
        this.m = sQLiteDatabase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Cursor A(ew0 ew0Var, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        return (Cursor) ew0Var.h(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Method q() {
        Class<?> returnType;
        try {
            Method d = n.d();
            if (d == null || (returnType = d.getReturnType()) == null) {
                return null;
            }
            Class<?> cls = Integer.TYPE;
            return returnType.getDeclaredMethod("beginTransaction", cls, SQLiteTransactionListener.class, cls, CancellationSignal.class);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Method u() {
        try {
            Method declaredMethod = SQLiteDatabase.class.getDeclaredMethod("getThreadSession", null);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    private final void v(SQLiteTransactionListener sQLiteTransactionListener) {
        a aVar = n;
        if (aVar.c() == null || aVar.d() == null) {
            if (sQLiteTransactionListener != null) {
                t(sQLiteTransactionListener);
                return;
            } else {
                i();
                return;
            }
        }
        Method c = aVar.c();
        k61.b(c);
        Method d = aVar.d();
        k61.b(d);
        Object invoke = d.invoke(this.m, null);
        if (invoke == null) {
            throw new IllegalStateException("Required value was null.");
        }
        c.invoke(invoke, 0, sQLiteTransactionListener, 0, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SQLiteCursor x(kw2 kw2Var, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        k61.b(sQLiteQuery);
        kw2Var.b(new fv0(sQLiteQuery));
        return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
    }

    @Override // defpackage.fw2
    public void D() {
        v(null);
    }

    @Override // defpackage.fw2
    public void J() {
        this.m.setTransactionSuccessful();
    }

    @Override // defpackage.fw2
    public void K(String str, Object[] objArr) {
        k61.e(str, "sql");
        k61.e(objArr, "bindArgs");
        this.m.execSQL(str, objArr);
    }

    @Override // defpackage.fw2
    public void L() {
        this.m.beginTransactionNonExclusive();
    }

    @Override // defpackage.fw2
    public int M(String str, int i, ContentValues contentValues, String str2, Object[] objArr) {
        k61.e(str, "table");
        k61.e(contentValues, "values");
        if (contentValues.size() == 0) {
            throw new IllegalArgumentException("Empty values");
        }
        int size = contentValues.size();
        int length = objArr == null ? size : objArr.length + size;
        Object[] objArr2 = new Object[length];
        StringBuilder sb = new StringBuilder();
        sb.append("UPDATE ");
        sb.append(o[i]);
        sb.append(str);
        sb.append(" SET ");
        int i2 = 0;
        for (String str3 : contentValues.keySet()) {
            sb.append(i2 > 0 ? "," : "");
            sb.append(str3);
            objArr2[i2] = contentValues.get(str3);
            sb.append("=?");
            i2++;
        }
        if (objArr != null) {
            for (int i3 = size; i3 < length; i3++) {
                objArr2[i3] = objArr[i3 - size];
            }
        }
        if (!TextUtils.isEmpty(str2)) {
            sb.append(" WHERE ");
            sb.append(str2);
        }
        mw2 z = z(sb.toString());
        fr2.a.b(z, objArr2);
        return z.y();
    }

    @Override // defpackage.fw2
    public void P() {
        this.m.endTransaction();
    }

    @Override // defpackage.fw2
    public String Z() {
        return this.m.getPath();
    }

    @Override // defpackage.fw2
    public boolean a0() {
        return this.m.inTransaction();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.m.close();
    }

    @Override // defpackage.fw2
    public boolean e0() {
        return this.m.isWriteAheadLoggingEnabled();
    }

    @Override // defpackage.fw2
    public void i() {
        this.m.beginTransaction();
    }

    @Override // defpackage.fw2
    public boolean isOpen() {
        return this.m.isOpen();
    }

    @Override // defpackage.fw2
    public Cursor m(final kw2 kw2Var) {
        k61.e(kw2Var, "query");
        final ew0 ew0Var = new ew0() { // from class: wu0
            @Override // defpackage.ew0
            public final Object h(Object obj, Object obj2, Object obj3, Object obj4) {
                SQLiteCursor x;
                x = av0.x(kw2.this, (SQLiteDatabase) obj, (SQLiteCursorDriver) obj2, (String) obj3, (SQLiteQuery) obj4);
                return x;
            }
        };
        Cursor rawQueryWithFactory = this.m.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: xu0
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                Cursor A;
                A = av0.A(ew0.this, sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
                return A;
            }
        }, kw2Var.a(), p, null);
        k61.d(rawQueryWithFactory, "rawQueryWithFactory(...)");
        return rawQueryWithFactory;
    }

    @Override // defpackage.fw2
    public List o() {
        return this.m.getAttachedDbs();
    }

    @Override // defpackage.fw2
    public void r(String str) {
        k61.e(str, "sql");
        this.m.execSQL(str);
    }

    public void t(SQLiteTransactionListener sQLiteTransactionListener) {
        k61.e(sQLiteTransactionListener, "transactionListener");
        this.m.beginTransactionWithListener(sQLiteTransactionListener);
    }

    public final boolean w(SQLiteDatabase sQLiteDatabase) {
        k61.e(sQLiteDatabase, "sqLiteDatabase");
        return k61.a(this.m, sQLiteDatabase);
    }

    @Override // defpackage.fw2
    public mw2 z(String str) {
        k61.e(str, "sql");
        SQLiteStatement compileStatement = this.m.compileStatement(str);
        k61.d(compileStatement, "compileStatement(...)");
        return new gv0(compileStatement);
    }
}
