package defpackage;

import defpackage.ej;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class oj extends ag0 implements mj, z90, nd3 {
    private static final /* synthetic */ AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(oj.class, "_decisionAndIndex$volatile");
    private static final /* synthetic */ AtomicReferenceFieldUpdater s = AtomicReferenceFieldUpdater.newUpdater(oj.class, Object.class, "_state$volatile");
    private static final /* synthetic */ AtomicReferenceFieldUpdater t = AtomicReferenceFieldUpdater.newUpdater(oj.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    private final s80 p;
    private final f90 q;

    public oj(s80 s80Var, int i) {
        super(i);
        this.p = s80Var;
        this.q = s80Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = i2.a;
    }

    private final String A() {
        Object z = z();
        return z instanceof ew1 ? "Active" : z instanceof tj ? "Cancelled" : "Completed";
    }

    private final og0 F() {
        p71 p71Var = (p71) getContext().c(p71.d);
        if (p71Var == null) {
            return null;
        }
        og0 i = y71.i(p71Var, false, new m00(this), 1, null);
        x.a(t, this, null, i);
        return i;
    }

    private final void G(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = s;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof i2) {
                if (x.a(s, this, obj2, obj)) {
                    return;
                }
            } else if ((obj2 instanceof ej) || (obj2 instanceof ql2)) {
                K(obj, obj2);
            } else {
                if (obj2 instanceof f40) {
                    f40 f40Var = (f40) obj2;
                    if (!f40Var.c()) {
                        K(obj, obj2);
                    }
                    if (obj2 instanceof tj) {
                        Throwable th = f40Var.a;
                        if (obj instanceof ej) {
                            m((ej) obj, th);
                            return;
                        } else {
                            k61.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                            q((ql2) obj, th);
                            return;
                        }
                    }
                    return;
                }
                if (obj2 instanceof d40) {
                    d40 d40Var = (d40) obj2;
                    if (d40Var.b != null) {
                        K(obj, obj2);
                    }
                    if (obj instanceof ql2) {
                        return;
                    }
                    k61.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    ej ejVar = (ej) obj;
                    if (d40Var.c()) {
                        m(ejVar, d40Var.e);
                        return;
                    } else {
                        if (x.a(s, this, obj2, d40.b(d40Var, null, ejVar, null, null, null, 29, null))) {
                            return;
                        }
                    }
                } else {
                    if (obj instanceof ql2) {
                        return;
                    }
                    k61.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    if (x.a(s, this, obj2, new d40(obj2, (ej) obj, null, null, null, 28, null))) {
                        return;
                    }
                }
            }
        }
    }

    private final boolean J() {
        if (!bg0.c(this.o)) {
            return false;
        }
        s80 s80Var = this.p;
        k61.c(s80Var, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((xf0) s80Var).r();
    }

    private final void K(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 Q(nv0 nv0Var, Throwable th, Object obj, f90 f90Var) {
        nv0Var.invoke(th);
        return b83.a;
    }

    public static /* synthetic */ void S(oj ojVar, Object obj, int i, dw0 dw0Var, int i2, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
        }
        if ((i2 & 4) != 0) {
            dw0Var = null;
        }
        ojVar.R(obj, i, dw0Var);
    }

    private final Object T(ew1 ew1Var, Object obj, int i, dw0 dw0Var, Object obj2) {
        if (obj instanceof f40) {
            return obj;
        }
        if ((bg0.b(i) || obj2 != null) && !(dw0Var == null && !(ew1Var instanceof ej) && obj2 == null)) {
            return new d40(obj, ew1Var instanceof ej ? (ej) ew1Var : null, dw0Var, obj2, null, 16, null);
        }
        return obj;
    }

    private final boolean U() {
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

    private final sw2 V(Object obj, Object obj2, dw0 dw0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = s;
        while (true) {
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (!(obj3 instanceof ew1)) {
                Object obj4 = obj2;
                if ((obj3 instanceof d40) && obj4 != null && ((d40) obj3).d == obj4) {
                    return pj.a;
                }
                return null;
            }
            Object obj5 = obj;
            Object obj6 = obj2;
            dw0 dw0Var2 = dw0Var;
            if (x.a(s, this, obj3, T((ew1) obj3, obj5, this.o, dw0Var2, obj6))) {
                t();
                return pj.a;
            }
            obj = obj5;
            dw0Var = dw0Var2;
            obj2 = obj6;
        }
    }

    private final boolean W() {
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

    private final void q(ql2 ql2Var, Throwable th) {
        int i = r.get(this) & 536870911;
        if (i == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            ql2Var.s(i, th, getContext());
        } catch (Throwable th2) {
            q90.a(getContext(), new g40("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    private final boolean r(Throwable th) {
        if (!J()) {
            return false;
        }
        s80 s80Var = this.p;
        k61.c(s80Var, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((xf0) s80Var).s(th);
    }

    private final void t() {
        if (J()) {
            return;
        }
        s();
    }

    private final void u(int i) {
        if (U()) {
            return;
        }
        bg0.a(this, i);
    }

    private final og0 w() {
        return (og0) t.get(this);
    }

    public void E() {
        og0 F = F();
        if (F != null && I()) {
            F.f();
            t.set(this, bw1.m);
        }
    }

    public final void H(ej ejVar) {
        G(ejVar);
    }

    public boolean I() {
        return !(z() instanceof ew1);
    }

    protected String L() {
        return "CancellableContinuation";
    }

    public final void M(Throwable th) {
        if (r(th)) {
            return;
        }
        p(th);
        t();
    }

    public final void N() {
        Throwable u;
        s80 s80Var = this.p;
        xf0 xf0Var = s80Var instanceof xf0 ? (xf0) s80Var : null;
        if (xf0Var == null || (u = xf0Var.u(this)) == null) {
            return;
        }
        s();
        p(u);
    }

    public final boolean O() {
        Object obj = s.get(this);
        if ((obj instanceof d40) && ((d40) obj).d != null) {
            s();
            return false;
        }
        r.set(this, 536870911);
        s.set(this, i2.a);
        return true;
    }

    public void P(Object obj, final nv0 nv0Var) {
        R(obj, this.o, nv0Var != null ? new dw0() { // from class: nj
            @Override // defpackage.dw0
            public final Object b(Object obj2, Object obj3, Object obj4) {
                b83 Q;
                Q = oj.Q(nv0.this, (Throwable) obj2, obj3, (f90) obj4);
                return Q;
            }
        } : null);
    }

    public final void R(Object obj, int i, dw0 dw0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = s;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof ew1)) {
                Object obj3 = obj;
                dw0 dw0Var2 = dw0Var;
                if (obj2 instanceof tj) {
                    tj tjVar = (tj) obj2;
                    if (tjVar.e()) {
                        if (dw0Var2 != null) {
                            o(dw0Var2, tjVar.a, obj3);
                            return;
                        }
                        return;
                    }
                }
                l(obj3);
                throw new r91();
            }
            Object obj4 = obj;
            int i2 = i;
            dw0 dw0Var3 = dw0Var;
            if (x.a(s, this, obj2, T((ew1) obj2, obj4, i2, dw0Var3, null))) {
                t();
                u(i2);
                return;
            } else {
                obj = obj4;
                i = i2;
                dw0Var = dw0Var3;
            }
        }
    }

    @Override // defpackage.nd3
    public void a(ql2 ql2Var, int i) {
        int i2;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = r;
        do {
            i2 = atomicIntegerFieldUpdater.get(this);
            if ((i2 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, ((i2 >> 29) << 29) + i));
        G(ql2Var);
    }

    @Override // defpackage.ag0
    public void b(Object obj, Throwable th) {
        Throwable th2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = s;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof ew1) {
                throw new IllegalStateException("Not completed");
            }
            if (obj2 instanceof f40) {
                return;
            }
            if (obj2 instanceof d40) {
                d40 d40Var = (d40) obj2;
                if (d40Var.c()) {
                    throw new IllegalStateException("Must be called at most once");
                }
                Throwable th3 = th;
                th2 = th3;
                if (x.a(s, this, obj2, d40.b(d40Var, null, null, null, null, th3, 15, null))) {
                    d40Var.d(this, th2);
                    return;
                }
            } else {
                th2 = th;
                if (x.a(s, this, obj2, new d40(obj2, null, null, null, th2, 14, null))) {
                    return;
                }
            }
            th = th2;
        }
    }

    @Override // defpackage.ag0
    public final s80 c() {
        return this.p;
    }

    @Override // defpackage.ag0
    public Throwable d(Object obj) {
        Throwable d = super.d(obj);
        if (d != null) {
            return d;
        }
        return null;
    }

    @Override // defpackage.ag0
    public Object e(Object obj) {
        return obj instanceof d40 ? ((d40) obj).a : obj;
    }

    @Override // defpackage.mj
    public void f(nv0 nv0Var) {
        qj.c(this, new ej.a(nv0Var));
    }

    @Override // defpackage.z90
    public z90 getCallerFrame() {
        s80 s80Var = this.p;
        if (s80Var instanceof z90) {
            return (z90) s80Var;
        }
        return null;
    }

    @Override // defpackage.s80
    public f90 getContext() {
        return this.q;
    }

    @Override // defpackage.ag0
    public Object h() {
        return z();
    }

    @Override // defpackage.mj
    public void i(m90 m90Var, Object obj) {
        s80 s80Var = this.p;
        xf0 xf0Var = s80Var instanceof xf0 ? (xf0) s80Var : null;
        S(this, obj, (xf0Var != null ? xf0Var.p : null) == m90Var ? 4 : this.o, null, 4, null);
    }

    @Override // defpackage.mj
    public Object k(Object obj, Object obj2, dw0 dw0Var) {
        return V(obj, obj2, dw0Var);
    }

    public final void m(ej ejVar, Throwable th) {
        try {
            ejVar.a(th);
        } catch (Throwable th2) {
            q90.a(getContext(), new g40("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    @Override // defpackage.mj
    public void n(Object obj, dw0 dw0Var) {
        R(obj, this.o, dw0Var);
    }

    public final void o(dw0 dw0Var, Throwable th, Object obj) {
        try {
            dw0Var.b(th, obj, getContext());
        } catch (Throwable th2) {
            q90.a(getContext(), new g40("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    @Override // defpackage.mj
    public boolean p(Throwable th) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = s;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof ew1)) {
                return false;
            }
        } while (!x.a(s, this, obj, new tj(this, th, (obj instanceof ej) || (obj instanceof ql2))));
        ew1 ew1Var = (ew1) obj;
        if (ew1Var instanceof ej) {
            m((ej) obj, th);
        } else if (ew1Var instanceof ql2) {
            q((ql2) obj, th);
        }
        t();
        u(this.o);
        return true;
    }

    @Override // defpackage.s80
    public void resumeWith(Object obj) {
        S(this, h40.c(obj, this), this.o, null, 4, null);
    }

    public final void s() {
        og0 w = w();
        if (w == null) {
            return;
        }
        w.f();
        t.set(this, bw1.m);
    }

    public String toString() {
        return L() + '(' + kc0.c(this.p) + "){" + A() + "}@" + kc0.b(this);
    }

    public Throwable v(p71 p71Var) {
        return p71Var.v();
    }

    public final Object x() {
        p71 p71Var;
        boolean J = J();
        if (W()) {
            if (w() == null) {
                F();
            }
            if (J) {
                N();
            }
            return l61.e();
        }
        if (J) {
            N();
        }
        Object z = z();
        if (z instanceof f40) {
            throw ((f40) z).a;
        }
        if (!bg0.b(this.o) || (p71Var = (p71) getContext().c(p71.d)) == null || p71Var.b()) {
            return e(z);
        }
        CancellationException v = p71Var.v();
        b(z, v);
        throw v;
    }

    @Override // defpackage.mj
    public void y(Object obj) {
        u(this.o);
    }

    public final Object z() {
        return s.get(this);
    }
}
