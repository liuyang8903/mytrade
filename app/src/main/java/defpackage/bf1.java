package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class bf1 {
    private int a;
    private final cf1 b;
    private final qd1 c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;

    public bf1(int i) {
        this.a = i;
        if (i <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.b = new cf1(0, 0.75f);
        this.c = new qd1();
    }

    private final int f(Object obj, Object obj2) {
        int g = g(obj, obj2);
        if (g >= 0) {
            return g;
        }
        throw new IllegalStateException(("Negative size: " + obj + '=' + obj2).toString());
    }

    protected Object a(Object obj) {
        k61.e(obj, "key");
        return null;
    }

    protected void b(boolean z, Object obj, Object obj2, Object obj3) {
        k61.e(obj, "key");
        k61.e(obj2, "oldValue");
    }

    public final Object c(Object obj) {
        Object d;
        k61.e(obj, "key");
        synchronized (this.c) {
            Object a = this.b.a(obj);
            if (a != null) {
                this.h++;
                return a;
            }
            this.i++;
            Object a2 = a(obj);
            if (a2 == null) {
                return null;
            }
            synchronized (this.c) {
                try {
                    this.f++;
                    d = this.b.d(obj, a2);
                    if (d != null) {
                        this.b.d(obj, d);
                    } else {
                        this.d += f(obj, a2);
                        b83 b83Var = b83.a;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (d != null) {
                b(false, obj, a2, d);
                return d;
            }
            i(this.a);
            return a2;
        }
    }

    public final Object d(Object obj, Object obj2) {
        Object d;
        k61.e(obj, "key");
        k61.e(obj2, "value");
        synchronized (this.c) {
            try {
                this.e++;
                this.d += f(obj, obj2);
                d = this.b.d(obj, obj2);
                if (d != null) {
                    this.d -= f(obj, d);
                }
                b83 b83Var = b83.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (d != null) {
            b(false, obj, d, obj2);
        }
        i(this.a);
        return d;
    }

    public final Object e(Object obj) {
        Object e;
        k61.e(obj, "key");
        synchronized (this.c) {
            try {
                e = this.b.e(obj);
                if (e != null) {
                    this.d -= f(obj, e);
                }
                b83 b83Var = b83.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (e != null) {
            b(false, obj, e, null);
        }
        return e;
    }

    protected int g(Object obj, Object obj2) {
        k61.e(obj, "key");
        k61.e(obj2, "value");
        return 1;
    }

    public final Map h() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        synchronized (this.c) {
            try {
                for (Map.Entry entry : this.b.b()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
                b83 b83Var = b83.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x005e, code lost:
    
        throw new java.lang.IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void i(int r6) {
        /*
            r5 = this;
        L0:
            qd1 r0 = r5.c
            monitor-enter(r0)
            int r1 = r5.d     // Catch: java.lang.Throwable -> L14
            if (r1 < 0) goto L57
            cf1 r1 = r5.b     // Catch: java.lang.Throwable -> L14
            boolean r1 = r1.c()     // Catch: java.lang.Throwable -> L14
            if (r1 == 0) goto L16
            int r1 = r5.d     // Catch: java.lang.Throwable -> L14
            if (r1 != 0) goto L57
            goto L16
        L14:
            r6 = move-exception
            goto L5f
        L16:
            int r1 = r5.d     // Catch: java.lang.Throwable -> L14
            if (r1 <= r6) goto L55
            cf1 r1 = r5.b     // Catch: java.lang.Throwable -> L14
            boolean r1 = r1.c()     // Catch: java.lang.Throwable -> L14
            if (r1 == 0) goto L23
            goto L55
        L23:
            cf1 r1 = r5.b     // Catch: java.lang.Throwable -> L14
            java.util.Set r1 = r1.b()     // Catch: java.lang.Throwable -> L14
            java.lang.Object r1 = defpackage.j20.U(r1)     // Catch: java.lang.Throwable -> L14
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch: java.lang.Throwable -> L14
            if (r1 != 0) goto L33
            monitor-exit(r0)
            return
        L33:
            java.lang.Object r2 = r1.getKey()     // Catch: java.lang.Throwable -> L14
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> L14
            cf1 r3 = r5.b     // Catch: java.lang.Throwable -> L14
            r3.e(r2)     // Catch: java.lang.Throwable -> L14
            int r3 = r5.d     // Catch: java.lang.Throwable -> L14
            int r4 = r5.f(r2, r1)     // Catch: java.lang.Throwable -> L14
            int r3 = r3 - r4
            r5.d = r3     // Catch: java.lang.Throwable -> L14
            int r3 = r5.g     // Catch: java.lang.Throwable -> L14
            r4 = 1
            int r3 = r3 + r4
            r5.g = r3     // Catch: java.lang.Throwable -> L14
            monitor-exit(r0)
            r0 = 0
            r5.b(r4, r2, r1, r0)
            goto L0
        L55:
            monitor-exit(r0)
            return
        L57:
            java.lang.String r6 = "LruCache.sizeOf() is reporting inconsistent results!"
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L14
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L14
            throw r1     // Catch: java.lang.Throwable -> L14
        L5f:
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf1.i(int):void");
    }

    public String toString() {
        String str;
        synchronized (this.c) {
            try {
                int i = this.h;
                int i2 = this.i + i;
                str = "LruCache[maxSize=" + this.a + ",hits=" + this.h + ",misses=" + this.i + ",hitRate=" + (i2 != 0 ? (i * 100) / i2 : 0) + "%]";
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
