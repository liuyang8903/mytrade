package defpackage;

import android.database.Cursor;
import java.util.Arrays;
import java.util.Locale;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class lw2 implements ci2 {
    public static final a p = new a(null);
    private final fw2 m;
    private final String n;
    private boolean o;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        private final boolean b(String str) {
            String obj = vu2.v0(str).toString();
            if (obj.length() < 3) {
                return false;
            }
            String substring = obj.substring(0, 3);
            k61.d(substring, "substring(...)");
            String upperCase = substring.toUpperCase(Locale.ROOT);
            k61.d(upperCase, "toUpperCase(...)");
            int hashCode = upperCase.hashCode();
            if (hashCode != 79487) {
                if (hashCode != 81978) {
                    if (hashCode == 85954 && upperCase.equals("WIT")) {
                        return true;
                    }
                } else if (upperCase.equals("SEL")) {
                    return true;
                }
            } else if (upperCase.equals("PRA")) {
                return true;
            }
            return false;
        }

        public final lw2 a(fw2 fw2Var, String str) {
            k61.e(fw2Var, "db");
            k61.e(str, "sql");
            return b(str) ? new b(fw2Var, str) : new c(fw2Var, str);
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class b extends lw2 {
        public static final a w = new a(null);
        private int[] q;
        private long[] r;
        private double[] s;
        private String[] t;
        private byte[][] u;
        private Cursor v;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        public static final class a {
            public /* synthetic */ a(qc0 qc0Var) {
                this();
            }

            private a() {
            }
        }

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: lw2$b$b, reason: collision with other inner class name */
        public static final class C0110b implements kw2 {
            C0110b() {
            }

            @Override // defpackage.kw2
            public String a() {
                return b.this.c();
            }

            @Override // defpackage.kw2
            public void b(jw2 jw2Var) {
                k61.e(jw2Var, "statement");
                int length = b.this.q.length;
                for (int i = 1; i < length; i++) {
                    int i2 = b.this.q[i];
                    if (i2 == 1) {
                        jw2Var.a(i, b.this.r[i]);
                    } else if (i2 == 2) {
                        jw2Var.C(i, b.this.s[i]);
                    } else if (i2 == 3) {
                        String str = b.this.t[i];
                        k61.b(str);
                        jw2Var.s(i, str);
                    } else if (i2 == 4) {
                        byte[] bArr = b.this.u[i];
                        k61.b(bArr);
                        jw2Var.d(i, bArr);
                    } else if (i2 == 5) {
                        jw2Var.f(i);
                    }
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(fw2 fw2Var, String str) {
            super(fw2Var, str, null);
            k61.e(fw2Var, "db");
            k61.e(str, "sql");
            this.q = new int[0];
            this.r = new long[0];
            this.s = new double[0];
            this.t = new String[0];
            this.u = new byte[0][];
        }

        private final void A(Cursor cursor, int i) {
            if (i < 0 || i >= cursor.getColumnCount()) {
                ug2.b(25, "column index out of range");
                throw new r91();
            }
        }

        private final Cursor B() {
            Cursor cursor = this.v;
            if (cursor != null) {
                return cursor;
            }
            ug2.b(21, "no row");
            throw new r91();
        }

        private final void w(int i, int i2) {
            int i3 = i2 + 1;
            int[] iArr = this.q;
            if (iArr.length < i3) {
                int[] copyOf = Arrays.copyOf(iArr, i3);
                k61.d(copyOf, "copyOf(...)");
                this.q = copyOf;
            }
            if (i == 1) {
                long[] jArr = this.r;
                if (jArr.length < i3) {
                    long[] copyOf2 = Arrays.copyOf(jArr, i3);
                    k61.d(copyOf2, "copyOf(...)");
                    this.r = copyOf2;
                    return;
                }
                return;
            }
            if (i == 2) {
                double[] dArr = this.s;
                if (dArr.length < i3) {
                    double[] copyOf3 = Arrays.copyOf(dArr, i3);
                    k61.d(copyOf3, "copyOf(...)");
                    this.s = copyOf3;
                    return;
                }
                return;
            }
            if (i == 3) {
                String[] strArr = this.t;
                if (strArr.length < i3) {
                    Object[] copyOf4 = Arrays.copyOf(strArr, i3);
                    k61.d(copyOf4, "copyOf(...)");
                    this.t = (String[]) copyOf4;
                    return;
                }
                return;
            }
            if (i != 4) {
                return;
            }
            byte[][] bArr = this.u;
            if (bArr.length < i3) {
                Object[] copyOf5 = Arrays.copyOf(bArr, i3);
                k61.d(copyOf5, "copyOf(...)");
                this.u = (byte[][]) copyOf5;
            }
        }

        private final void x() {
            if (this.v == null) {
                this.v = b().m(new C0110b());
            }
        }

        @Override // defpackage.ci2
        public void I(int i, String str) {
            k61.e(str, "value");
            g();
            w(3, i);
            this.q[i] = 3;
            this.t[i] = str;
        }

        @Override // defpackage.ci2
        public String Q(int i) {
            g();
            Cursor B = B();
            A(B, i);
            String string = B.getString(i);
            k61.d(string, "getString(...)");
            return string;
        }

        @Override // defpackage.ci2
        public void a(int i, long j) {
            g();
            w(1, i);
            this.q[i] = 1;
            this.r[i] = j;
        }

        @Override // defpackage.ci2, java.lang.AutoCloseable
        public void close() {
            if (!isClosed()) {
                v();
                reset();
            }
            e(true);
        }

        @Override // defpackage.ci2
        public void d(int i, byte[] bArr) {
            k61.e(bArr, "value");
            g();
            w(4, i);
            this.q[i] = 4;
            this.u[i] = bArr;
        }

        @Override // defpackage.ci2
        public void f(int i) {
            g();
            w(5, i);
            this.q[i] = 5;
        }

        @Override // defpackage.ci2
        public byte[] getBlob(int i) {
            g();
            Cursor B = B();
            A(B, i);
            byte[] blob = B.getBlob(i);
            k61.d(blob, "getBlob(...)");
            return blob;
        }

        @Override // defpackage.ci2
        public int getColumnCount() {
            g();
            x();
            Cursor cursor = this.v;
            if (cursor != null) {
                return cursor.getColumnCount();
            }
            return 0;
        }

        @Override // defpackage.ci2
        public String getColumnName(int i) {
            g();
            x();
            Cursor cursor = this.v;
            if (cursor == null) {
                throw new IllegalStateException("Required value was null.");
            }
            A(cursor, i);
            String columnName = cursor.getColumnName(i);
            k61.d(columnName, "getColumnName(...)");
            return columnName;
        }

        @Override // defpackage.ci2
        public long getLong(int i) {
            g();
            Cursor B = B();
            A(B, i);
            return B.getLong(i);
        }

        @Override // defpackage.ci2
        public boolean isNull(int i) {
            g();
            Cursor B = B();
            A(B, i);
            return B.isNull(i);
        }

        @Override // defpackage.ci2
        public boolean k0() {
            g();
            x();
            Cursor cursor = this.v;
            if (cursor != null) {
                return cursor.moveToNext();
            }
            throw new IllegalStateException("Required value was null.");
        }

        @Override // defpackage.ci2
        public void reset() {
            g();
            Cursor cursor = this.v;
            if (cursor != null) {
                cursor.close();
            }
            this.v = null;
        }

        public void v() {
            g();
            this.q = new int[0];
            this.r = new long[0];
            this.s = new double[0];
            this.t = new String[0];
            this.u = new byte[0][];
        }
    }

    public /* synthetic */ lw2(fw2 fw2Var, String str, qc0 qc0Var) {
        this(fw2Var, str);
    }

    @Override // defpackage.ci2
    public /* synthetic */ boolean F(int i) {
        return bi2.a(this, i);
    }

    protected final fw2 b() {
        return this.m;
    }

    protected final String c() {
        return this.n;
    }

    protected final void e(boolean z) {
        this.o = z;
    }

    protected final void g() {
        if (this.o) {
            ug2.b(21, "statement is closed");
            throw new r91();
        }
    }

    protected final boolean isClosed() {
        return this.o;
    }

    private lw2(fw2 fw2Var, String str) {
        this.m = fw2Var;
        this.n = str;
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class c extends lw2 {
        private final mw2 q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(fw2 fw2Var, String str) {
            super(fw2Var, str, null);
            k61.e(fw2Var, "db");
            k61.e(str, "sql");
            this.q = fw2Var.z(str);
        }

        @Override // defpackage.ci2
        public void I(int i, String str) {
            k61.e(str, "value");
            g();
            this.q.s(i, str);
        }

        @Override // defpackage.ci2
        public String Q(int i) {
            g();
            ug2.b(21, "no row");
            throw new r91();
        }

        @Override // defpackage.ci2
        public void a(int i, long j) {
            g();
            this.q.a(i, j);
        }

        @Override // defpackage.ci2, java.lang.AutoCloseable
        public void close() {
            this.q.close();
            e(true);
        }

        @Override // defpackage.ci2
        public void d(int i, byte[] bArr) {
            k61.e(bArr, "value");
            g();
            this.q.d(i, bArr);
        }

        @Override // defpackage.ci2
        public void f(int i) {
            g();
            this.q.f(i);
        }

        @Override // defpackage.ci2
        public byte[] getBlob(int i) {
            g();
            ug2.b(21, "no row");
            throw new r91();
        }

        @Override // defpackage.ci2
        public int getColumnCount() {
            g();
            return 0;
        }

        @Override // defpackage.ci2
        public String getColumnName(int i) {
            g();
            ug2.b(21, "no row");
            throw new r91();
        }

        @Override // defpackage.ci2
        public long getLong(int i) {
            g();
            ug2.b(21, "no row");
            throw new r91();
        }

        @Override // defpackage.ci2
        public boolean isNull(int i) {
            g();
            ug2.b(21, "no row");
            throw new r91();
        }

        @Override // defpackage.ci2
        public boolean k0() {
            g();
            this.q.h();
            return false;
        }

        @Override // defpackage.ci2
        public void reset() {
        }
    }
}
