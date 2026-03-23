package defpackage;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class uf2 {
    private int[] m;
    private Object[] n;
    private int o;

    public uf2() {
        this(0, 1, null);
    }

    private final int e(Object obj, int i) {
        int i2 = this.o;
        if (i2 == 0) {
            return -1;
        }
        int a = m60.a(this.m, i2, i);
        if (a < 0 || v11.a(obj, this.n[a << 1])) {
            return a;
        }
        int i3 = a + 1;
        while (i3 < i2 && this.m[i3] == i) {
            if (v11.a(obj, this.n[i3 << 1])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = a - 1; i4 >= 0 && this.m[i4] == i; i4--) {
            if (v11.a(obj, this.n[i4 << 1])) {
                return i4;
            }
        }
        return ~i3;
    }

    private final int h() {
        int i = this.o;
        if (i == 0) {
            return -1;
        }
        int a = m60.a(this.m, i, 0);
        if (a < 0 || this.n[a << 1] == null) {
            return a;
        }
        int i2 = a + 1;
        while (i2 < i && this.m[i2] == 0) {
            if (this.n[i2 << 1] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = a - 1; i3 >= 0 && this.m[i3] == 0; i3--) {
            if (this.n[i3 << 1] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    public final int a(Object obj) {
        int i = this.o * 2;
        Object[] objArr = this.n;
        if (obj == null) {
            for (int i2 = 1; i2 < i; i2 += 2) {
                if (objArr[i2] == null) {
                    return i2 >> 1;
                }
            }
            return -1;
        }
        for (int i3 = 1; i3 < i; i3 += 2) {
            if (v11.a(obj, objArr[i3])) {
                return i3 >> 1;
            }
        }
        return -1;
    }

    public void c(int i) {
        int i2 = this.o;
        int[] iArr = this.m;
        if (iArr.length < i) {
            int[] copyOf = Arrays.copyOf(iArr, i);
            v11.d(copyOf, "copyOf(this, newSize)");
            this.m = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.n, i * 2);
            v11.d(copyOf2, "copyOf(this, newSize)");
            this.n = copyOf2;
        }
        if (this.o != i2) {
            throw new ConcurrentModificationException();
        }
    }

    public void clear() {
        if (this.o > 0) {
            this.m = m60.a;
            this.n = m60.c;
            this.o = 0;
        }
        if (this.o > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return g(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return a(obj) >= 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof uf2) {
                if (size() != ((uf2) obj).size()) {
                    return false;
                }
                uf2 uf2Var = (uf2) obj;
                int i = this.o;
                for (int i2 = 0; i2 < i; i2++) {
                    Object i3 = i(i2);
                    Object m = m(i2);
                    Object obj2 = uf2Var.get(i3);
                    if (m == null) {
                        if (obj2 != null || !uf2Var.containsKey(i3)) {
                            return false;
                        }
                    } else if (!v11.a(m, obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || size() != ((Map) obj).size()) {
                return false;
            }
            int i4 = this.o;
            for (int i5 = 0; i5 < i4; i5++) {
                Object i6 = i(i5);
                Object m2 = m(i5);
                Object obj3 = ((Map) obj).get(i6);
                if (m2 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(i6)) {
                        return false;
                    }
                } else if (!v11.a(m2, obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public int g(Object obj) {
        return obj == null ? h() : e(obj, obj.hashCode());
    }

    public Object get(Object obj) {
        int g = g(obj);
        if (g >= 0) {
            return this.n[(g << 1) + 1];
        }
        return null;
    }

    public Object getOrDefault(Object obj, Object obj2) {
        int g = g(obj);
        return g >= 0 ? this.n[(g << 1) + 1] : obj2;
    }

    public int hashCode() {
        int[] iArr = this.m;
        Object[] objArr = this.n;
        int i = this.o;
        int i2 = 1;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            Object obj = objArr[i2];
            i4 += (obj != null ? obj.hashCode() : 0) ^ iArr[i3];
            i3++;
            i2 += 2;
        }
        return i4;
    }

    public Object i(int i) {
        if (i >= 0 && i < this.o) {
            return this.n[i << 1];
        }
        throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i).toString());
    }

    public boolean isEmpty() {
        return this.o <= 0;
    }

    public void j(uf2 uf2Var) {
        v11.e(uf2Var, "map");
        int i = uf2Var.o;
        c(this.o + i);
        if (this.o != 0) {
            for (int i2 = 0; i2 < i; i2++) {
                put(uf2Var.i(i2), uf2Var.m(i2));
            }
        } else if (i > 0) {
            i8.f(uf2Var.m, this.m, 0, 0, i);
            i8.h(uf2Var.n, this.n, 0, 0, i << 1);
            this.o = i;
        }
    }

    public Object k(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.o)) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i).toString());
        }
        Object[] objArr = this.n;
        int i3 = i << 1;
        Object obj = objArr[i3 + 1];
        if (i2 <= 1) {
            clear();
            return obj;
        }
        int i4 = i2 - 1;
        int[] iArr = this.m;
        if (iArr.length <= 8 || i2 >= iArr.length / 3) {
            if (i < i4) {
                int i5 = i + 1;
                i8.f(iArr, iArr, i, i5, i2);
                Object[] objArr2 = this.n;
                i8.h(objArr2, objArr2, i3, i5 << 1, i2 << 1);
            }
            Object[] objArr3 = this.n;
            int i6 = i4 << 1;
            objArr3[i6] = null;
            objArr3[i6 + 1] = null;
        } else {
            int i7 = i2 > 8 ? i2 + (i2 >> 1) : 8;
            int[] copyOf = Arrays.copyOf(iArr, i7);
            v11.d(copyOf, "copyOf(this, newSize)");
            this.m = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.n, i7 << 1);
            v11.d(copyOf2, "copyOf(this, newSize)");
            this.n = copyOf2;
            if (i2 != this.o) {
                throw new ConcurrentModificationException();
            }
            if (i > 0) {
                i8.f(iArr, this.m, 0, 0, i);
                i8.h(objArr, this.n, 0, 0, i3);
            }
            if (i < i4) {
                int i8 = i + 1;
                i8.f(iArr, this.m, i, i8, i2);
                i8.h(objArr, this.n, i3, i8 << 1, i2 << 1);
            }
        }
        if (i2 != this.o) {
            throw new ConcurrentModificationException();
        }
        this.o = i4;
        return obj;
    }

    public Object l(int i, Object obj) {
        if (i < 0 || i >= this.o) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i).toString());
        }
        int i2 = (i << 1) + 1;
        Object[] objArr = this.n;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        return obj2;
    }

    public Object m(int i) {
        if (i >= 0 && i < this.o) {
            return this.n[(i << 1) + 1];
        }
        throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i).toString());
    }

    public Object put(Object obj, Object obj2) {
        int i = this.o;
        int hashCode = obj != null ? obj.hashCode() : 0;
        int e = obj != null ? e(obj, hashCode) : h();
        if (e >= 0) {
            int i2 = (e << 1) + 1;
            Object[] objArr = this.n;
            Object obj3 = objArr[i2];
            objArr[i2] = obj2;
            return obj3;
        }
        int i3 = ~e;
        int[] iArr = this.m;
        if (i >= iArr.length) {
            int i4 = 8;
            if (i >= 8) {
                i4 = (i >> 1) + i;
            } else if (i < 4) {
                i4 = 4;
            }
            int[] copyOf = Arrays.copyOf(iArr, i4);
            v11.d(copyOf, "copyOf(this, newSize)");
            this.m = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.n, i4 << 1);
            v11.d(copyOf2, "copyOf(this, newSize)");
            this.n = copyOf2;
            if (i != this.o) {
                throw new ConcurrentModificationException();
            }
        }
        if (i3 < i) {
            int[] iArr2 = this.m;
            int i5 = i3 + 1;
            i8.f(iArr2, iArr2, i5, i3, i);
            Object[] objArr2 = this.n;
            i8.h(objArr2, objArr2, i5 << 1, i3 << 1, this.o << 1);
        }
        int i6 = this.o;
        if (i == i6) {
            int[] iArr3 = this.m;
            if (i3 < iArr3.length) {
                iArr3[i3] = hashCode;
                Object[] objArr3 = this.n;
                int i7 = i3 << 1;
                objArr3[i7] = obj;
                objArr3[i7 + 1] = obj2;
                this.o = i6 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public Object remove(Object obj) {
        int g = g(obj);
        if (g >= 0) {
            return k(g);
        }
        return null;
    }

    public Object replace(Object obj, Object obj2) {
        int g = g(obj);
        if (g >= 0) {
            return l(g, obj2);
        }
        return null;
    }

    public int size() {
        return this.o;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.o * 28);
        sb.append('{');
        int i = this.o;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object i3 = i(i2);
            if (i3 != sb) {
                sb.append(i3);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object m = m(i2);
            if (m != sb) {
                sb.append(m);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        v11.d(sb2, "StringBuilder(capacity).…builderAction).toString()");
        return sb2;
    }

    public uf2(int i) {
        this.m = i == 0 ? m60.a : new int[i];
        this.n = i == 0 ? m60.c : new Object[i << 1];
    }

    public boolean remove(Object obj, Object obj2) {
        int g = g(obj);
        if (g < 0 || !v11.a(obj2, m(g))) {
            return false;
        }
        k(g);
        return true;
    }

    public boolean replace(Object obj, Object obj2, Object obj3) {
        int g = g(obj);
        if (g < 0 || !v11.a(obj2, m(g))) {
            return false;
        }
        l(g, obj3);
        return true;
    }

    public /* synthetic */ uf2(int i, int i2, sa0 sa0Var) {
        this((i2 & 1) != 0 ? 0 : i);
    }

    public uf2(uf2 uf2Var) {
        this(0, 1, null);
        if (uf2Var != null) {
            j(uf2Var);
        }
    }
}
