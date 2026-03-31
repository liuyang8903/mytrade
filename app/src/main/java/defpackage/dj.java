package defpackage;

import java.util.concurrent.Future;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class dj implements ej {
    private final Future a;

    public dj(Future future) {
        this.a = future;
    }

    @Override // defpackage.ej
    public void a(Throwable th) {
        this.a.cancel(false);
    }

    public String toString() {
        return "CancelFutureOnCancel[" + this.a + ']';
    }
}
