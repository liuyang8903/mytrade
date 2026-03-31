package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class z61 extends z71 {
    private static final /* synthetic */ AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(z61.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile = 0;
    private final nv0 q;

    public z61(nv0 nv0Var) {
        this.q = nv0Var;
    }

    @Override // defpackage.z71
    public boolean w() {
        return true;
    }

    @Override // defpackage.z71
    public void x(Throwable th) {
        if (r.compareAndSet(this, 0, 1)) {
            this.q.invoke(th);
        }
    }
}
