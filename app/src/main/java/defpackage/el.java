package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract /* synthetic */ class el {
    public static final void a(ad2 ad2Var, Throwable th) {
        if (th != null) {
            r0 = th instanceof CancellationException ? (CancellationException) th : null;
            if (r0 == null) {
                r0 = mm0.a("Channel was consumed, consumer had failed", th);
            }
        }
        ad2Var.e(r0);
    }
}
