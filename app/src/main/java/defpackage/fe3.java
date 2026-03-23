package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class fe3 extends zd3 {
    private static final Object[] t;
    static final fe3 u;
    final transient Object[] o;
    private final transient int p;
    final transient Object[] q;
    private final transient int r;
    private final transient int s;

    static {
        Object[] objArr = new Object[0];
        t = objArr;
        u = new fe3(objArr, 0, objArr, 0, 0);
    }

    fe3(Object[] objArr, int i, Object[] objArr2, int i2, int i3) {
        this.o = objArr;
        this.p = i;
        this.q = objArr2;
        this.r = i2;
        this.s = i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Object[] objArr = this.q;
        if (obj == null || objArr.length == 0) {
            return false;
        }
        int a = md3.a(obj.hashCode());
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

    @Override // defpackage.qd3
    final int d(Object[] objArr, int i) {
        System.arraycopy(this.o, 0, objArr, 0, this.s);
        return this.s;
    }

    @Override // defpackage.qd3
    final int f() {
        return this.s;
    }

    @Override // defpackage.qd3
    final int h() {
        return 0;
    }

    @Override // defpackage.zd3, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.p;
    }

    @Override // defpackage.qd3
    final Object[] i() {
        return this.o;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return l().listIterator(0);
    }

    @Override // defpackage.zd3
    final xd3 m() {
        return xd3.l(this.o, this.s);
    }

    @Override // defpackage.zd3
    final boolean p() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.s;
    }
}
