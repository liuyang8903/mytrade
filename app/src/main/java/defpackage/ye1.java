package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ye1 implements Cloneable {
    public /* synthetic */ boolean m;
    public /* synthetic */ long[] n;
    public /* synthetic */ Object[] o;
    public /* synthetic */ int p;

    public ye1() {
        this(0, 1, null);
    }

    public void a(long j, Object obj) {
        Object obj2;
        int i = this.p;
        if (i != 0 && j <= this.n[i - 1]) {
            m(j, obj);
            return;
        }
        if (this.m) {
            long[] jArr = this.n;
            if (i >= jArr.length) {
                Object[] objArr = this.o;
                int i2 = 0;
                for (int i3 = 0; i3 < i; i3++) {
                    Object obj3 = objArr[i3];
                    obj2 = ze1.a;
                    if (obj3 != obj2) {
                        if (i3 != i2) {
                            jArr[i2] = jArr[i3];
                            objArr[i2] = obj3;
                            objArr[i3] = null;
                        }
                        i2++;
                    }
                }
                this.m = false;
                this.p = i2;
            }
        }
        int i4 = this.p;
        if (i4 >= this.n.length) {
            int f = t70.f(i4 + 1);
            long[] copyOf = Arrays.copyOf(this.n, f);
            k61.d(copyOf, "copyOf(this, newSize)");
            this.n = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.o, f);
            k61.d(copyOf2, "copyOf(this, newSize)");
            this.o = copyOf2;
        }
        this.n[i4] = j;
        this.o[i4] = obj;
        this.p = i4 + 1;
    }

    public void d() {
        int i = this.p;
        Object[] objArr = this.o;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.p = 0;
        this.m = false;
    }

    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public ye1 clone() {
        Object clone = super.clone();
        k61.c(clone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        ye1 ye1Var = (ye1) clone;
        ye1Var.n = (long[]) this.n.clone();
        ye1Var.o = (Object[]) this.o.clone();
        return ye1Var;
    }

    public Object g(long j) {
        Object obj;
        int b = t70.b(this.n, this.p, j);
        if (b < 0) {
            return null;
        }
        Object obj2 = this.o[b];
        obj = ze1.a;
        if (obj2 == obj) {
            return null;
        }
        return this.o[b];
    }

    public Object h(long j, Object obj) {
        Object obj2;
        int b = t70.b(this.n, this.p, j);
        if (b >= 0) {
            Object obj3 = this.o[b];
            obj2 = ze1.a;
            if (obj3 != obj2) {
                return this.o[b];
            }
        }
        return obj;
    }

    public int i(long j) {
        Object obj;
        if (this.m) {
            int i = this.p;
            long[] jArr = this.n;
            Object[] objArr = this.o;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj2 = objArr[i3];
                obj = ze1.a;
                if (obj2 != obj) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj2;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.m = false;
            this.p = i2;
        }
        return t70.b(this.n, this.p, j);
    }

    public long k(int i) {
        int i2;
        Object obj;
        if (i < 0 || i >= (i2 = this.p)) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i).toString());
        }
        if (this.m) {
            long[] jArr = this.n;
            Object[] objArr = this.o;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj2 = objArr[i4];
                obj = ze1.a;
                if (obj2 != obj) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj2;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.m = false;
            this.p = i3;
        }
        return this.n[i];
    }

    public void m(long j, Object obj) {
        Object obj2;
        Object obj3;
        int b = t70.b(this.n, this.p, j);
        if (b >= 0) {
            this.o[b] = obj;
            return;
        }
        int i = ~b;
        if (i < this.p) {
            Object obj4 = this.o[i];
            obj3 = ze1.a;
            if (obj4 == obj3) {
                this.n[i] = j;
                this.o[i] = obj;
                return;
            }
        }
        if (this.m) {
            int i2 = this.p;
            long[] jArr = this.n;
            if (i2 >= jArr.length) {
                Object[] objArr = this.o;
                int i3 = 0;
                for (int i4 = 0; i4 < i2; i4++) {
                    Object obj5 = objArr[i4];
                    obj2 = ze1.a;
                    if (obj5 != obj2) {
                        if (i4 != i3) {
                            jArr[i3] = jArr[i4];
                            objArr[i3] = obj5;
                            objArr[i4] = null;
                        }
                        i3++;
                    }
                }
                this.m = false;
                this.p = i3;
                i = ~t70.b(this.n, i3, j);
            }
        }
        int i5 = this.p;
        if (i5 >= this.n.length) {
            int f = t70.f(i5 + 1);
            long[] copyOf = Arrays.copyOf(this.n, f);
            k61.d(copyOf, "copyOf(this, newSize)");
            this.n = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.o, f);
            k61.d(copyOf2, "copyOf(this, newSize)");
            this.o = copyOf2;
        }
        int i6 = this.p;
        if (i6 - i != 0) {
            long[] jArr2 = this.n;
            int i7 = i + 1;
            f8.i(jArr2, jArr2, i7, i, i6);
            Object[] objArr2 = this.o;
            f8.j(objArr2, objArr2, i7, i, this.p);
        }
        this.n[i] = j;
        this.o[i] = obj;
        this.p++;
    }

    public void n(long j) {
        Object obj;
        Object obj2;
        int b = t70.b(this.n, this.p, j);
        if (b >= 0) {
            Object obj3 = this.o[b];
            obj = ze1.a;
            if (obj3 != obj) {
                Object[] objArr = this.o;
                obj2 = ze1.a;
                objArr[b] = obj2;
                this.m = true;
            }
        }
    }

    public void o(int i) {
        Object obj;
        Object obj2;
        Object obj3 = this.o[i];
        obj = ze1.a;
        if (obj3 != obj) {
            Object[] objArr = this.o;
            obj2 = ze1.a;
            objArr[i] = obj2;
            this.m = true;
        }
    }

    public int p() {
        Object obj;
        if (this.m) {
            int i = this.p;
            long[] jArr = this.n;
            Object[] objArr = this.o;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj2 = objArr[i3];
                obj = ze1.a;
                if (obj2 != obj) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj2;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.m = false;
            this.p = i2;
        }
        return this.p;
    }

    public Object q(int i) {
        int i2;
        Object obj;
        if (i < 0 || i >= (i2 = this.p)) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i).toString());
        }
        if (this.m) {
            long[] jArr = this.n;
            Object[] objArr = this.o;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj2 = objArr[i4];
                obj = ze1.a;
                if (obj2 != obj) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj2;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.m = false;
            this.p = i3;
        }
        return this.o[i];
    }

    public String toString() {
        if (p() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.p * 28);
        sb.append('{');
        int i = this.p;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(k(i2));
            sb.append('=');
            Object q = q(i2);
            if (q != sb) {
                sb.append(q);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        k61.d(sb2, "StringBuilder(capacity).…builderAction).toString()");
        return sb2;
    }

    public ye1(int i) {
        if (i == 0) {
            this.n = t70.b;
            this.o = t70.c;
        } else {
            int f = t70.f(i);
            this.n = new long[f];
            this.o = new Object[f];
        }
    }

    public /* synthetic */ ye1(int i, int i2, qc0 qc0Var) {
        this((i2 & 1) != 0 ? 10 : i);
    }
}
