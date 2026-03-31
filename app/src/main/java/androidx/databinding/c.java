package androidx.databinding;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class c implements Cloneable {
    private List m = new ArrayList();
    private long n = 0;
    private long[] o;
    private int p;
    private final a q;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static abstract class a {
        public abstract void a(Object obj, Object obj2, int i, Object obj3);
    }

    public c(a aVar) {
        this.q = aVar;
    }

    private boolean f(int i) {
        int i2;
        if (i < 64) {
            return ((1 << i) & this.n) != 0;
        }
        long[] jArr = this.o;
        if (jArr != null && (i2 = (i / 64) - 1) < jArr.length) {
            return ((1 << (i % 64)) & jArr[i2]) != 0;
        }
        return false;
    }

    private void h(Object obj, int i, Object obj2, int i2, int i3, long j) {
        long j2 = 1;
        while (i2 < i3) {
            if ((j & j2) == 0) {
                this.q.a(this.m.get(i2), obj, i, obj2);
            }
            j2 <<= 1;
            i2++;
        }
    }

    private void i(Object obj, int i, Object obj2) {
        h(obj, i, obj2, 0, Math.min(64, this.m.size()), this.n);
    }

    private void k(Object obj, int i, Object obj2) {
        int size = this.m.size();
        int length = this.o == null ? -1 : r0.length - 1;
        m(obj, i, obj2, length);
        h(obj, i, obj2, (length + 2) * 64, size, 0L);
    }

    private void m(Object obj, int i, Object obj2, int i2) {
        if (i2 < 0) {
            i(obj, i, obj2);
            return;
        }
        long j = this.o[i2];
        int i3 = (i2 + 1) * 64;
        int min = Math.min(this.m.size(), i3 + 64);
        m(obj, i, obj2, i2 - 1);
        h(obj, i, obj2, i3, min, j);
    }

    private void o(int i, long j) {
        long j2 = Long.MIN_VALUE;
        for (int i2 = i + 63; i2 >= i; i2--) {
            if ((j & j2) != 0) {
                this.m.remove(i2);
            }
            j2 >>>= 1;
        }
    }

    private void p(int i) {
        if (i < 64) {
            this.n = (1 << i) | this.n;
            return;
        }
        int i2 = (i / 64) - 1;
        long[] jArr = this.o;
        if (jArr == null) {
            this.o = new long[this.m.size() / 64];
        } else if (jArr.length <= i2) {
            long[] jArr2 = new long[this.m.size() / 64];
            long[] jArr3 = this.o;
            System.arraycopy(jArr3, 0, jArr2, 0, jArr3.length);
            this.o = jArr2;
        }
        long j = 1 << (i % 64);
        long[] jArr4 = this.o;
        jArr4[i2] = j | jArr4[i2];
    }

    public synchronized void a(Object obj) {
        try {
            if (obj == null) {
                throw new IllegalArgumentException("callback cannot be null");
            }
            int lastIndexOf = this.m.lastIndexOf(obj);
            if (lastIndexOf >= 0) {
                if (f(lastIndexOf)) {
                }
            }
            this.m.add(obj);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public synchronized c clone() {
        c cVar;
        CloneNotSupportedException e;
        try {
            cVar = (c) super.clone();
            try {
                cVar.n = 0L;
                cVar.o = null;
                cVar.p = 0;
                cVar.m = new ArrayList();
                int size = this.m.size();
                for (int i = 0; i < size; i++) {
                    if (!f(i)) {
                        cVar.m.add(this.m.get(i));
                    }
                }
            } catch (CloneNotSupportedException e2) {
                e = e2;
                e.printStackTrace();
                return cVar;
            }
        } catch (CloneNotSupportedException e3) {
            cVar = null;
            e = e3;
        }
        return cVar;
    }

    public synchronized void g(Object obj, int i, Object obj2) {
        try {
            this.p++;
            k(obj, i, obj2);
            int i2 = this.p - 1;
            this.p = i2;
            if (i2 == 0) {
                long[] jArr = this.o;
                if (jArr != null) {
                    for (int length = jArr.length - 1; length >= 0; length--) {
                        long j = this.o[length];
                        if (j != 0) {
                            o((length + 1) * 64, j);
                            this.o[length] = 0;
                        }
                    }
                }
                long j2 = this.n;
                if (j2 != 0) {
                    o(0, j2);
                    this.n = 0L;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void n(Object obj) {
        try {
            if (this.p == 0) {
                this.m.remove(obj);
            } else {
                int lastIndexOf = this.m.lastIndexOf(obj);
                if (lastIndexOf >= 0) {
                    p(lastIndexOf);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
