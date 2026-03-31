package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class xf0 extends ag0 implements z90, s80 {
    private static final /* synthetic */ AtomicReferenceFieldUpdater t = AtomicReferenceFieldUpdater.newUpdater(xf0.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;
    public final m90 p;
    public final s80 q;
    public Object r;
    public final Object s;

    public xf0(m90 m90Var, s80 s80Var) {
        super(-1);
        sw2 sw2Var;
        this.p = m90Var;
        this.q = s80Var;
        sw2Var = yf0.a;
        this.r = sw2Var;
        this.s = g13.g(getContext());
    }

    private final oj o() {
        Object obj = t.get(this);
        if (obj instanceof oj) {
            return (oj) obj;
        }
        return null;
    }

    @Override // defpackage.z90
    public z90 getCallerFrame() {
        s80 s80Var = this.q;
        if (s80Var instanceof z90) {
            return (z90) s80Var;
        }
        return null;
    }

    @Override // defpackage.s80
    public f90 getContext() {
        return this.q.getContext();
    }

    @Override // defpackage.ag0
    public Object h() {
        sw2 sw2Var;
        Object obj = this.r;
        sw2Var = yf0.a;
        this.r = sw2Var;
        return obj;
    }

    public final void j() {
        while (t.get(this) == yf0.b) {
        }
    }

    public final oj l() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = t;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                t.set(this, yf0.b);
                return null;
            }
            if (obj instanceof oj) {
                if (x.a(t, this, obj, yf0.b)) {
                    return (oj) obj;
                }
            } else if (obj != yf0.b && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
    }

    public final void m(f90 f90Var, Object obj) {
        this.r = obj;
        this.o = 1;
        this.p.n0(f90Var, this);
    }

    public final boolean r() {
        return t.get(this) != null;
    }

    @Override // defpackage.s80
    public void resumeWith(Object obj) {
        Object b = h40.b(obj);
        if (this.p.o0(getContext())) {
            this.r = b;
            this.o = 0;
            this.p.m0(getContext(), this);
            return;
        }
        yl0 b2 = i13.a.b();
        if (b2.z0()) {
            this.r = b;
            this.o = 0;
            b2.v0(this);
            return;
        }
        b2.x0(true);
        try {
            f90 context = getContext();
            Object i = g13.i(context, this.s);
            try {
                this.q.resumeWith(obj);
                b83 b83Var = b83.a;
                while (b2.C0()) {
                }
            } finally {
                g13.f(context, i);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public final boolean s(Throwable th) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = t;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            sw2 sw2Var = yf0.b;
            if (k61.a(obj, sw2Var)) {
                if (x.a(t, this, sw2Var, th)) {
                    return true;
                }
            } else {
                if (obj instanceof Throwable) {
                    return true;
                }
                if (x.a(t, this, obj, null)) {
                    return false;
                }
            }
        }
    }

    public final void t() {
        j();
        oj o = o();
        if (o != null) {
            o.s();
        }
    }

    public String toString() {
        return "DispatchedContinuation[" + this.p + ", " + kc0.c(this.q) + ']';
    }

    public final Throwable u(mj mjVar) {
        sw2 sw2Var;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = t;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            sw2Var = yf0.b;
            if (obj != sw2Var) {
                if (obj instanceof Throwable) {
                    if (x.a(t, this, obj, null)) {
                        return (Throwable) obj;
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        } while (!x.a(t, this, sw2Var, mjVar));
        return null;
    }

    @Override // defpackage.ag0
    public s80 c() {
        return this;
    }
}
