package defpackage;

import com.google.android.gms.common.ConnectionResult;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class d73 implements Runnable {
    final /* synthetic */ g73 m;

    d73(g73 g73Var) {
        this.m = g73Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f73 f73Var;
        f73Var = this.m.k;
        f73Var.b(new ConnectionResult(4));
    }
}
