package defpackage;

import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class m93 extends n93 {
    final transient int o;
    final transient int p;
    final /* synthetic */ n93 q;

    m93(n93 n93Var, int i, int i2) {
        Objects.requireNonNull(n93Var);
        this.q = n93Var;
        this.o = i;
        this.p = i2;
    }

    @Override // defpackage.k93
    final Object[] d() {
        return this.q.d();
    }

    @Override // defpackage.k93
    final int f() {
        return this.q.f() + this.o;
    }

    @Override // java.util.List
    public final Object get(int i) {
        g93.a(i, this.p, "index");
        return this.q.get(i + this.o);
    }

    @Override // defpackage.k93
    final int h() {
        return this.q.f() + this.o + this.p;
    }

    @Override // defpackage.k93
    final boolean k() {
        return true;
    }

    @Override // defpackage.n93
    /* renamed from: m */
    public final n93 subList(int i, int i2) {
        g93.c(i, i2, this.p);
        int i3 = this.o;
        return this.q.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.p;
    }

    @Override // defpackage.n93, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i, int i2) {
        return subList(i, i2);
    }
}
