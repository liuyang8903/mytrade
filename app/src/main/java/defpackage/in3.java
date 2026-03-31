package defpackage;

import com.google.android.gms.signin.internal.zak;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class in3 implements Runnable {
    final /* synthetic */ zak m;
    final /* synthetic */ kn3 n;

    in3(kn3 kn3Var, zak zakVar) {
        this.n = kn3Var;
        this.m = zakVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kn3.X(this.n, this.m);
    }
}
