package defpackage;

import android.os.Bundle;
import defpackage.jl1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class sh1 {
    private final t92 a;
    private final r4 b;
    private final gm1 c;

    public sh1(t92 t92Var, r4 r4Var, gm1 gm1Var) {
        this.a = t92Var;
        this.b = r4Var;
        this.c = gm1Var;
    }

    public void a(ij1 ij1Var, boolean z) {
        this.b.a(z ? "MQL5 Register View" : "MQL5 Signin View");
        Bundle bundle = new Bundle();
        bundle.putBoolean("registration", z);
        jl1.a aVar = new jl1.a();
        int i = c12.L2;
        jl1 a = aVar.g(i, true).a();
        if (ij1Var != null) {
            ij1Var.L(i, bundle, a);
        } else {
            this.c.b(this.a.a() ? c12.w0 : c12.v0, i, bundle, a);
        }
    }

    public void b(boolean z) {
        a(null, z);
    }
}
