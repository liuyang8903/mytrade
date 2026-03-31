package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class cs2 implements Cloneable {
    public /* synthetic */ boolean m;
    public /* synthetic */ int[] n;
    public /* synthetic */ Object[] o;
    public /* synthetic */ int p;

    public cs2() {
        this(0, 1, null);
    }

    public void a(int i, Object obj) {
        int i2 = this.p;
        if (i2 != 0 && i <= this.n[i2 - 1]) {
            p(i, obj);
            return;
        }
        if (this.m && i2 >= this.n.length) {
            ds2.e(this);
        }
        int i3 = this.p;
        if (i3 >= this.n.length) {
            int e = t70.e(i3 + 1);
            int[] copyOf = Arrays.copyOf(this.n, e);
            k61.d(copyOf, "copyOf(this, newSize)");
            this.n = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.o, e);
            k61.d(copyOf2, "copyOf(this, newSize)");
            this.o = copyOf2;
        }
        this.n[i3] = i;
        this.o[i3] = obj;
        this.p = i3 + 1;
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
    public cs2 clone() {
        Object clone = super.clone();
        k61.c(clone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        cs2 cs2Var = (cs2) clone;
        cs2Var.n = (int[]) this.n.clone();
        cs2Var.o = (Object[]) this.o.clone();
        return cs2Var;
    }

    public Object g(int i) {
        return ds2.c(this, i);
    }

    public Object h(int i, Object obj) {
        return ds2.d(this, i, obj);
    }

    public final boolean i() {
        return n();
    }

    public int k(int i) {
        if (this.m) {
            ds2.e(this);
        }
        return t70.a(this.n, this.p, i);
    }

    public int m(Object obj) {
        if (this.m) {
            ds2.e(this);
        }
        int i = this.p;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.o[i2] == obj) {
                return i2;
            }
        }
        return -1;
    }

    public boolean n() {
        return s() == 0;
    }

    public int o(int i) {
        if (this.m) {
            ds2.e(this);
        }
        return this.n[i];
    }

    public void p(int i, Object obj) {
        Object obj2;
        int a = t70.a(this.n, this.p, i);
        if (a >= 0) {
            this.o[a] = obj;
            return;
        }
        int i2 = ~a;
        if (i2 < this.p) {
            Object obj3 = this.o[i2];
            obj2 = ds2.a;
            if (obj3 == obj2) {
                this.n[i2] = i;
                this.o[i2] = obj;
                return;
            }
        }
        if (this.m && this.p >= this.n.length) {
            ds2.e(this);
            i2 = ~t70.a(this.n, this.p, i);
        }
        int i3 = this.p;
        if (i3 >= this.n.length) {
            int e = t70.e(i3 + 1);
            int[] copyOf = Arrays.copyOf(this.n, e);
            k61.d(copyOf, "copyOf(this, newSize)");
            this.n = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.o, e);
            k61.d(copyOf2, "copyOf(this, newSize)");
            this.o = copyOf2;
        }
        int i4 = this.p;
        if (i4 - i2 != 0) {
            int[] iArr = this.n;
            int i5 = i2 + 1;
            f8.h(iArr, iArr, i5, i2, i4);
            Object[] objArr = this.o;
            f8.j(objArr, objArr, i5, i2, this.p);
        }
        this.n[i2] = i;
        this.o[i2] = obj;
        this.p++;
    }

    public void q(int i) {
        Object obj;
        Object obj2;
        Object obj3 = this.o[i];
        obj = ds2.a;
        if (obj3 != obj) {
            Object[] objArr = this.o;
            obj2 = ds2.a;
            objArr[i] = obj2;
            this.m = true;
        }
    }

    public Object r(int i, Object obj) {
        int k = k(i);
        if (k < 0) {
            return null;
        }
        Object[] objArr = this.o;
        Object obj2 = objArr[k];
        objArr[k] = obj;
        return obj2;
    }

    public int s() {
        if (this.m) {
            ds2.e(this);
        }
        return this.p;
    }

    public Object t(int i) {
        if (this.m) {
            ds2.e(this);
        }
        return this.o[i];
    }

    public String toString() {
        if (s() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.p * 28);
        sb.append('{');
        int i = this.p;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(o(i2));
            sb.append('=');
            Object t = t(i2);
            if (t != this) {
                sb.append(t);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        k61.d(sb2, "buffer.toString()");
        return sb2;
    }

    public cs2(int i) {
        if (i == 0) {
            this.n = t70.a;
            this.o = t70.c;
        } else {
            int e = t70.e(i);
            this.n = new int[e];
            this.o = new Object[e];
        }
    }

    public /* synthetic */ cs2(int i, int i2, qc0 qc0Var) {
        this((i2 & 1) != 0 ? 10 : i);
    }
}
