package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class p50 {
    private static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(p50.class, Object.class, "_next$volatile");
    private static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(p50.class, Object.class, "_prev$volatile");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    public p50(p50 p50Var) {
        this._prev$volatile = p50Var;
    }

    private final p50 d() {
        p50 h = h();
        while (h != null && h.k()) {
            h = (p50) b.get(h);
        }
        return h;
    }

    private final p50 e() {
        p50 f;
        p50 f2 = f();
        k61.b(f2);
        while (f2.k() && (f = f2.f()) != null) {
            f2 = f;
        }
        return f2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object g() {
        return a.get(this);
    }

    public final void c() {
        b.set(this, null);
    }

    public final p50 f() {
        Object g = g();
        if (g == o50.a) {
            return null;
        }
        return (p50) g;
    }

    public final p50 h() {
        return (p50) b.get(this);
    }

    public abstract boolean k();

    public final boolean l() {
        return f() == null;
    }

    public final boolean m() {
        return x.a(a, this, null, o50.a);
    }

    public final void n() {
        Object obj;
        if (l()) {
            return;
        }
        while (true) {
            p50 d = d();
            p50 e = e();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
            do {
                obj = atomicReferenceFieldUpdater.get(e);
            } while (!x.a(atomicReferenceFieldUpdater, e, obj, ((p50) obj) == null ? null : d));
            if (d != null) {
                a.set(d, e);
            }
            if (!e.k() || e.l()) {
                if (d == null || !d.k()) {
                    return;
                }
            }
        }
    }

    public final boolean o(p50 p50Var) {
        return x.a(a, this, null, p50Var);
    }
}
