package defpackage;

import android.os.Bundle;
import defpackage.rr1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class tn1 {
    private final pk2 a;
    private final l4 b;
    private final ss1 c;

    public tn1(pk2 pk2Var, l4 l4Var, ss1 ss1Var) {
        this.a = pk2Var;
        this.b = l4Var;
        this.c = ss1Var;
    }

    public void a(qp1 qp1Var, boolean z) {
        this.b.a(z ? "MQL5 Register View" : "MQL5 Signin View");
        Bundle bundle = new Bundle();
        bundle.putBoolean("registration", z);
        rr1.a aVar = new rr1.a();
        int i = ma2.G2;
        rr1 a = aVar.g(i, true).a();
        if (qp1Var != null) {
            qp1Var.L(i, bundle, a);
        } else {
            this.c.b(this.a.a() ? ma2.t0 : ma2.s0, i, bundle, a);
        }
    }

    public void b(boolean z) {
        a(null, z);
    }
}
