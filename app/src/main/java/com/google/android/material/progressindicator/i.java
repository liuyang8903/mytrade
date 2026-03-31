package com.google.android.material.progressindicator;

import com.google.android.material.progressindicator.h;
import defpackage.c5;
import defpackage.gj1;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class i {
    protected j a;
    protected final List b = new ArrayList();

    protected i(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            this.b.add(new h.a());
        }
    }

    abstract void a();

    protected float b(int i, int i2, int i3) {
        return gj1.a((i - i2) / i3, 0.0f, 1.0f);
    }

    public abstract void c();

    public abstract void d(c5 c5Var);

    protected void e(j jVar) {
        this.a = jVar;
    }

    abstract void f();

    abstract void g();

    public abstract void h();
}
