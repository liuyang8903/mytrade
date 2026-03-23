package com.google.android.material.progressindicator;

import com.google.android.material.progressindicator.g;
import defpackage.f5;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract class h {
    protected i a;
    protected final List b = new ArrayList();

    protected h(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            this.b.add(new g.a());
        }
    }

    abstract void a();

    protected float b(int i, int i2, int i3) {
        return (i - i2) / i3;
    }

    public abstract void c();

    public abstract void d(f5 f5Var);

    protected void e(i iVar) {
        this.a = iVar;
    }

    abstract void f();

    abstract void g();

    public abstract void h();
}
