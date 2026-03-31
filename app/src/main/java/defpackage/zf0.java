package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class zf0 extends ok2 {
    private static final /* synthetic */ AtomicIntegerFieldUpdater q = AtomicIntegerFieldUpdater.newUpdater(zf0.class, "_decision$volatile");
    private volatile /* synthetic */ int _decision$volatile;

    public zf0(f90 f90Var, s80 s80Var) {
        super(f90Var, s80Var);
    }

    private final boolean b1() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = q;
        do {
            int i = atomicIntegerFieldUpdater.get(this);
            if (i != 0) {
                if (i == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!q.compareAndSet(this, 0, 2));
        return true;
    }

    private final boolean c1() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = q;
        do {
            int i = atomicIntegerFieldUpdater.get(this);
            if (i != 0) {
                if (i == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!q.compareAndSet(this, 0, 1));
        return true;
    }

    @Override // defpackage.ok2, defpackage.e81
    protected void F(Object obj) {
        V0(obj);
    }

    @Override // defpackage.ok2, defpackage.g
    protected void V0(Object obj) {
        if (b1()) {
            return;
        }
        yf0.b(l61.c(this.p), h40.a(obj, this.p));
    }

    public final Object Z0() {
        if (c1()) {
            return l61.e();
        }
        Object h = f81.h(n0());
        if (h instanceof f40) {
            throw ((f40) h).a;
        }
        return h;
    }
}
