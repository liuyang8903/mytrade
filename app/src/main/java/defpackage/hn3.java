package defpackage;

import com.google.android.gms.common.ConnectionResult;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class hn3 implements Runnable {
    final /* synthetic */ kn3 m;

    hn3(kn3 kn3Var) {
        this.m = kn3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        jn3 jn3Var;
        jn3Var = this.m.k;
        jn3Var.b(new ConnectionResult(4));
    }
}
