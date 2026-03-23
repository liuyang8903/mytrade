package defpackage;

import java.util.concurrent.Future;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class ni extends oi {
    private final Future m;

    public ni(Future future) {
        this.m = future;
    }

    @Override // defpackage.pi
    public void a(Throwable th) {
        if (th != null) {
            this.m.cancel(false);
        }
    }

    @Override // defpackage.lr0
    public /* bridge */ /* synthetic */ Object g(Object obj) {
        a((Throwable) obj);
        return qu2.a;
    }

    public String toString() {
        return "CancelFutureOnCancel[" + this.m + ']';
    }
}
