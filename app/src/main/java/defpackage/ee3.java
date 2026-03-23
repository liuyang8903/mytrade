package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class ee3 extends xd3 {
    static final xd3 r = new ee3(new Object[0], 0);
    final transient Object[] p;
    private final transient int q;

    ee3(Object[] objArr, int i) {
        this.p = objArr;
        this.q = i;
    }

    @Override // defpackage.xd3, defpackage.qd3
    final int d(Object[] objArr, int i) {
        System.arraycopy(this.p, 0, objArr, 0, this.q);
        return this.q;
    }

    @Override // defpackage.qd3
    final int f() {
        return this.q;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ed3.a(i, this.q, "index");
        Object obj = this.p[i];
        obj.getClass();
        return obj;
    }

    @Override // defpackage.qd3
    final int h() {
        return 0;
    }

    @Override // defpackage.qd3
    final Object[] i() {
        return this.p;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.q;
    }
}
