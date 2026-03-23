package defpackage;

import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class vd3 extends xd3 {
    final transient int p;
    final transient int q;
    final /* synthetic */ xd3 r;

    vd3(xd3 xd3Var, int i, int i2) {
        this.r = xd3Var;
        this.p = i;
        this.q = i2;
    }

    @Override // defpackage.qd3
    final int f() {
        return this.r.h() + this.p + this.q;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ed3.a(i, this.q, "index");
        return this.r.get(i + this.p);
    }

    @Override // defpackage.qd3
    final int h() {
        return this.r.h() + this.p;
    }

    @Override // defpackage.qd3
    final Object[] i() {
        return this.r.i();
    }

    @Override // defpackage.xd3
    /* renamed from: k */
    public final xd3 subList(int i, int i2) {
        ed3.e(i, i2, this.q);
        xd3 xd3Var = this.r;
        int i3 = this.p;
        return xd3Var.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.q;
    }

    @Override // defpackage.xd3, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i, int i2) {
        return subList(i, i2);
    }
}
