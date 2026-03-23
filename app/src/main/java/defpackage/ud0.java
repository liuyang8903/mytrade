package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ud0 extends xd0 implements o80, n70 {
    private static final AtomicReferenceFieldUpdater t = AtomicReferenceFieldUpdater.newUpdater(ud0.class, Object.class, "_reusableCancellableContinuation");
    private volatile Object _reusableCancellableContinuation;
    public final c80 p;
    public final n70 q;
    public Object r;
    public final Object s;

    public ud0(c80 c80Var, n70 n70Var) {
        super(-1);
        qk2 qk2Var;
        this.p = c80Var;
        this.q = n70Var;
        qk2Var = vd0.a;
        this.r = qk2Var;
        this.s = ap2.b(e());
    }

    private final xi q() {
        Object obj = t.get(this);
        if (obj instanceof xi) {
            return (xi) obj;
        }
        return null;
    }

    @Override // defpackage.xd0
    public void b(Object obj, Throwable th) {
        if (obj instanceof g30) {
            ((g30) obj).b.g(th);
        }
    }

    @Override // defpackage.n70
    public z70 e() {
        return this.q.e();
    }

    @Override // defpackage.o80
    public o80 h() {
        n70 n70Var = this.q;
        if (n70Var instanceof o80) {
            return (o80) n70Var;
        }
        return null;
    }

    @Override // defpackage.n70
    public void i(Object obj) {
        z70 e = this.q.e();
        Object d = j30.d(obj, null, 1, null);
        if (this.p.h0(e)) {
            this.r = d;
            this.o = 0;
            this.p.X(e, this);
            return;
        }
        lj0 a = bp2.a.a();
        if (a.p0()) {
            this.r = d;
            this.o = 0;
            a.l0(this);
            return;
        }
        a.n0(true);
        try {
            z70 e2 = e();
            Object c = ap2.c(e2, this.s);
            try {
                this.q.i(obj);
                qu2 qu2Var = qu2.a;
                while (a.r0()) {
                }
            } finally {
                ap2.a(e2, c);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    @Override // defpackage.xd0
    public Object j() {
        qk2 qk2Var;
        Object obj = this.r;
        qk2Var = vd0.a;
        this.r = qk2Var;
        return obj;
    }

    public final void l() {
        while (t.get(this) == vd0.b) {
        }
    }

    public final xi m() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = t;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                t.set(this, vd0.b);
                return null;
            }
            if (obj instanceof xi) {
                if (u.a(t, this, obj, vd0.b)) {
                    return (xi) obj;
                }
            } else if (obj != vd0.b && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
    }

    public final void n(z70 z70Var, Object obj) {
        this.r = obj;
        this.o = 1;
        this.p.g0(z70Var, this);
    }

    public final boolean r() {
        return t.get(this) != null;
    }

    public final boolean s(Throwable th) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = t;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            qk2 qk2Var = vd0.b;
            if (v11.a(obj, qk2Var)) {
                if (u.a(t, this, qk2Var, th)) {
                    return true;
                }
            } else {
                if (obj instanceof Throwable) {
                    return true;
                }
                if (u.a(t, this, obj, null)) {
                    return false;
                }
            }
        }
    }

    public final void t() {
        l();
        xi q = q();
        if (q != null) {
            q.s();
        }
    }

    public String toString() {
        return "DispatchedContinuation[" + this.p + ", " + ma0.c(this.q) + ']';
    }

    public final Throwable v(wi wiVar) {
        qk2 qk2Var;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = t;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            qk2Var = vd0.b;
            if (obj != qk2Var) {
                if (obj instanceof Throwable) {
                    if (u.a(t, this, obj, null)) {
                        return (Throwable) obj;
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        } while (!u.a(t, this, qk2Var, wiVar));
        return null;
    }

    @Override // defpackage.xd0
    public n70 c() {
        return this;
    }
}
