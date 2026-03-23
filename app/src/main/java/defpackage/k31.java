package defpackage;

import defpackage.q81;
import defpackage.t21;
import defpackage.z70;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class k31 implements t21, xz, kt1 {
    private static final AtomicReferenceFieldUpdater m = AtomicReferenceFieldUpdater.newUpdater(k31.class, Object.class, "_state");
    private static final AtomicReferenceFieldUpdater n = AtomicReferenceFieldUpdater.newUpdater(k31.class, Object.class, "_parentHandle");
    private volatile Object _parentHandle;
    private volatile Object _state;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class a extends xi {
        private final k31 u;

        public a(n70 n70Var, k31 k31Var) {
            super(n70Var, 1);
            this.u = k31Var;
        }

        @Override // defpackage.xi
        protected String K() {
            return "AwaitContinuation";
        }

        @Override // defpackage.xi
        public Throwable x(t21 t21Var) {
            Throwable f;
            Object n0 = this.u.n0();
            return (!(n0 instanceof c) || (f = ((c) n0).f()) == null) ? n0 instanceof f30 ? ((f30) n0).a : t21Var.r() : f;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class b extends f31 {
        private final k31 q;
        private final c r;
        private final wz s;
        private final Object t;

        public b(k31 k31Var, c cVar, wz wzVar, Object obj) {
            this.q = k31Var;
            this.r = cVar;
            this.s = wzVar;
            this.t = obj;
        }

        @Override // defpackage.lr0
        public /* bridge */ /* synthetic */ Object g(Object obj) {
            z((Throwable) obj);
            return qu2.a;
        }

        @Override // defpackage.h30
        public void z(Throwable th) {
            this.q.Z(this.r, this.s, this.t);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class c implements iy0 {
        private static final AtomicIntegerFieldUpdater n = AtomicIntegerFieldUpdater.newUpdater(c.class, "_isCompleting");
        private static final AtomicReferenceFieldUpdater o = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_rootCause");
        private static final AtomicReferenceFieldUpdater p = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_exceptionsHolder");
        private volatile Object _exceptionsHolder;
        private volatile int _isCompleting;
        private volatile Object _rootCause;
        private final co1 m;

        public c(co1 co1Var, boolean z, Throwable th) {
            this.m = co1Var;
            this._isCompleting = z ? 1 : 0;
            this._rootCause = th;
        }

        private final ArrayList c() {
            return new ArrayList(4);
        }

        private final Object d() {
            return p.get(this);
        }

        private final void l(Object obj) {
            p.set(this, obj);
        }

        @Override // defpackage.iy0
        public boolean a() {
            return f() == null;
        }

        public final void b(Throwable th) {
            Throwable f = f();
            if (f == null) {
                m(th);
                return;
            }
            if (th == f) {
                return;
            }
            Object d = d();
            if (d == null) {
                l(th);
                return;
            }
            if (d instanceof Throwable) {
                if (th == d) {
                    return;
                }
                ArrayList c = c();
                c.add(d);
                c.add(th);
                l(c);
                return;
            }
            if (d instanceof ArrayList) {
                ((ArrayList) d).add(th);
                return;
            }
            throw new IllegalStateException(("State is " + d).toString());
        }

        @Override // defpackage.iy0
        public co1 e() {
            return this.m;
        }

        public final Throwable f() {
            return (Throwable) o.get(this);
        }

        public final boolean g() {
            return f() != null;
        }

        public final boolean h() {
            return n.get(this) != 0;
        }

        public final boolean i() {
            qk2 qk2Var;
            Object d = d();
            qk2Var = l31.e;
            return d == qk2Var;
        }

        public final List j(Throwable th) {
            ArrayList arrayList;
            qk2 qk2Var;
            Object d = d();
            if (d == null) {
                arrayList = c();
            } else if (d instanceof Throwable) {
                ArrayList c = c();
                c.add(d);
                arrayList = c;
            } else {
                if (!(d instanceof ArrayList)) {
                    throw new IllegalStateException(("State is " + d).toString());
                }
                arrayList = (ArrayList) d;
            }
            Throwable f = f();
            if (f != null) {
                arrayList.add(0, f);
            }
            if (th != null && !v11.a(th, f)) {
                arrayList.add(th);
            }
            qk2Var = l31.e;
            l(qk2Var);
            return arrayList;
        }

        public final void k(boolean z) {
            n.set(this, z ? 1 : 0);
        }

        public final void m(Throwable th) {
            o.set(this, th);
        }

        public String toString() {
            return "Finishing[cancelling=" + g() + ", completing=" + h() + ", rootCause=" + f() + ", exceptions=" + d() + ", list=" + e() + ']';
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class d extends q81.a {
        final /* synthetic */ k31 d;
        final /* synthetic */ Object e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(q81 q81Var, k31 k31Var, Object obj) {
            super(q81Var);
            this.d = k31Var;
            this.e = obj;
        }

        @Override // defpackage.a9
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public Object d(q81 q81Var) {
            if (this.d.n0() == this.e) {
                return null;
            }
            return p81.a();
        }
    }

    public k31(boolean z) {
        this._state = z ? l31.g : l31.f;
    }

    private final void A0(co1 co1Var, Throwable th) {
        C0(th);
        Object p = co1Var.p();
        v11.c(p, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        i30 i30Var = null;
        for (q81 q81Var = (q81) p; !v11.a(q81Var, co1Var); q81Var = q81Var.s()) {
            if (q81Var instanceof v21) {
                f31 f31Var = (f31) q81Var;
                try {
                    f31Var.z(th);
                } catch (Throwable th2) {
                    if (i30Var != null) {
                        ak0.a(i30Var, th2);
                    } else {
                        i30Var = new i30("Exception in completion handler " + f31Var + " for " + this, th2);
                        qu2 qu2Var = qu2.a;
                    }
                }
            }
        }
        if (i30Var != null) {
            p0(i30Var);
        }
        R(th);
    }

    private final void B0(co1 co1Var, Throwable th) {
        Object p = co1Var.p();
        v11.c(p, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        i30 i30Var = null;
        for (q81 q81Var = (q81) p; !v11.a(q81Var, co1Var); q81Var = q81Var.s()) {
            if (q81Var instanceof f31) {
                f31 f31Var = (f31) q81Var;
                try {
                    f31Var.z(th);
                } catch (Throwable th2) {
                    if (i30Var != null) {
                        ak0.a(i30Var, th2);
                    } else {
                        i30Var = new i30("Exception in completion handler " + f31Var + " for " + this, th2);
                        qu2 qu2Var = qu2.a;
                    }
                }
            }
        }
        if (i30Var != null) {
            p0(i30Var);
        }
    }

    private final boolean D(Object obj, co1 co1Var, f31 f31Var) {
        int y;
        d dVar = new d(f31Var, this, obj);
        do {
            y = co1Var.t().y(f31Var, co1Var, dVar);
            if (y == 1) {
                return true;
            }
        } while (y != 2);
        return false;
    }

    private final void E(Throwable th, List list) {
        if (list.size() <= 1) {
            return;
        }
        Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap(list.size()));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Throwable th2 = (Throwable) it.next();
            if (th2 != th && th2 != th && !(th2 instanceof CancellationException) && newSetFromMap.add(th2)) {
                ak0.a(th, th2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [hy0] */
    private final void F0(qh0 qh0Var) {
        co1 co1Var = new co1();
        if (!qh0Var.a()) {
            co1Var = new hy0(co1Var);
        }
        u.a(m, this, qh0Var, co1Var);
    }

    private final void G0(f31 f31Var) {
        f31Var.k(new co1());
        u.a(m, this, f31Var, f31Var.s());
    }

    private final Object H(n70 n70Var) {
        a aVar = new a(w11.b(n70Var), this);
        aVar.D();
        zi.a(aVar, c0(new h52(aVar)));
        Object z = aVar.z();
        if (z == w11.c()) {
            la0.c(n70Var);
        }
        return z;
    }

    private final int J0(Object obj) {
        qh0 qh0Var;
        if (!(obj instanceof qh0)) {
            if (!(obj instanceof hy0)) {
                return 0;
            }
            if (!u.a(m, this, obj, ((hy0) obj).e())) {
                return -1;
            }
            E0();
            return 1;
        }
        if (((qh0) obj).a()) {
            return 0;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m;
        qh0Var = l31.g;
        if (!u.a(atomicReferenceFieldUpdater, this, obj, qh0Var)) {
            return -1;
        }
        E0();
        return 1;
    }

    private final String K0(Object obj) {
        if (!(obj instanceof c)) {
            return obj instanceof iy0 ? ((iy0) obj).a() ? "Active" : "New" : obj instanceof f30 ? "Cancelled" : "Completed";
        }
        c cVar = (c) obj;
        return cVar.g() ? "Cancelling" : cVar.h() ? "Completing" : "Active";
    }

    public static /* synthetic */ CancellationException M0(k31 k31Var, Throwable th, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        return k31Var.L0(th, str);
    }

    private final boolean O0(iy0 iy0Var, Object obj) {
        if (!u.a(m, this, iy0Var, l31.g(obj))) {
            return false;
        }
        C0(null);
        D0(obj);
        Y(iy0Var, obj);
        return true;
    }

    private final boolean P0(iy0 iy0Var, Throwable th) {
        co1 l0 = l0(iy0Var);
        if (l0 == null) {
            return false;
        }
        if (!u.a(m, this, iy0Var, new c(l0, false, th))) {
            return false;
        }
        A0(l0, th);
        return true;
    }

    private final Object Q(Object obj) {
        qk2 qk2Var;
        Object Q0;
        qk2 qk2Var2;
        do {
            Object n0 = n0();
            if (!(n0 instanceof iy0) || ((n0 instanceof c) && ((c) n0).h())) {
                qk2Var = l31.a;
                return qk2Var;
            }
            Q0 = Q0(n0, new f30(e0(obj), false, 2, null));
            qk2Var2 = l31.c;
        } while (Q0 == qk2Var2);
        return Q0;
    }

    private final Object Q0(Object obj, Object obj2) {
        qk2 qk2Var;
        qk2 qk2Var2;
        if (!(obj instanceof iy0)) {
            qk2Var2 = l31.a;
            return qk2Var2;
        }
        if ((!(obj instanceof qh0) && !(obj instanceof f31)) || (obj instanceof wz) || (obj2 instanceof f30)) {
            return R0((iy0) obj, obj2);
        }
        if (O0((iy0) obj, obj2)) {
            return obj2;
        }
        qk2Var = l31.c;
        return qk2Var;
    }

    private final boolean R(Throwable th) {
        if (r0()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        vz m0 = m0();
        return (m0 == null || m0 == eo1.m) ? z : m0.d(th) || z;
    }

    private final Object R0(iy0 iy0Var, Object obj) {
        qk2 qk2Var;
        qk2 qk2Var2;
        qk2 qk2Var3;
        co1 l0 = l0(iy0Var);
        if (l0 == null) {
            qk2Var3 = l31.c;
            return qk2Var3;
        }
        c cVar = iy0Var instanceof c ? (c) iy0Var : null;
        if (cVar == null) {
            cVar = new c(l0, false, null);
        }
        p32 p32Var = new p32();
        synchronized (cVar) {
            if (cVar.h()) {
                qk2Var2 = l31.a;
                return qk2Var2;
            }
            cVar.k(true);
            if (cVar != iy0Var && !u.a(m, this, iy0Var, cVar)) {
                qk2Var = l31.c;
                return qk2Var;
            }
            boolean g = cVar.g();
            f30 f30Var = obj instanceof f30 ? (f30) obj : null;
            if (f30Var != null) {
                cVar.b(f30Var.a);
            }
            Throwable f = g ? null : cVar.f();
            p32Var.m = f;
            qu2 qu2Var = qu2.a;
            if (f != null) {
                A0(l0, f);
            }
            wz g0 = g0(iy0Var);
            return (g0 == null || !S0(cVar, g0, obj)) ? f0(cVar, obj) : l31.b;
        }
    }

    private final boolean S0(c cVar, wz wzVar, Object obj) {
        while (t21.a.d(wzVar.q, false, false, new b(this, cVar, wzVar, obj), 1, null) == eo1.m) {
            wzVar = z0(wzVar);
            if (wzVar == null) {
                return false;
            }
        }
        return true;
    }

    private final void Y(iy0 iy0Var, Object obj) {
        vz m0 = m0();
        if (m0 != null) {
            m0.h();
            I0(eo1.m);
        }
        f30 f30Var = obj instanceof f30 ? (f30) obj : null;
        Throwable th = f30Var != null ? f30Var.a : null;
        if (!(iy0Var instanceof f31)) {
            co1 e = iy0Var.e();
            if (e != null) {
                B0(e, th);
                return;
            }
            return;
        }
        try {
            ((f31) iy0Var).z(th);
        } catch (Throwable th2) {
            p0(new i30("Exception in completion handler " + iy0Var + " for " + this, th2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Z(c cVar, wz wzVar, Object obj) {
        wz z0 = z0(wzVar);
        if (z0 == null || !S0(cVar, z0, obj)) {
            F(f0(cVar, obj));
        }
    }

    private final Throwable e0(Object obj) {
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th = (Throwable) obj;
            return th == null ? new u21(T(), null, this) : th;
        }
        v11.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        return ((kt1) obj).S();
    }

    private final Object f0(c cVar, Object obj) {
        boolean g;
        Throwable i0;
        f30 f30Var = obj instanceof f30 ? (f30) obj : null;
        Throwable th = f30Var != null ? f30Var.a : null;
        synchronized (cVar) {
            g = cVar.g();
            List j = cVar.j(th);
            i0 = i0(cVar, j);
            if (i0 != null) {
                E(i0, j);
            }
        }
        if (i0 != null && i0 != th) {
            obj = new f30(i0, false, 2, null);
        }
        if (i0 != null && (R(i0) || o0(i0))) {
            v11.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            ((f30) obj).b();
        }
        if (!g) {
            C0(i0);
        }
        D0(obj);
        u.a(m, this, cVar, l31.g(obj));
        Y(cVar, obj);
        return obj;
    }

    private final wz g0(iy0 iy0Var) {
        wz wzVar = iy0Var instanceof wz ? (wz) iy0Var : null;
        if (wzVar != null) {
            return wzVar;
        }
        co1 e = iy0Var.e();
        if (e != null) {
            return z0(e);
        }
        return null;
    }

    private final Throwable h0(Object obj) {
        f30 f30Var = obj instanceof f30 ? (f30) obj : null;
        if (f30Var != null) {
            return f30Var.a;
        }
        return null;
    }

    private final Throwable i0(c cVar, List list) {
        Object obj = null;
        if (list.isEmpty()) {
            if (cVar.g()) {
                return new u21(T(), null, this);
            }
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (!(((Throwable) next) instanceof CancellationException)) {
                obj = next;
                break;
            }
        }
        Throwable th = (Throwable) obj;
        return th != null ? th : (Throwable) list.get(0);
    }

    private final co1 l0(iy0 iy0Var) {
        co1 e = iy0Var.e();
        if (e != null) {
            return e;
        }
        if (iy0Var instanceof qh0) {
            return new co1();
        }
        if (iy0Var instanceof f31) {
            G0((f31) iy0Var);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + iy0Var).toString());
    }

    private final boolean s0() {
        Object n0;
        do {
            n0 = n0();
            if (!(n0 instanceof iy0)) {
                return false;
            }
        } while (J0(n0) < 0);
        return true;
    }

    private final Object t0(n70 n70Var) {
        xi xiVar = new xi(w11.b(n70Var), 1);
        xiVar.D();
        zi.a(xiVar, c0(new i52(xiVar)));
        Object z = xiVar.z();
        if (z == w11.c()) {
            la0.c(n70Var);
        }
        return z == w11.c() ? z : qu2.a;
    }

    private final Object u0(Object obj) {
        qk2 qk2Var;
        qk2 qk2Var2;
        qk2 qk2Var3;
        qk2 qk2Var4;
        qk2 qk2Var5;
        qk2 qk2Var6;
        Throwable th = null;
        while (true) {
            Object n0 = n0();
            if (n0 instanceof c) {
                synchronized (n0) {
                    if (((c) n0).i()) {
                        qk2Var2 = l31.d;
                        return qk2Var2;
                    }
                    boolean g = ((c) n0).g();
                    if (obj != null || !g) {
                        if (th == null) {
                            th = e0(obj);
                        }
                        ((c) n0).b(th);
                    }
                    Throwable f = g ? null : ((c) n0).f();
                    if (f != null) {
                        A0(((c) n0).e(), f);
                    }
                    qk2Var = l31.a;
                    return qk2Var;
                }
            }
            if (!(n0 instanceof iy0)) {
                qk2Var3 = l31.d;
                return qk2Var3;
            }
            if (th == null) {
                th = e0(obj);
            }
            iy0 iy0Var = (iy0) n0;
            if (!iy0Var.a()) {
                Object Q0 = Q0(n0, new f30(th, false, 2, null));
                qk2Var5 = l31.a;
                if (Q0 == qk2Var5) {
                    throw new IllegalStateException(("Cannot happen in " + n0).toString());
                }
                qk2Var6 = l31.c;
                if (Q0 != qk2Var6) {
                    return Q0;
                }
            } else if (P0(iy0Var, th)) {
                qk2Var4 = l31.a;
                return qk2Var4;
            }
        }
    }

    private final f31 x0(lr0 lr0Var, boolean z) {
        f31 f31Var;
        if (z) {
            f31Var = lr0Var instanceof v21 ? (v21) lr0Var : null;
            if (f31Var == null) {
                f31Var = new i21(lr0Var);
            }
        } else {
            f31Var = lr0Var instanceof f31 ? (f31) lr0Var : null;
            if (f31Var == null) {
                f31Var = new j21(lr0Var);
            }
        }
        f31Var.B(this);
        return f31Var;
    }

    private final wz z0(q81 q81Var) {
        while (q81Var.u()) {
            q81Var = q81Var.t();
        }
        while (true) {
            q81Var = q81Var.s();
            if (!q81Var.u()) {
                if (q81Var instanceof wz) {
                    return (wz) q81Var;
                }
                if (q81Var instanceof co1) {
                    return null;
                }
            }
        }
    }

    protected final Object G(n70 n70Var) {
        Object n0;
        do {
            n0 = n0();
            if (!(n0 instanceof iy0)) {
                if (n0 instanceof f30) {
                    throw ((f30) n0).a;
                }
                return l31.h(n0);
            }
        } while (J0(n0) < 0);
        return H(n70Var);
    }

    public final void H0(f31 f31Var) {
        Object n0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        qh0 qh0Var;
        do {
            n0 = n0();
            if (!(n0 instanceof f31)) {
                if (!(n0 instanceof iy0) || ((iy0) n0).e() == null) {
                    return;
                }
                f31Var.v();
                return;
            }
            if (n0 != f31Var) {
                return;
            }
            atomicReferenceFieldUpdater = m;
            qh0Var = l31.g;
        } while (!u.a(atomicReferenceFieldUpdater, this, n0, qh0Var));
    }

    public final void I0(vz vzVar) {
        n.set(this, vzVar);
    }

    public final boolean J(Throwable th) {
        return K(th);
    }

    public final boolean K(Object obj) {
        Object obj2;
        qk2 qk2Var;
        qk2 qk2Var2;
        qk2 qk2Var3;
        obj2 = l31.a;
        if (k0() && (obj2 = Q(obj)) == l31.b) {
            return true;
        }
        qk2Var = l31.a;
        if (obj2 == qk2Var) {
            obj2 = u0(obj);
        }
        qk2Var2 = l31.a;
        if (obj2 == qk2Var2 || obj2 == l31.b) {
            return true;
        }
        qk2Var3 = l31.d;
        if (obj2 == qk2Var3) {
            return false;
        }
        F(obj2);
        return true;
    }

    protected final CancellationException L0(Throwable th, String str) {
        CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        if (cancellationException == null) {
            if (str == null) {
                str = T();
            }
            cancellationException = new u21(str, th, this);
        }
        return cancellationException;
    }

    @Override // defpackage.xz
    public final void M(kt1 kt1Var) {
        K(kt1Var);
    }

    @Override // defpackage.z70
    public z70 N(z70 z70Var) {
        return t21.a.f(this, z70Var);
    }

    public final String N0() {
        return y0() + '{' + K0(n0()) + '}';
    }

    public void O(Throwable th) {
        K(th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Throwable] */
    @Override // defpackage.kt1
    public CancellationException S() {
        CancellationException cancellationException;
        Object n0 = n0();
        if (n0 instanceof c) {
            cancellationException = ((c) n0).f();
        } else if (n0 instanceof f30) {
            cancellationException = ((f30) n0).a;
        } else {
            if (n0 instanceof iy0) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + n0).toString());
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        if (cancellationException2 != null) {
            return cancellationException2;
        }
        return new u21("Parent job is " + K0(n0), cancellationException, this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String T() {
        return "Job was cancelled";
    }

    public boolean U(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return K(th) && j0();
    }

    @Override // defpackage.t21
    public boolean a() {
        Object n0 = n0();
        return (n0 instanceof iy0) && ((iy0) n0).a();
    }

    @Override // defpackage.t21
    public final boolean a0() {
        return !(n0() instanceof iy0);
    }

    @Override // z70.b, defpackage.z70
    public z70.b b(z70.c cVar) {
        return t21.a.c(this, cVar);
    }

    @Override // defpackage.t21
    public final vz b0(xz xzVar) {
        ke0 d2 = t21.a.d(this, true, false, new wz(xzVar), 2, null);
        v11.c(d2, "null cannot be cast to non-null type kotlinx.coroutines.ChildHandle");
        return (vz) d2;
    }

    @Override // defpackage.t21
    public void c(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new u21(T(), null, this);
        }
        O(cancellationException);
    }

    @Override // defpackage.t21
    public final ke0 c0(lr0 lr0Var) {
        return g(false, true, lr0Var);
    }

    @Override // defpackage.t21
    public final ke0 g(boolean z, boolean z2, lr0 lr0Var) {
        f31 x0 = x0(lr0Var, z);
        while (true) {
            Object n0 = n0();
            if (n0 instanceof qh0) {
                qh0 qh0Var = (qh0) n0;
                if (!qh0Var.a()) {
                    F0(qh0Var);
                } else if (u.a(m, this, n0, x0)) {
                    break;
                }
            } else {
                if (!(n0 instanceof iy0)) {
                    if (z2) {
                        f30 f30Var = n0 instanceof f30 ? (f30) n0 : null;
                        lr0Var.g(f30Var != null ? f30Var.a : null);
                    }
                    return eo1.m;
                }
                co1 e = ((iy0) n0).e();
                if (e == null) {
                    v11.c(n0, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    G0((f31) n0);
                } else {
                    ke0 ke0Var = eo1.m;
                    if (z && (n0 instanceof c)) {
                        synchronized (n0) {
                            try {
                                r3 = ((c) n0).f();
                                if (r3 != null) {
                                    if ((lr0Var instanceof wz) && !((c) n0).h()) {
                                    }
                                    qu2 qu2Var = qu2.a;
                                }
                                if (D(n0, e, x0)) {
                                    if (r3 == null) {
                                        return x0;
                                    }
                                    ke0Var = x0;
                                    qu2 qu2Var2 = qu2.a;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    if (r3 != null) {
                        if (z2) {
                            lr0Var.g(r3);
                        }
                        return ke0Var;
                    }
                    if (D(n0, e, x0)) {
                        break;
                    }
                }
            }
        }
        return x0;
    }

    @Override // z70.b
    public final z70.c getKey() {
        return t21.d;
    }

    @Override // defpackage.t21
    public t21 getParent() {
        vz m0 = m0();
        if (m0 != null) {
            return m0.getParent();
        }
        return null;
    }

    @Override // defpackage.t21
    public final boolean isCancelled() {
        Object n0 = n0();
        if (n0 instanceof f30) {
            return true;
        }
        return (n0 instanceof c) && ((c) n0).g();
    }

    public boolean j0() {
        return true;
    }

    public boolean k0() {
        return false;
    }

    public final vz m0() {
        return (vz) n.get(this);
    }

    @Override // defpackage.t21
    public final Object n(n70 n70Var) {
        if (s0()) {
            Object t0 = t0(n70Var);
            return t0 == w11.c() ? t0 : qu2.a;
        }
        c31.f(n70Var.e());
        return qu2.a;
    }

    public final Object n0() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof cr1)) {
                return obj;
            }
            ((cr1) obj).a(this);
        }
    }

    protected boolean o0(Throwable th) {
        return false;
    }

    protected final void q0(t21 t21Var) {
        if (t21Var == null) {
            I0(eo1.m);
            return;
        }
        t21Var.start();
        vz b0 = t21Var.b0(this);
        I0(b0);
        if (a0()) {
            b0.h();
            I0(eo1.m);
        }
    }

    @Override // defpackage.t21
    public final CancellationException r() {
        Object n0 = n0();
        if (!(n0 instanceof c)) {
            if (n0 instanceof iy0) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (n0 instanceof f30) {
                return M0(this, ((f30) n0).a, null, 1, null);
            }
            return new u21(ma0.a(this) + " has completed normally", null, this);
        }
        Throwable f = ((c) n0).f();
        if (f != null) {
            CancellationException L0 = L0(f, ma0.a(this) + " is cancelling");
            if (L0 != null) {
                return L0;
            }
        }
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    protected boolean r0() {
        return false;
    }

    @Override // defpackage.z70
    public Object s(Object obj, zr0 zr0Var) {
        return t21.a.b(this, obj, zr0Var);
    }

    @Override // defpackage.t21
    public final boolean start() {
        int J0;
        do {
            J0 = J0(n0());
            if (J0 == 0) {
                return false;
            }
        } while (J0 != 1);
        return true;
    }

    public String toString() {
        return N0() + '@' + ma0.b(this);
    }

    @Override // defpackage.z70
    public z70 v(z70.c cVar) {
        return t21.a.e(this, cVar);
    }

    public final boolean v0(Object obj) {
        Object Q0;
        qk2 qk2Var;
        qk2 qk2Var2;
        do {
            Q0 = Q0(n0(), obj);
            qk2Var = l31.a;
            if (Q0 == qk2Var) {
                return false;
            }
            if (Q0 == l31.b) {
                return true;
            }
            qk2Var2 = l31.c;
        } while (Q0 == qk2Var2);
        F(Q0);
        return true;
    }

    public final Object w0(Object obj) {
        Object Q0;
        qk2 qk2Var;
        qk2 qk2Var2;
        do {
            Q0 = Q0(n0(), obj);
            qk2Var = l31.a;
            if (Q0 == qk2Var) {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + obj, h0(obj));
            }
            qk2Var2 = l31.c;
        } while (Q0 == qk2Var2);
        return Q0;
    }

    public String y0() {
        return ma0.a(this);
    }

    protected void E0() {
    }

    protected void C0(Throwable th) {
    }

    protected void D0(Object obj) {
    }

    protected void F(Object obj) {
    }

    public void p0(Throwable th) {
        throw th;
    }
}
