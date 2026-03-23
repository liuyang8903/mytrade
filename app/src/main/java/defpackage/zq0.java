package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.database.sqlite.SQLiteStatement;
import android.os.CancellationSignal;
import android.text.TextUtils;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class zq0 implements hk2 {
    public static final a n = new a(null);
    private static final String[] o = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};
    private static final String[] p = new String[0];
    private final SQLiteDatabase m;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends z41 implements cs0 {
        final /* synthetic */ kk2 n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(kk2 kk2Var) {
            super(4);
            this.n = kk2Var;
        }

        @Override // defpackage.cs0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SQLiteCursor m(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
            kk2 kk2Var = this.n;
            v11.b(sQLiteQuery);
            kk2Var.b(new dr0(sQLiteQuery));
            return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
        }
    }

    public zq0(SQLiteDatabase sQLiteDatabase) {
        v11.e(sQLiteDatabase, "delegate");
        this.m = sQLiteDatabase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Cursor d(cs0 cs0Var, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        v11.e(cs0Var, "$tmp0");
        return (Cursor) cs0Var.m(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Cursor e(kk2 kk2Var, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        v11.e(kk2Var, "$query");
        v11.b(sQLiteQuery);
        kk2Var.b(new dr0(sQLiteQuery));
        return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
    }

    @Override // defpackage.hk2
    public void B() {
        this.m.setTransactionSuccessful();
    }

    @Override // defpackage.hk2
    public Cursor C(final kk2 kk2Var, CancellationSignal cancellationSignal) {
        v11.e(kk2Var, "query");
        SQLiteDatabase sQLiteDatabase = this.m;
        String a2 = kk2Var.a();
        String[] strArr = p;
        v11.b(cancellationSignal);
        return ck2.c(sQLiteDatabase, a2, strArr, null, cancellationSignal, new SQLiteDatabase.CursorFactory() { // from class: xq0
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase2, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                Cursor e;
                e = zq0.e(kk2.this, sQLiteDatabase2, sQLiteCursorDriver, str, sQLiteQuery);
                return e;
            }
        });
    }

    @Override // defpackage.hk2
    public void D(String str, Object[] objArr) {
        v11.e(str, "sql");
        v11.e(objArr, "bindArgs");
        this.m.execSQL(str, objArr);
    }

    @Override // defpackage.hk2
    public void E() {
        this.m.beginTransactionNonExclusive();
    }

    @Override // defpackage.hk2
    public int F(String str, int i, ContentValues contentValues, String str2, Object[] objArr) {
        v11.e(str, "table");
        v11.e(contentValues, "values");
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
        String sb2 = sb.toString();
        v11.d(sb2, "StringBuilder().apply(builderAction).toString()");
        lk2 u = u(sb2);
        yf2.o.b(u, objArr2);
        return u.t();
    }

    @Override // defpackage.hk2
    public Cursor J(String str) {
        v11.e(str, "query");
        return i(new yf2(str));
    }

    @Override // defpackage.hk2
    public void K() {
        this.m.endTransaction();
    }

    @Override // defpackage.hk2
    public String T() {
        return this.m.getPath();
    }

    @Override // defpackage.hk2
    public boolean U() {
        return this.m.inTransaction();
    }

    @Override // defpackage.hk2
    public boolean Y() {
        return ck2.b(this.m);
    }

    public final boolean c(SQLiteDatabase sQLiteDatabase) {
        v11.e(sQLiteDatabase, "sqLiteDatabase");
        return v11.a(this.m, sQLiteDatabase);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.m.close();
    }

    @Override // defpackage.hk2
    public void f() {
        this.m.beginTransaction();
    }

    @Override // defpackage.hk2
    public Cursor i(kk2 kk2Var) {
        v11.e(kk2Var, "query");
        final b bVar = new b(kk2Var);
        Cursor rawQueryWithFactory = this.m.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: yq0
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                Cursor d;
                d = zq0.d(cs0.this, sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
                return d;
            }
        }, kk2Var.a(), p, null);
        v11.d(rawQueryWithFactory, "delegate.rawQueryWithFac…EMPTY_STRING_ARRAY, null)");
        return rawQueryWithFactory;
    }

    @Override // defpackage.hk2
    public boolean isOpen() {
        return this.m.isOpen();
    }

    @Override // defpackage.hk2
    public List l() {
        return this.m.getAttachedDbs();
    }

    @Override // defpackage.hk2
    public void o(String str) {
        v11.e(str, "sql");
        this.m.execSQL(str);
    }

    @Override // defpackage.hk2
    public lk2 u(String str) {
        v11.e(str, "sql");
        SQLiteStatement compileStatement = this.m.compileStatement(str);
        v11.d(compileStatement, "delegate.compileStatement(sql)");
        return new er0(compileStatement);
    }
}
