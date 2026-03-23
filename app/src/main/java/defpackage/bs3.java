package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class bs3 extends ip3 implements RandomAccess, gr3, ts3 {
    private static final bs3 p;
    private long[] n;
    private int o;

    static {
        bs3 bs3Var = new bs3(new long[0], 0);
        p = bs3Var;
        bs3Var.b();
    }

    private bs3(long[] jArr, int i) {
        this.n = jArr;
        this.o = i;
    }

    public static bs3 f() {
        return p;
    }

    private final String i(int i) {
        return "Index:" + i + ", Size:" + this.o;
    }

    private final void k(int i) {
        if (i < 0 || i >= this.o) {
            throw new IndexOutOfBoundsException(i(i));
        }
    }

    @Override // defpackage.gr3
    public final long a(int i) {
        k(i);
        return this.n[i];
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        long longValue = ((Long) obj).longValue();
        d();
        if (i < 0 || i > (i2 = this.o)) {
            throw new IndexOutOfBoundsException(i(i));
        }
        long[] jArr = this.n;
        if (i2 < jArr.length) {
            System.arraycopy(jArr, i, jArr, i + 1, i2 - i);
        } else {
            long[] jArr2 = new long[((i2 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            System.arraycopy(this.n, i, jArr2, i + 1, this.o - i);
            this.n = jArr2;
        }
        this.n[i] = longValue;
        this.o++;
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.ip3, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        d();
        ir3.e(collection);
        if (!(collection instanceof bs3)) {
            return super.addAll(collection);
        }
        bs3 bs3Var = (bs3) collection;
        int i = bs3Var.o;
        if (i == 0) {
            return false;
        }
        int i2 = this.o;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        long[] jArr = this.n;
        if (i3 > jArr.length) {
            this.n = Arrays.copyOf(jArr, i3);
        }
        System.arraycopy(bs3Var.n, 0, this.n, this.o, bs3Var.o);
        this.o = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // defpackage.ip3, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bs3)) {
            return super.equals(obj);
        }
        bs3 bs3Var = (bs3) obj;
        if (this.o != bs3Var.o) {
            return false;
        }
        long[] jArr = bs3Var.n;
        for (int i = 0; i < this.o; i++) {
            if (this.n[i] != jArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        k(i);
        return Long.valueOf(this.n[i]);
    }

    public final void h(long j) {
        d();
        int i = this.o;
        long[] jArr = this.n;
        if (i == jArr.length) {
            long[] jArr2 = new long[((i * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            this.n = jArr2;
        }
        long[] jArr3 = this.n;
        int i2 = this.o;
        this.o = i2 + 1;
        jArr3[i2] = j;
    }

    @Override // defpackage.ip3, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.o; i2++) {
            i = (i * 31) + ir3.c(this.n[i2]);
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long longValue = ((Long) obj).longValue();
        int i = this.o;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.n[i2] == longValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // defpackage.hr3
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public final gr3 j(int i) {
        if (i >= this.o) {
            return new bs3(Arrays.copyOf(this.n, i), this.o);
        }
        throw new IllegalArgumentException();
    }

    @Override // defpackage.ip3, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        d();
        k(i);
        long[] jArr = this.n;
        long j = jArr[i];
        if (i < this.o - 1) {
            System.arraycopy(jArr, i + 1, jArr, i, (r3 - i) - 1);
        }
        this.o--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i, int i2) {
        d();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.n;
        System.arraycopy(jArr, i2, jArr, i, this.o - i2);
        this.o -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        long longValue = ((Long) obj).longValue();
        d();
        k(i);
        long[] jArr = this.n;
        long j = jArr[i];
        jArr[i] = longValue;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.o;
    }

    @Override // defpackage.ip3, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        h(((Long) obj).longValue());
        return true;
    }
}
