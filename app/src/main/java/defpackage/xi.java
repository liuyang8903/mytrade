package defpackage;

import defpackage.t21;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class xi extends xd0 implements wi, o80, sz2 {
    private static final AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(xi.class, "_decisionAndIndex");
    private static final AtomicReferenceFieldUpdater s = AtomicReferenceFieldUpdater.newUpdater(xi.class, Object.class, "_state");
    private static final AtomicReferenceFieldUpdater t = AtomicReferenceFieldUpdater.newUpdater(xi.class, Object.class, "_parentHandle");
    private volatile int _decisionAndIndex;
    private volatile Object _parentHandle;
    private volatile Object _state;
    private final n70 p;
    private final z70 q;

    public xi(n70 n70Var, int i) {
        super(i);
        this.p = n70Var;
        this.q = n70Var.e();
        this._decisionAndIndex = 536870911;
        this._state = p2.m;
    }

    private final String C() {
        Object B = B();
        return B instanceof ho1 ? "Active" : B instanceof cj ? "Cancelled" : "Completed";
    }

    private final ke0 E() {
        t21 t21Var = (t21) e().b(t21.d);
        if (t21Var == null) {
            return null;
        }
        ke0 d = t21.a.d(t21Var, true, false, new uz(this), 2, null);
        u.a(t, this, null, d);
        return d;
    }

    private final void F(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = s;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof p2)) {
                if (obj2 instanceof oi ? true : obj2 instanceof ua2) {
                    J(obj, obj2);
                } else {
                    if (obj2 instanceof f30) {
                        f30 f30Var = (f30) obj2;
                        if (!f30Var.b()) {
                            J(obj, obj2);
                        }
                        if (obj2 instanceof cj) {
                            Throwable th = f30Var.a;
                            if (obj instanceof oi) {
                                m((oi) obj, th);
                                return;
                            } else {
                                v11.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                                q((ua2) obj, th);
                                return;
                            }
                        }
                        return;
                    }
                    if (obj2 instanceof d30) {
                        d30 d30Var = (d30) obj2;
                        if (d30Var.b != null) {
                            J(obj, obj2);
                        }
                        if (obj instanceof ua2) {
                            return;
                        }
                        v11.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                        oi oiVar = (oi) obj;
                        if (d30Var.c()) {
                            m(oiVar, d30Var.e);
                            return;
                        } else {
                            if (u.a(s, this, obj2, d30.b(d30Var, null, oiVar, null, null, null, 29, null))) {
                                return;
                            }
                        }
                    } else {
                        if (obj instanceof ua2) {
                            return;
                        }
                        v11.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                        if (u.a(s, this, obj2, new d30(obj2, (oi) obj, null, null, null, 28, null))) {
                            return;
                        }
                    }
                }
            } else if (u.a(s, this, obj2, obj)) {
                return;
            }
        }
    }

    private final boolean H() {
        if (!yd0.c(this.o)) {
            return false;
        }
        n70 n70Var = this.p;
        v11.c(n70Var, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((ud0) n70Var).r();
    }

    private final oi I(lr0 lr0Var) {
        return lr0Var instanceof oi ? (oi) lr0Var : new h21(lr0Var);
    }

    private final void J(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    private final void O(Object obj, int i, lr0 lr0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = s;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof ho1)) {
                Object obj3 = obj;
                lr0 lr0Var2 = lr0Var;
                if (obj2 instanceof cj) {
                    cj cjVar = (cj) obj2;
                    if (cjVar.c()) {
                        if (lr0Var2 != null) {
                            n(lr0Var2, cjVar.a);
                            return;
                        }
                        return;
                    }
                }
                l(obj3);
                throw new u41();
            }
            Object obj4 = obj;
            int i2 = i;
            lr0 lr0Var3 = lr0Var;
            if (u.a(s, this, obj2, Q((ho1) obj2, obj4, i2, lr0Var3, null))) {
                t();
                v(i2);
                return;
            } else {
                obj = obj4;
                i = i2;
                lr0Var = lr0Var3;
            }
        }
    }

    static /* synthetic */ void P(xi xiVar, Object obj, int i, lr0 lr0Var, int i2, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
        }
        if ((i2 & 4) != 0) {
            lr0Var = null;
        }
        xiVar.O(obj, i, lr0Var);
    }

    private final Object Q(ho1 ho1Var, Object obj, int i, lr0 lr0Var, Object obj2) {
        if (obj instanceof f30) {
            return obj;
        }
        if ((yd0.b(i) || obj2 != null) && !(lr0Var == null && !(ho1Var instanceof oi) && obj2 == null)) {
            return new d30(obj, ho1Var instanceof oi ? (oi) ho1Var : null, lr0Var, obj2, null, 16, null);
        }
        return obj;
    }

    private final boolean R() {
        int i;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = r;
        do {
            i = atomicIntegerFieldUpdater.get(this);
            int i2 = i >> 29;
            if (i2 != 0) {
                if (i2 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!r.compareAndSet(this, i, 1073741824 + (536870911 & i)));
        return true;
    }

    private final qk2 S(Object obj, Object obj2, lr0 lr0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = s;
        while (true) {
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (!(obj3 instanceof ho1)) {
                Object obj4 = obj2;
                if ((obj3 instanceof d30) && obj4 != null && ((d30) obj3).d == obj4) {
                    return yi.a;
                }
                return null;
            }
            Object obj5 = obj;
            Object obj6 = obj2;
            lr0 lr0Var2 = lr0Var;
            if (u.a(s, this, obj3, Q((ho1) obj3, obj5, this.o, lr0Var2, obj6))) {
                t();
                return yi.a;
            }
            obj = obj5;
            lr0Var = lr0Var2;
            obj2 = obj6;
        }
    }

    private final boolean T() {
        int i;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = r;
        do {
            i = atomicIntegerFieldUpdater.get(this);
            int i2 = i >> 29;
            if (i2 != 0) {
                if (i2 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!r.compareAndSet(this, i, 536870912 + (536870911 & i)));
        return true;
    }

    private final Void l(Object obj) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
    }

    private final void q(ua2 ua2Var, Throwable th) {
        int i = r.get(this) & 536870911;
        if (i == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            ua2Var.o(i, th, e());
        } catch (Throwable th2) {
            g80.a(e(), new i30("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    private final boolean r(Throwable th) {
        if (!H()) {
            return false;
        }
        n70 n70Var = this.p;
        v11.c(n70Var, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((ud0) n70Var).s(th);
    }

    private final void t() {
        if (H()) {
            return;
        }
        s();
    }

    private final void v(int i) {
        if (R()) {
            return;
        }
        yd0.a(this, i);
    }

    private final ke0 y() {
        return (ke0) t.get(this);
    }

    @Override // defpackage.wi
    public void A(Object obj) {
        v(this.o);
    }

    public final Object B() {
        return s.get(this);
    }

    public void D() {
        ke0 E = E();
        if (E != null && G()) {
            E.h();
            t.set(this, eo1.m);
        }
    }

    public boolean G() {
        return !(B() instanceof ho1);
    }

    protected String K() {
        return "CancellableContinuation";
    }

    public final void L(Throwable th) {
        if (r(th)) {
            return;
        }
        u(th);
        t();
    }

    public final void M() {
        Throwable v;
        n70 n70Var = this.p;
        ud0 ud0Var = n70Var instanceof ud0 ? (ud0) n70Var : null;
        if (ud0Var == null || (v = ud0Var.v(this)) == null) {
            return;
        }
        s();
        u(v);
    }

    public final boolean N() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = s;
        Object obj = atomicReferenceFieldUpdater.get(this);
        if ((obj instanceof d30) && ((d30) obj).d != null) {
            s();
            return false;
        }
        r.set(this, 536870911);
        atomicReferenceFieldUpdater.set(this, p2.m);
        return true;
    }

    @Override // defpackage.sz2
    public void a(ua2 ua2Var, int i) {
        int i2;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = r;
        do {
            i2 = atomicIntegerFieldUpdater.get(this);
            if ((i2 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, ((i2 >> 29) << 29) + i));
        F(ua2Var);
    }

    @Override // defpackage.xd0
    public void b(Object obj, Throwable th) {
        Throwable th2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = s;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof ho1) {
                throw new IllegalStateException("Not completed");
            }
            if (obj2 instanceof f30) {
                return;
            }
            if (obj2 instanceof d30) {
                d30 d30Var = (d30) obj2;
                if (d30Var.c()) {
                    throw new IllegalStateException("Must be called at most once");
                }
                Throwable th3 = th;
                th2 = th3;
                if (u.a(s, this, obj2, d30.b(d30Var, null, null, null, null, th3, 15, null))) {
                    d30Var.d(this, th2);
                    return;
                }
            } else {
                th2 = th;
                if (u.a(s, this, obj2, new d30(obj2, null, null, null, th2, 14, null))) {
                    return;
                }
            }
            th = th2;
        }
    }

    @Override // defpackage.xd0
    public final n70 c() {
        return this.p;
    }

    @Override // defpackage.xd0
    public Throwable d(Object obj) {
        Throwable d = super.d(obj);
        if (d != null) {
            return d;
        }
        return null;
    }

    @Override // defpackage.n70
    public z70 e() {
        return this.q;
    }

    @Override // defpackage.xd0
    public Object f(Object obj) {
        return obj instanceof d30 ? ((d30) obj).a : obj;
    }

    @Override // defpackage.o80
    public o80 h() {
        n70 n70Var = this.p;
        if (n70Var instanceof o80) {
            return (o80) n70Var;
        }
        return null;
    }

    @Override // defpackage.n70
    public void i(Object obj) {
        P(this, j30.b(obj, this), this.o, null, 4, null);
    }

    @Override // defpackage.xd0
    public Object j() {
        return B();
    }

    @Override // defpackage.wi
    public void k(lr0 lr0Var) {
        F(I(lr0Var));
    }

    public final void m(oi oiVar, Throwable th) {
        try {
            oiVar.a(th);
        } catch (Throwable th2) {
            g80.a(e(), new i30("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void n(lr0 lr0Var, Throwable th) {
        try {
            lr0Var.g(th);
        } catch (Throwable th2) {
            g80.a(e(), new i30("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    @Override // defpackage.wi
    public void o(c80 c80Var, Object obj) {
        n70 n70Var = this.p;
        ud0 ud0Var = n70Var instanceof ud0 ? (ud0) n70Var : null;
        P(this, obj, (ud0Var != null ? ud0Var.p : null) == c80Var ? 4 : this.o, null, 4, null);
    }

    @Override // defpackage.wi
    public void p(Object obj, lr0 lr0Var) {
        O(obj, this.o, lr0Var);
    }

    public final void s() {
        ke0 y = y();
        if (y == null) {
            return;
        }
        y.h();
        t.set(this, eo1.m);
    }

    public String toString() {
        return K() + '(' + ma0.c(this.p) + "){" + C() + "}@" + ma0.b(this);
    }

    @Override // defpackage.wi
    public boolean u(Throwable th) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = s;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof ho1)) {
                return false;
            }
        } while (!u.a(s, this, obj, new cj(this, th, (obj instanceof oi) || (obj instanceof ua2))));
        ho1 ho1Var = (ho1) obj;
        if (ho1Var instanceof oi) {
            m((oi) obj, th);
        } else if (ho1Var instanceof ua2) {
            q((ua2) obj, th);
        }
        t();
        v(this.o);
        return true;
    }

    @Override // defpackage.wi
    public Object w(Object obj, Object obj2, lr0 lr0Var) {
        return S(obj, obj2, lr0Var);
    }

    public Throwable x(t21 t21Var) {
        return t21Var.r();
    }

    public final Object z() {
        t21 t21Var;
        boolean H = H();
        if (T()) {
            if (y() == null) {
                E();
            }
            if (H) {
                M();
            }
            return w11.c();
        }
        if (H) {
            M();
        }
        Object B = B();
        if (B instanceof f30) {
            throw ((f30) B).a;
        }
        if (!yd0.b(this.o) || (t21Var = (t21) e().b(t21.d)) == null || t21Var.a()) {
            return f(B);
        }
        CancellationException r2 = t21Var.r();
        b(B, r2);
        throw r2;
    }
}
