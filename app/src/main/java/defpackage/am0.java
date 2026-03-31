package defpackage;

import defpackage.zl0;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class am0 extends yl0 {
    protected abstract Thread E0();

    protected void F0(long j, zl0.c cVar) {
        rc0.u.T0(j, cVar);
    }

    protected final void G0() {
        Thread E0 = E0();
        if (Thread.currentThread() != E0) {
            c0.a();
            LockSupport.unpark(E0);
        }
    }
}
