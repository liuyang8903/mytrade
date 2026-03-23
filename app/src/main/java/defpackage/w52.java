package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class w52 implements kk2, jk2 {
    public static final a u = new a(null);
    public static final TreeMap v = new TreeMap();
    private final int m;
    private volatile String n;
    public final long[] o;
    public final double[] p;
    public final String[] q;
    public final byte[][] r;
    private final int[] s;
    private int t;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        public final w52 a(String str, int i) {
            v11.e(str, "query");
            TreeMap treeMap = w52.v;
            synchronized (treeMap) {
                Map.Entry ceilingEntry = treeMap.ceilingEntry(Integer.valueOf(i));
                if (ceilingEntry == null) {
                    qu2 qu2Var = qu2.a;
                    w52 w52Var = new w52(i, null);
                    w52Var.e(str, i);
                    return w52Var;
                }
                treeMap.remove(ceilingEntry.getKey());
                w52 w52Var2 = (w52) ceilingEntry.getValue();
                w52Var2.e(str, i);
                v11.d(w52Var2, "sqliteQuery");
                return w52Var2;
            }
        }

        public final void b() {
            TreeMap treeMap = w52.v;
            if (treeMap.size() <= 15) {
                return;
            }
            int size = treeMap.size() - 10;
            Iterator it = treeMap.descendingKeySet().iterator();
            v11.d(it, "queryPool.descendingKeySet().iterator()");
            while (true) {
                int i = size - 1;
                if (size <= 0) {
                    return;
                }
                it.next();
                it.remove();
                size = i;
            }
        }

        private a() {
        }
    }

    public /* synthetic */ w52(int i, sa0 sa0Var) {
        this(i);
    }

    public static final w52 c(String str, int i) {
        return u.a(str, i);
    }

    @Override // defpackage.jk2
    public void A(int i, long j) {
        this.s[i] = 2;
        this.o[i] = j;
    }

    @Override // defpackage.jk2
    public void G(int i, byte[] bArr) {
        v11.e(bArr, "value");
        this.s[i] = 5;
        this.r[i] = bArr;
    }

    @Override // defpackage.jk2
    public void O(int i) {
        this.s[i] = 1;
    }

    @Override // defpackage.kk2
    public String a() {
        String str = this.n;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.");
    }

    @Override // defpackage.kk2
    public void b(jk2 jk2Var) {
        v11.e(jk2Var, "statement");
        int d = d();
        if (1 > d) {
            return;
        }
        int i = 1;
        while (true) {
            int i2 = this.s[i];
            if (i2 == 1) {
                jk2Var.O(i);
            } else if (i2 == 2) {
                jk2Var.A(i, this.o[i]);
            } else if (i2 == 3) {
                jk2Var.w(i, this.p[i]);
            } else if (i2 == 4) {
                String str = this.q[i];
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                jk2Var.p(i, str);
            } else if (i2 == 5) {
                byte[] bArr = this.r[i];
                if (bArr == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                jk2Var.G(i, bArr);
            }
            if (i == d) {
                return;
            } else {
                i++;
            }
        }
    }

    public int d() {
        return this.t;
    }

    public final void e(String str, int i) {
        v11.e(str, "query");
        this.n = str;
        this.t = i;
    }

    public final void g() {
        TreeMap treeMap = v;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.m), this);
            u.b();
            qu2 qu2Var = qu2.a;
        }
    }

    @Override // defpackage.jk2
    public void p(int i, String str) {
        v11.e(str, "value");
        this.s[i] = 4;
        this.q[i] = str;
    }

    @Override // defpackage.jk2
    public void w(int i, double d) {
        this.s[i] = 3;
        this.p[i] = d;
    }

    private w52(int i) {
        this.m = i;
        int i2 = i + 1;
        this.s = new int[i2];
        this.o = new long[i2];
        this.p = new double[i2];
        this.q = new String[i2];
        this.r = new byte[i2][];
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
