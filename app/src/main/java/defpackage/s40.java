package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class s40 {
    private static final AtomicReferenceFieldUpdater m = AtomicReferenceFieldUpdater.newUpdater(s40.class, Object.class, "_next");
    private static final AtomicReferenceFieldUpdater n = AtomicReferenceFieldUpdater.newUpdater(s40.class, Object.class, "_prev");
    private volatile Object _next;
    private volatile Object _prev;

    public s40(s40 s40Var) {
        this._prev = s40Var;
    }

    private final s40 c() {
        s40 g = g();
        while (g != null && g.h()) {
            g = (s40) n.get(g);
        }
        return g;
    }

    private final s40 d() {
        s40 e;
        s40 e2 = e();
        v11.b(e2);
        while (e2.h() && (e = e2.e()) != null) {
            e2 = e;
        }
        return e2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object f() {
        return m.get(this);
    }

    public final void b() {
        n.lazySet(this, null);
    }

    public final s40 e() {
        Object f = f();
        if (f == r40.a) {
            return null;
        }
        return (s40) f;
    }

    public final s40 g() {
        return (s40) n.get(this);
    }

    public abstract boolean h();

    public final boolean i() {
        return e() == null;
    }

    public final boolean j() {
        return u.a(m, this, null, r40.a);
    }

    public final void k() {
        Object obj;
        if (i()) {
            return;
        }
        while (true) {
            s40 c = c();
            s40 d = d();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = n;
            do {
                obj = atomicReferenceFieldUpdater.get(d);
            } while (!u.a(atomicReferenceFieldUpdater, d, obj, ((s40) obj) == null ? null : c));
            if (c != null) {
                m.set(c, d);
            }
            if (!d.h() || d.i()) {
                if (c == null || !c.h()) {
                    return;
                }
            }
        }
    }

    public final boolean l(s40 s40Var) {
        return u.a(m, this, null, s40Var);
    }
}
