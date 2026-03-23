package defpackage;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.i;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class zi1 {
    private final aj1 a;

    public zi1(ui1 ui1Var) {
        v11.e(ui1Var, "entry");
        this.a = new aj1(ui1Var, ui1Var.e().s());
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

    public final ui1 d(bj1 bj1Var, sk1 sk1Var, i.b bVar, ak1 ak1Var) {
        v11.e(bj1Var, "context");
        v11.e(sk1Var, "destination");
        v11.e(bVar, "hostLifecycleState");
        Bundle a = a();
        return this.a.d(bj1Var, sk1Var, a != null ? e(a, bj1Var) : null, bVar, ak1Var);
    }

    public final Bundle e(Bundle bundle, bj1 bj1Var) {
        v11.e(bundle, "args");
        v11.e(bj1Var, "context");
        Context b = bj1Var.b();
        bundle.setClassLoader(b != null ? b.getClassLoader() : null);
        return bundle;
    }

    public final Bundle f() {
        return this.a.e();
    }

    public zi1(Bundle bundle) {
        v11.e(bundle, "state");
        bundle.setClassLoader(zi1.class.getClassLoader());
        this.a = new aj1(bundle);
    }
}
