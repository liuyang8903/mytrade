package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class ju3 extends du3 {
    private static final Object[] t;
    static final ju3 u;
    final transient Object[] o;
    private final transient int p;
    final transient Object[] q;
    private final transient int r;
    private final transient int s;

    static {
        Object[] objArr = new Object[0];
        t = objArr;
        u = new ju3(objArr, 0, objArr, 0, 0);
    }

    ju3(Object[] objArr, int i, Object[] objArr2, int i2, int i3) {
        this.o = objArr;
        this.p = i;
        this.q = objArr2;
        this.r = i2;
        this.s = i3;
    }

    @Override // defpackage.ut3
    final int a(Object[] objArr, int i) {
        System.arraycopy(this.o, 0, objArr, 0, this.s);
        return this.s;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Object[] objArr = this.q;
        if (obj == null || objArr.length == 0) {
            return false;
        }
        int a = qt3.a(obj.hashCode());
        while (true) {
            int i = a & this.r;
            Object obj2 = objArr[i];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            a = i + 1;
        }
    }

    @Override // defpackage.ut3
    final int d() {
        return this.s;
    }

    @Override // defpackage.ut3
    final int f() {
        return 0;
    }

    @Override // defpackage.ut3
    final Object[] h() {
        return this.o;
    }

    @Override // defpackage.du3, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.p;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return k().listIterator(0);
    }

    @Override // defpackage.du3
    final bu3 m() {
        return bu3.k(this.o, this.s);
    }

    @Override // defpackage.du3
    final boolean o() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.s;
    }
}
