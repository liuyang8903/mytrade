package defpackage;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class w9 implements ik2, ic0 {
    private final ik2 m;
    public final v9 n;
    private final a o;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a implements hk2 {
        private final v9 m;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: w9$a$a, reason: collision with other inner class name */
        static final class C0187a extends z41 implements lr0 {
            public static final C0187a n = new C0187a();

            C0187a() {
                super(1);
            }

            @Override // defpackage.lr0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List g(hk2 hk2Var) {
                v11.e(hk2Var, "obj");
                return hk2Var.l();
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        static final class b extends z41 implements lr0 {
            final /* synthetic */ String n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(String str) {
                super(1);
                this.n = str;
            }

            @Override // defpackage.lr0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object g(hk2 hk2Var) {
                v11.e(hk2Var, "db");
                hk2Var.o(this.n);
                return null;
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        static final class c extends z41 implements lr0 {
            final /* synthetic */ String n;
            final /* synthetic */ Object[] o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(String str, Object[] objArr) {
                super(1);
                this.n = str;
                this.o = objArr;
            }

            @Override // defpackage.lr0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object g(hk2 hk2Var) {
                v11.e(hk2Var, "db");
                hk2Var.D(this.n, this.o);
                return null;
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* synthetic */ class d extends ms0 implements lr0 {
            public static final d v = new d();

            d() {
                super(1, hk2.class, "inTransaction", "inTransaction()Z", 0);
            }

            @Override // defpackage.lr0
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public final Boolean g(hk2 hk2Var) {
                v11.e(hk2Var, "p0");
                return Boolean.valueOf(hk2Var.U());
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        static final class e extends z41 implements lr0 {
            public static final e n = new e();

            e() {
                super(1);
            }

            @Override // defpackage.lr0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean g(hk2 hk2Var) {
                v11.e(hk2Var, "db");
                return Boolean.valueOf(hk2Var.Y());
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        static final class f extends z41 implements lr0 {
            public static final f n = new f();

            f() {
                super(1);
            }

            @Override // defpackage.lr0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String g(hk2 hk2Var) {
                v11.e(hk2Var, "obj");
                return hk2Var.T();
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        static final class g extends z41 implements lr0 {
            public static final g n = new g();

            g() {
                super(1);
            }

            @Override // defpackage.lr0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object g(hk2 hk2Var) {
                v11.e(hk2Var, "it");
                return null;
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        static final class h extends z41 implements lr0 {
            final /* synthetic */ String n;
            final /* synthetic */ int o;
            final /* synthetic */ ContentValues p;
            final /* synthetic */ String q;
            final /* synthetic */ Object[] r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            h(String str, int i, ContentValues contentValues, String str2, Object[] objArr) {
                super(1);
                this.n = str;
                this.o = i;
                this.p = contentValues;
                this.q = str2;
                this.r = objArr;
            }

            @Override // defpackage.lr0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Integer g(hk2 hk2Var) {
                v11.e(hk2Var, "db");
                return Integer.valueOf(hk2Var.F(this.n, this.o, this.p, this.q, this.r));
            }
        }

        public a(v9 v9Var) {
            v11.e(v9Var, "autoCloser");
            this.m = v9Var;
        }

        @Override // defpackage.hk2
        public void B() {
            qu2 qu2Var;
            hk2 h2 = this.m.h();
            if (h2 != null) {
                h2.B();
                qu2Var = qu2.a;
            } else {
                qu2Var = null;
            }
            if (qu2Var == null) {
                throw new IllegalStateException("setTransactionSuccessful called but delegateDb is null");
            }
        }

        @Override // defpackage.hk2
        public Cursor C(kk2 kk2Var, CancellationSignal cancellationSignal) {
            v11.e(kk2Var, "query");
            try {
                return new c(this.m.j().C(kk2Var, cancellationSignal), this.m);
            } catch (Throwable th) {
                this.m.e();
                throw th;
            }
        }

        @Override // defpackage.hk2
        public void D(String str, Object[] objArr) {
            v11.e(str, "sql");
            v11.e(objArr, "bindArgs");
            this.m.g(new c(str, objArr));
        }

        @Override // defpackage.hk2
        public void E() {
            try {
                this.m.j().E();
            } catch (Throwable th) {
                this.m.e();
                throw th;
            }
        }

        @Override // defpackage.hk2
        public int F(String str, int i, ContentValues contentValues, String str2, Object[] objArr) {
            v11.e(str, "table");
            v11.e(contentValues, "values");
            return ((Number) this.m.g(new h(str, i, contentValues, str2, objArr))).intValue();
        }

        @Override // defpackage.hk2
        public Cursor J(String str) {
            v11.e(str, "query");
            try {
                return new c(this.m.j().J(str), this.m);
            } catch (Throwable th) {
                this.m.e();
                throw th;
            }
        }

        @Override // defpackage.hk2
        public void K() {
            if (this.m.h() == null) {
                throw new IllegalStateException("End transaction called but delegateDb is null");
            }
            try {
                hk2 h2 = this.m.h();
                v11.b(h2);
                h2.K();
            } finally {
                this.m.e();
            }
        }

        @Override // defpackage.hk2
        public String T() {
            return (String) this.m.g(f.n);
        }

        @Override // defpackage.hk2
        public boolean U() {
            if (this.m.h() == null) {
                return false;
            }
            return ((Boolean) this.m.g(d.v)).booleanValue();
        }

        @Override // defpackage.hk2
        public boolean Y() {
            return ((Boolean) this.m.g(e.n)).booleanValue();
        }

        public final void a() {
            this.m.g(g.n);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.m.d();
        }

        @Override // defpackage.hk2
        public void f() {
            try {
                this.m.j().f();
            } catch (Throwable th) {
                this.m.e();
                throw th;
            }
        }

        @Override // defpackage.hk2
        public Cursor i(kk2 kk2Var) {
            v11.e(kk2Var, "query");
            try {
                return new c(this.m.j().i(kk2Var), this.m);
            } catch (Throwable th) {
                this.m.e();
                throw th;
            }
        }

        @Override // defpackage.hk2
        public boolean isOpen() {
            hk2 h2 = this.m.h();
            if (h2 == null) {
                return false;
            }
            return h2.isOpen();
        }

        @Override // defpackage.hk2
        public List l() {
            return (List) this.m.g(C0187a.n);
        }

        @Override // defpackage.hk2
        public void o(String str) {
            v11.e(str, "sql");
            this.m.g(new b(str));
        }

        @Override // defpackage.hk2
        public lk2 u(String str) {
            v11.e(str, "sql");
            return new b(str, this.m);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class c implements Cursor {
        private final Cursor m;
        private final v9 n;

        public c(Cursor cursor, v9 v9Var) {
            v11.e(cursor, "delegate");
            v11.e(v9Var, "autoCloser");
            this.m = cursor;
            this.n = v9Var;
        }

        @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.m.close();
            this.n.e();
        }

        @Override // android.database.Cursor
        public void copyStringToBuffer(int i, CharArrayBuffer charArrayBuffer) {
            this.m.copyStringToBuffer(i, charArrayBuffer);
        }

        @Override // android.database.Cursor
        public void deactivate() {
            this.m.deactivate();
        }

        @Override // android.database.Cursor
        public byte[] getBlob(int i) {
            return this.m.getBlob(i);
        }

        @Override // android.database.Cursor
        public int getColumnCount() {
            return this.m.getColumnCount();
        }

        @Override // android.database.Cursor
        public int getColumnIndex(String str) {
            return this.m.getColumnIndex(str);
        }

        @Override // android.database.Cursor
        public int getColumnIndexOrThrow(String str) {
            return this.m.getColumnIndexOrThrow(str);
        }

        @Override // android.database.Cursor
        public String getColumnName(int i) {
            return this.m.getColumnName(i);
        }

        @Override // android.database.Cursor
        public String[] getColumnNames() {
            return this.m.getColumnNames();
        }

        @Override // android.database.Cursor
        public int getCount() {
            return this.m.getCount();
        }

        @Override // android.database.Cursor
        public double getDouble(int i) {
            return this.m.getDouble(i);
        }

        @Override // android.database.Cursor
        public Bundle getExtras() {
            return this.m.getExtras();
        }

        @Override // android.database.Cursor
        public float getFloat(int i) {
            return this.m.getFloat(i);
        }

        @Override // android.database.Cursor
        public int getInt(int i) {
            return this.m.getInt(i);
        }

        @Override // android.database.Cursor
        public long getLong(int i) {
            return this.m.getLong(i);
        }

        @Override // android.database.Cursor
        public Uri getNotificationUri() {
            return dk2.a(this.m);
        }

        @Override // android.database.Cursor
        public List getNotificationUris() {
            return gk2.a(this.m);
        }

        @Override // android.database.Cursor
        public int getPosition() {
            return this.m.getPosition();
        }

        @Override // android.database.Cursor
        public short getShort(int i) {
            return this.m.getShort(i);
        }

        @Override // android.database.Cursor
        public String getString(int i) {
            return this.m.getString(i);
        }

        @Override // android.database.Cursor
        public int getType(int i) {
            return this.m.getType(i);
        }

        @Override // android.database.Cursor
        public boolean getWantsAllOnMoveCalls() {
            return this.m.getWantsAllOnMoveCalls();
        }

        @Override // android.database.Cursor
        public boolean isAfterLast() {
            return this.m.isAfterLast();
        }

        @Override // android.database.Cursor
        public boolean isBeforeFirst() {
            return this.m.isBeforeFirst();
        }

        @Override // android.database.Cursor
        public boolean isClosed() {
            return this.m.isClosed();
        }

        @Override // android.database.Cursor
        public boolean isFirst() {
            return this.m.isFirst();
        }

        @Override // android.database.Cursor
        public boolean isLast() {
            return this.m.isLast();
        }

        @Override // android.database.Cursor
        public boolean isNull(int i) {
            return this.m.isNull(i);
        }

        @Override // android.database.Cursor
        public boolean move(int i) {
            return this.m.move(i);
        }

        @Override // android.database.Cursor
        public boolean moveToFirst() {
            return this.m.moveToFirst();
        }

        @Override // android.database.Cursor
        public boolean moveToLast() {
            return this.m.moveToLast();
        }

        @Override // android.database.Cursor
        public boolean moveToNext() {
            return this.m.moveToNext();
        }

        @Override // android.database.Cursor
        public boolean moveToPosition(int i) {
            return this.m.moveToPosition(i);
        }

        @Override // android.database.Cursor
        public boolean moveToPrevious() {
            return this.m.moveToPrevious();
        }

        @Override // android.database.Cursor
        public void registerContentObserver(ContentObserver contentObserver) {
            this.m.registerContentObserver(contentObserver);
        }

        @Override // android.database.Cursor
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            this.m.registerDataSetObserver(dataSetObserver);
        }

        @Override // android.database.Cursor
        public boolean requery() {
            return this.m.requery();
        }

        @Override // android.database.Cursor
        public Bundle respond(Bundle bundle) {
            return this.m.respond(bundle);
        }

        @Override // android.database.Cursor
        public void setExtras(Bundle bundle) {
            v11.e(bundle, "extras");
            fk2.a(this.m, bundle);
        }

        @Override // android.database.Cursor
        public void setNotificationUri(ContentResolver contentResolver, Uri uri) {
            this.m.setNotificationUri(contentResolver, uri);
        }

        @Override // android.database.Cursor
        public void setNotificationUris(ContentResolver contentResolver, List list) {
            v11.e(contentResolver, "cr");
            v11.e(list, "uris");
            gk2.b(this.m, contentResolver, list);
        }

        @Override // android.database.Cursor
        public void unregisterContentObserver(ContentObserver contentObserver) {
            this.m.unregisterContentObserver(contentObserver);
        }

        @Override // android.database.Cursor
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            this.m.unregisterDataSetObserver(dataSetObserver);
        }
    }

    public w9(ik2 ik2Var, v9 v9Var) {
        v11.e(ik2Var, "delegate");
        v11.e(v9Var, "autoCloser");
        this.m = ik2Var;
        this.n = v9Var;
        v9Var.k(a());
        this.o = new a(v9Var);
    }

    @Override // defpackage.ik2
    public hk2 H() {
        this.o.a();
        return this.o;
    }

    @Override // defpackage.ic0
    public ik2 a() {
        return this.m;
    }

    @Override // defpackage.ik2, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.o.close();
    }

    @Override // defpackage.ik2
    public String getDatabaseName() {
        return this.m.getDatabaseName();
    }

    @Override // defpackage.ik2
    public void setWriteAheadLoggingEnabled(boolean z) {
        this.m.setWriteAheadLoggingEnabled(z);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class b implements lk2 {
        private final String m;
        private final v9 n;
        private final ArrayList o;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        static final class a extends z41 implements lr0 {
            public static final a n = new a();

            a() {
                super(1);
            }

            @Override // defpackage.lr0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Long g(lk2 lk2Var) {
                v11.e(lk2Var, "obj");
                return Long.valueOf(lk2Var.f0());
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: w9$b$b, reason: collision with other inner class name */
        static final class C0188b extends z41 implements lr0 {
            final /* synthetic */ lr0 o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0188b(lr0 lr0Var) {
                super(1);
                this.o = lr0Var;
            }

            @Override // defpackage.lr0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object g(hk2 hk2Var) {
                v11.e(hk2Var, "db");
                lk2 u = hk2Var.u(b.this.m);
                b.this.c(u);
                return this.o.g(u);
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        static final class c extends z41 implements lr0 {
            public static final c n = new c();

            c() {
                super(1);
            }

            @Override // defpackage.lr0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Integer g(lk2 lk2Var) {
                v11.e(lk2Var, "obj");
                return Integer.valueOf(lk2Var.t());
            }
        }

        public b(String str, v9 v9Var) {
            v11.e(str, "sql");
            v11.e(v9Var, "autoCloser");
            this.m = str;
            this.n = v9Var;
            this.o = new ArrayList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void c(lk2 lk2Var) {
            ArrayList arrayList = this.o;
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                arrayList.get(i2);
                i2++;
                int i3 = i + 1;
                if (i < 0) {
                    j10.p();
                }
                Object obj = this.o.get(i);
                if (obj == null) {
                    lk2Var.O(i3);
                } else if (obj instanceof Long) {
                    lk2Var.A(i3, ((Number) obj).longValue());
                } else if (obj instanceof Double) {
                    lk2Var.w(i3, ((Number) obj).doubleValue());
                } else if (obj instanceof String) {
                    lk2Var.p(i3, (String) obj);
                } else if (obj instanceof byte[]) {
                    lk2Var.G(i3, (byte[]) obj);
                }
                i = i3;
            }
        }

        private final Object d(lr0 lr0Var) {
            return this.n.g(new C0188b(lr0Var));
        }

        private final void e(int i, Object obj) {
            int size;
            int i2 = i - 1;
            if (i2 >= this.o.size() && (size = this.o.size()) <= i2) {
                while (true) {
                    this.o.add(null);
                    if (size == i2) {
                        break;
                    } else {
                        size++;
                    }
                }
            }
            this.o.set(i2, obj);
        }

        @Override // defpackage.jk2
        public void A(int i, long j) {
            e(i, Long.valueOf(j));
        }

        @Override // defpackage.jk2
        public void G(int i, byte[] bArr) {
            v11.e(bArr, "value");
            e(i, bArr);
        }

        @Override // defpackage.jk2
        public void O(int i) {
            e(i, null);
        }

        @Override // defpackage.lk2
        public long f0() {
            return ((Number) d(a.n)).longValue();
        }

        @Override // defpackage.jk2
        public void p(int i, String str) {
            v11.e(str, "value");
            e(i, str);
        }

        @Override // defpackage.lk2
        public int t() {
            return ((Number) d(c.n)).intValue();
        }

        @Override // defpackage.jk2
        public void w(int i, double d) {
            e(i, Double.valueOf(d));
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }
}
