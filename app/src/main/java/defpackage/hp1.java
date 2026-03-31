package defpackage;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.i;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class hp1 {
    private final ip1 a;

    public hp1(cp1 cp1Var) {
        k61.e(cp1Var, "entry");
        this.a = new ip1(cp1Var, cp1Var.e().r());
    }

    public final Bundle a() {
        return this.a.a();
    }

    public final int b() {
        return this.a.b();
    }

    public final String c() {
        return this.a.c();
    }

    public final cp1 d(jp1 jp1Var, ar1 ar1Var, i.b bVar, iq1 iq1Var) {
        k61.e(jp1Var, "context");
        k61.e(ar1Var, "destination");
        k61.e(bVar, "hostLifecycleState");
        Bundle a = a();
        return this.a.d(jp1Var, ar1Var, a != null ? e(a, jp1Var) : null, bVar, iq1Var);
    }

    public final Bundle e(Bundle bundle, jp1 jp1Var) {
        k61.e(bundle, "args");
        k61.e(jp1Var, "context");
        Context b = jp1Var.b();
        bundle.setClassLoader(b != null ? b.getClassLoader() : null);
        return bundle;
    }

    public final Bundle f() {
        return this.a.e();
    }

    public hp1(Bundle bundle) {
        k61.e(bundle, "state");
        bundle.setClassLoader(hp1.class.getClassLoader());
        this.a = new ip1(bundle);
    }
}
