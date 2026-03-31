package androidx.lifecycle;

import androidx.lifecycle.f0;
import defpackage.k61;
import defpackage.la0;
import defpackage.lb3;
import defpackage.lv0;
import defpackage.ra1;
import defpackage.w81;
import defpackage.xb3;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class e0 implements ra1 {
    private final w81 m;
    private final lv0 n;
    private final lv0 o;
    private final lv0 p;
    private lb3 q;

    public e0(w81 w81Var, lv0 lv0Var, lv0 lv0Var2, lv0 lv0Var3) {
        k61.e(w81Var, "viewModelClass");
        k61.e(lv0Var, "storeProducer");
        k61.e(lv0Var2, "factoryProducer");
        k61.e(lv0Var3, "extrasProducer");
        this.m = w81Var;
        this.n = lv0Var;
        this.o = lv0Var2;
        this.p = lv0Var3;
    }

    @Override // defpackage.ra1
    public boolean a() {
        return this.q != null;
    }

    @Override // defpackage.ra1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public lb3 getValue() {
        lb3 lb3Var = this.q;
        if (lb3Var != null) {
            return lb3Var;
        }
        lb3 a = f0.b.a((xb3) this.n.invoke(), (f0.c) this.o.invoke(), (la0) this.p.invoke()).a(this.m);
        this.q = a;
        return a;
    }
}
