package androidx.lifecycle;

import androidx.lifecycle.f0;
import defpackage.c41;
import defpackage.fy2;
import defpackage.jr0;
import defpackage.t51;
import defpackage.tx2;
import defpackage.v11;
import defpackage.z80;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class e0 implements t51 {
    private final c41 m;
    private final jr0 n;
    private final jr0 o;
    private final jr0 p;
    private tx2 q;

    public e0(c41 c41Var, jr0 jr0Var, jr0 jr0Var2, jr0 jr0Var3) {
        v11.e(c41Var, "viewModelClass");
        v11.e(jr0Var, "storeProducer");
        v11.e(jr0Var2, "factoryProducer");
        v11.e(jr0Var3, "extrasProducer");
        this.m = c41Var;
        this.n = jr0Var;
        this.o = jr0Var2;
        this.p = jr0Var3;
    }

    @Override // defpackage.t51
    public boolean a() {
        return this.q != null;
    }

    @Override // defpackage.t51
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public tx2 getValue() {
        tx2 tx2Var = this.q;
        if (tx2Var != null) {
            return tx2Var;
        }
        tx2 a = f0.b.a((fy2) this.n.b(), (f0.c) this.o.b(), (z80) this.p.b()).a(this.m);
        this.q = a;
        return a;
    }
}
