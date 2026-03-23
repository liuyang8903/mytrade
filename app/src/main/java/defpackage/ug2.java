package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ug2 implements Cloneable {
    public /* synthetic */ boolean m;
    public /* synthetic */ int[] n;
    public /* synthetic */ Object[] o;
    public /* synthetic */ int p;

    public ug2() {
        this(0, 1, null);
    }

    public void b(int i, Object obj) {
        int i2 = this.p;
        if (i2 != 0 && i <= this.n[i2 - 1]) {
            o(i, obj);
            return;
        }
        if (this.m && i2 >= this.n.length) {
            vg2.e(this);
        }
        int i3 = this.p;
        if (i3 >= this.n.length) {
            int e = m60.e(i3 + 1);
            int[] copyOf = Arrays.copyOf(this.n, e);
            v11.d(copyOf, "copyOf(this, newSize)");
            this.n = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.o, e);
            v11.d(copyOf2, "copyOf(this, newSize)");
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
    public ug2 clone() {
        Object clone = super.clone();
        v11.c(clone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        ug2 ug2Var = (ug2) clone;
        ug2Var.n = (int[]) this.n.clone();
        ug2Var.o = (Object[]) this.o.clone();
        return ug2Var;
    }

    public Object g(int i) {
        return vg2.c(this, i);
    }

    public Object h(int i, Object obj) {
        return vg2.d(this, i, obj);
    }

    public final boolean j() {
        return m();
    }

    public int k(int i) {
        if (this.m) {
            vg2.e(this);
        }
        return m60.a(this.n, this.p, i);
    }

    public int l(Object obj) {
        if (this.m) {
            vg2.e(this);
        }
        int i = this.p;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.o[i2] == obj) {
                return i2;
            }
        }
        return -1;
    }

    public boolean m() {
        return r() == 0;
    }

    public int n(int i) {
        if (this.m) {
            vg2.e(this);
        }
        return this.n[i];
    }

    public void o(int i, Object obj) {
        Object obj2;
        int a = m60.a(this.n, this.p, i);
        if (a >= 0) {
            this.o[a] = obj;
            return;
        }
        int i2 = ~a;
        if (i2 < this.p) {
            Object obj3 = this.o[i2];
            obj2 = vg2.a;
            if (obj3 == obj2) {
                this.n[i2] = i;
                this.o[i2] = obj;
                return;
            }
        }
        if (this.m && this.p >= this.n.length) {
            vg2.e(this);
            i2 = ~m60.a(this.n, this.p, i);
        }
        int i3 = this.p;
        if (i3 >= this.n.length) {
            int e = m60.e(i3 + 1);
            int[] copyOf = Arrays.copyOf(this.n, e);
            v11.d(copyOf, "copyOf(this, newSize)");
            this.n = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.o, e);
            v11.d(copyOf2, "copyOf(this, newSize)");
            this.o = copyOf2;
        }
        int i4 = this.p;
        if (i4 - i2 != 0) {
            int[] iArr = this.n;
            int i5 = i2 + 1;
            i8.f(iArr, iArr, i5, i2, i4);
            Object[] objArr = this.o;
            i8.h(objArr, objArr, i5, i2, this.p);
        }
        this.n[i2] = i;
        this.o[i2] = obj;
        this.p++;
    }

    public void p(int i) {
        Object obj;
        Object obj2;
        Object obj3 = this.o[i];
        obj = vg2.a;
        if (obj3 != obj) {
            Object[] objArr = this.o;
            obj2 = vg2.a;
            objArr[i] = obj2;
            this.m = true;
        }
    }

    public Object q(int i, Object obj) {
        int k = k(i);
        if (k < 0) {
            return null;
        }
        Object[] objArr = this.o;
        Object obj2 = objArr[k];
        objArr[k] = obj;
        return obj2;
    }

    public int r() {
        if (this.m) {
            vg2.e(this);
        }
        return this.p;
    }

    public Object s(int i) {
        if (this.m) {
            vg2.e(this);
        }
        return this.o[i];
    }

    public String toString() {
        if (r() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.p * 28);
        sb.append('{');
        int i = this.p;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(n(i2));
            sb.append('=');
            Object s = s(i2);
            if (s != this) {
                sb.append(s);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        v11.d(sb2, "buffer.toString()");
        return sb2;
    }

    public ug2(int i) {
        if (i == 0) {
            this.n = m60.a;
            this.o = m60.c;
        } else {
            int e = m60.e(i);
            this.n = new int[e];
            this.o = new Object[e];
        }
    }

    public /* synthetic */ ug2(int i, int i2, sa0 sa0Var) {
        this((i2 & 1) != 0 ? 10 : i);
    }
}
