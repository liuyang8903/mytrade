package defpackage;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;
import defpackage.x9;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class x9 implements hw2, ee0 {
    private final hw2 m;
    private final s9 n;
    private final a o;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a implements fw2 {
        private final s9 m;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* synthetic */ class b extends ow0 implements nv0 {
            public static final b v = new b();

            b() {
                super(1, fw2.class, "inTransaction", "inTransaction()Z", 0);
            }

            @Override // defpackage.nv0
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(fw2 fw2Var) {
                k61.e(fw2Var, "p0");
                return Boolean.valueOf(fw2Var.a0());
            }
        }

        public a(s9 s9Var) {
            k61.e(s9Var, "autoCloser");
            this.m = s9Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final b83 j(String str, fw2 fw2Var) {
            k61.e(fw2Var, "db");
            fw2Var.r(str);
            return b83.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final b83 l(String str, Object[] objArr, fw2 fw2Var) {
            k61.e(fw2Var, "db");
            fw2Var.K(str, objArr);
            return b83.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object t(fw2 fw2Var) {
            k61.e(fw2Var, "it");
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int u(String str, int i, ContentValues contentValues, String str2, Object[] objArr, fw2 fw2Var) {
            k61.e(fw2Var, "db");
            return fw2Var.M(str, i, contentValues, str2, objArr);
        }

        @Override // defpackage.fw2
        public /* synthetic */ void D() {
            ew2.a(this);
        }

        @Override // defpackage.fw2
        public void J() {
            fw2 i = this.m.i();
            k61.b(i);
            i.J();
        }

        @Override // defpackage.fw2
        public void K(final String str, final Object[] objArr) {
            k61.e(str, "sql");
            k61.e(objArr, "bindArgs");
            this.m.h(new nv0() { // from class: v9
                @Override // defpackage.nv0
                public final Object invoke(Object obj) {
                    b83 l;
                    l = x9.a.l(str, objArr, (fw2) obj);
                    return l;
                }
            });
        }

        @Override // defpackage.fw2
        public void L() {
            try {
                this.m.j().L();
            } catch (Throwable th) {
                this.m.g();
                throw th;
            }
        }

        @Override // defpackage.fw2
        public int M(final String str, final int i, final ContentValues contentValues, final String str2, final Object[] objArr) {
            k61.e(str, "table");
            k61.e(contentValues, "values");
            return ((Number) this.m.h(new nv0() { // from class: w9
                @Override // defpackage.nv0
                public final Object invoke(Object obj) {
                    int u;
                    u = x9.a.u(str, i, contentValues, str2, objArr, (fw2) obj);
                    return Integer.valueOf(u);
                }
            })).intValue();
        }

        @Override // defpackage.fw2
        public void P() {
            try {
                fw2 i = this.m.i();
                k61.b(i);
                i.P();
            } finally {
                this.m.g();
            }
        }

        @Override // defpackage.fw2
        public String Z() {
            return (String) this.m.h(new g72() { // from class: x9.a.d
                @Override // defpackage.g91
                public Object get(Object obj) {
                    return ((fw2) obj).Z();
                }
            });
        }

        @Override // defpackage.fw2
        public boolean a0() {
            if (this.m.i() == null) {
                return false;
            }
            return ((Boolean) this.m.h(b.v)).booleanValue();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.m.f();
        }

        @Override // defpackage.fw2
        public boolean e0() {
            return ((Boolean) this.m.h(new g72() { // from class: x9.a.c
                @Override // defpackage.g91
                public Object get(Object obj) {
                    return Boolean.valueOf(((fw2) obj).e0());
                }
            })).booleanValue();
        }

        @Override // defpackage.fw2
        public void i() {
            try {
                this.m.j().i();
            } catch (Throwable th) {
                this.m.g();
                throw th;
            }
        }

        @Override // defpackage.fw2
        public boolean isOpen() {
            fw2 i = this.m.i();
            if (i != null) {
                return i.isOpen();
            }
            return false;
        }

        @Override // defpackage.fw2
        public Cursor m(kw2 kw2Var) {
            k61.e(kw2Var, "query");
            try {
                return new c(this.m.j().m(kw2Var), this.m);
            } catch (Throwable th) {
                this.m.g();
                throw th;
            }
        }

        @Override // defpackage.fw2
        public List o() {
            return (List) this.m.h(new g72() { // from class: x9.a.a
                @Override // defpackage.g91
                public Object get(Object obj) {
                    return ((fw2) obj).o();
                }
            });
        }

        public final void q() {
            this.m.h(new nv0() { // from class: t9
                @Override // defpackage.nv0
                public final Object invoke(Object obj) {
                    Object t;
                    t = x9.a.t((fw2) obj);
                    return t;
                }
            });
        }

        @Override // defpackage.fw2
        public void r(final String str) {
            k61.e(str, "sql");
            this.m.h(new nv0() { // from class: u9
                @Override // defpackage.nv0
                public final Object invoke(Object obj) {
                    b83 j;
                    j = x9.a.j(str, (fw2) obj);
                    return j;
                }
            });
        }

        @Override // defpackage.fw2
        public mw2 z(String str) {
            k61.e(str, "sql");
            return new b(str, this.m);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b implements mw2 {
        public static final a t = new a(null);
        private final String m;
        private final s9 n;
        private int[] o;
        private long[] p;
        private double[] q;
        private String[] r;
        private byte[][] s;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        public static final class a {
            public /* synthetic */ a(qc0 qc0Var) {
                this();
            }

            private a() {
            }
        }

        public b(String str, s9 s9Var) {
            k61.e(str, "sql");
            k61.e(s9Var, "autoCloser");
            this.m = str;
            this.n = s9Var;
            this.o = new int[0];
            this.p = new long[0];
            this.q = new double[0];
            this.r = new String[0];
            this.s = new byte[0][];
        }

        private final void g(jw2 jw2Var) {
            int length = this.o.length;
            for (int i = 1; i < length; i++) {
                int i2 = this.o[i];
                if (i2 == 1) {
                    jw2Var.a(i, this.p[i]);
                } else if (i2 == 2) {
                    jw2Var.C(i, this.q[i]);
                } else if (i2 == 3) {
                    String str = this.r[i];
                    k61.b(str);
                    jw2Var.s(i, str);
                } else if (i2 == 4) {
                    byte[] bArr = this.s[i];
                    k61.b(bArr);
                    jw2Var.d(i, bArr);
                } else if (i2 == 5) {
                    jw2Var.f(i);
                }
            }
        }

        private final void l(int i, int i2) {
            int i3 = i2 + 1;
            int[] iArr = this.o;
            if (iArr.length < i3) {
                int[] copyOf = Arrays.copyOf(iArr, i3);
                k61.d(copyOf, "copyOf(...)");
                this.o = copyOf;
            }
            if (i == 1) {
                long[] jArr = this.p;
                if (jArr.length < i3) {
                    long[] copyOf2 = Arrays.copyOf(jArr, i3);
                    k61.d(copyOf2, "copyOf(...)");
                    this.p = copyOf2;
                    return;
                }
                return;
            }
            if (i == 2) {
                double[] dArr = this.q;
                if (dArr.length < i3) {
                    double[] copyOf3 = Arrays.copyOf(dArr, i3);
                    k61.d(copyOf3, "copyOf(...)");
                    this.q = copyOf3;
                    return;
                }
                return;
            }
            if (i == 3) {
                String[] strArr = this.r;
                if (strArr.length < i3) {
                    Object[] copyOf4 = Arrays.copyOf(strArr, i3);
                    k61.d(copyOf4, "copyOf(...)");
                    this.r = (String[]) copyOf4;
                    return;
                }
                return;
            }
            if (i != 4) {
                return;
            }
            byte[][] bArr = this.s;
            if (bArr.length < i3) {
                Object[] copyOf5 = Arrays.copyOf(bArr, i3);
                k61.d(copyOf5, "copyOf(...)");
                this.s = (byte[][]) copyOf5;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final b83 q(mw2 mw2Var) {
            k61.e(mw2Var, "statement");
            mw2Var.h();
            return b83.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int t(mw2 mw2Var) {
            k61.e(mw2Var, "obj");
            return mw2Var.y();
        }

        private final Object u(final nv0 nv0Var) {
            return this.n.h(new nv0() { // from class: z9
                @Override // defpackage.nv0
                public final Object invoke(Object obj) {
                    Object v;
                    v = x9.b.v(x9.b.this, nv0Var, (fw2) obj);
                    return v;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object v(b bVar, nv0 nv0Var, fw2 fw2Var) {
            k61.e(fw2Var, "db");
            mw2 z = fw2Var.z(bVar.m);
            bVar.g(z);
            return nv0Var.invoke(z);
        }

        @Override // defpackage.jw2
        public void C(int i, double d) {
            l(2, i);
            this.o[i] = 2;
            this.q[i] = d;
        }

        @Override // defpackage.jw2
        public void a(int i, long j) {
            l(1, i);
            this.o[i] = 1;
            this.p[i] = j;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            j();
        }

        @Override // defpackage.jw2
        public void d(int i, byte[] bArr) {
            k61.e(bArr, "value");
            l(4, i);
            this.o[i] = 4;
            this.s[i] = bArr;
        }

        @Override // defpackage.jw2
        public void f(int i) {
            l(5, i);
            this.o[i] = 5;
        }

        @Override // defpackage.mw2
        public void h() {
            u(new nv0() { // from class: y9
                @Override // defpackage.nv0
                public final Object invoke(Object obj) {
                    b83 q;
                    q = x9.b.q((mw2) obj);
                    return q;
                }
            });
        }

        public void j() {
            this.o = new int[0];
            this.p = new long[0];
            this.q = new double[0];
            this.r = new String[0];
            this.s = new byte[0][];
        }

        @Override // defpackage.jw2
        public void s(int i, String str) {
            k61.e(str, "value");
            l(3, i);
            this.o[i] = 3;
            this.r[i] = str;
        }

        @Override // defpackage.mw2
        public int y() {
            return ((Number) u(new nv0() { // from class: aa
                @Override // defpackage.nv0
                public final Object invoke(Object obj) {
                    int t2;
                    t2 = x9.b.t((mw2) obj);
                    return Integer.valueOf(t2);
                }
            })).intValue();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class c implements Cursor {
        private final Cursor m;
        private final s9 n;

        public c(Cursor cursor, s9 s9Var) {
            k61.e(cursor, "delegate");
            k61.e(s9Var, "autoCloser");
            this.m = cursor;
            this.n = s9Var;
        }

        @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.m.close();
            this.n.g();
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
            return this.m.getNotificationUri();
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
            this.m.setExtras(bundle);
        }

        @Override // android.database.Cursor
        public void setNotificationUri(ContentResolver contentResolver, Uri uri) {
            this.m.setNotificationUri(contentResolver, uri);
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

    public x9(hw2 hw2Var, s9 s9Var) {
        k61.e(hw2Var, "delegate");
        k61.e(s9Var, "autoCloser");
        this.m = hw2Var;
        this.n = s9Var;
        this.o = new a(s9Var);
        s9Var.l(b());
    }

    @Override // defpackage.hw2
    public fw2 O() {
        this.o.q();
        return this.o;
    }

    @Override // defpackage.ee0
    public hw2 b() {
        return this.m;
    }

    public final s9 c() {
        return this.n;
    }

    @Override // defpackage.hw2, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.o.close();
    }

    @Override // defpackage.hw2
    public String getDatabaseName() {
        return this.m.getDatabaseName();
    }

    @Override // defpackage.hw2
    public void setWriteAheadLoggingEnabled(boolean z) {
        this.m.setWriteAheadLoggingEnabled(z);
    }
}
