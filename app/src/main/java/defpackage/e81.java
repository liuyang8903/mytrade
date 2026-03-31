package defpackage;

import defpackage.f90;
import defpackage.p71;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class e81 implements p71, p00, k12 {
    private static final /* synthetic */ AtomicReferenceFieldUpdater m = AtomicReferenceFieldUpdater.newUpdater(e81.class, Object.class, "_state$volatile");
    private static final /* synthetic */ AtomicReferenceFieldUpdater n = AtomicReferenceFieldUpdater.newUpdater(e81.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class a extends oj {
        private final e81 u;

        public a(s80 s80Var, e81 e81Var) {
            super(s80Var, 1);
            this.u = e81Var;
        }

        @Override // defpackage.oj
        protected String L() {
            return "AwaitContinuation";
        }

        @Override // defpackage.oj
        public Throwable v(p71 p71Var) {
            Throwable f;
            Object n0 = this.u.n0();
            return (!(n0 instanceof c) || (f = ((c) n0).f()) == null) ? n0 instanceof f40 ? ((f40) n0).a : p71Var.v() : f;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class b extends z71 {
        private final e81 q;
        private final c r;
        private final o00 s;
        private final Object t;

        public b(e81 e81Var, c cVar, o00 o00Var, Object obj) {
            this.q = e81Var;
            this.r = cVar;
            this.s = o00Var;
            this.t = obj;
        }

        @Override // defpackage.z71
        public boolean w() {
            return false;
        }

        @Override // defpackage.z71
        public void x(Throwable th) {
            this.q.Q(this.r, this.s, this.t);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class c implements s21 {
        private static final /* synthetic */ AtomicIntegerFieldUpdater n = AtomicIntegerFieldUpdater.newUpdater(c.class, "_isCompleting$volatile");
        private static final /* synthetic */ AtomicReferenceFieldUpdater o = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_rootCause$volatile");
        private static final /* synthetic */ AtomicReferenceFieldUpdater p = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_exceptionsHolder$volatile");
        private volatile /* synthetic */ Object _exceptionsHolder$volatile;
        private volatile /* synthetic */ int _isCompleting$volatile;
        private volatile /* synthetic */ Object _rootCause$volatile;
        private final zv1 m;

        public c(zv1 zv1Var, boolean z, Throwable th) {
            this.m = zv1Var;
            this._isCompleting$volatile = z ? 1 : 0;
            this._rootCause$volatile = th;
        }

        private final ArrayList d() {
            return new ArrayList(4);
        }

        private final Object e() {
            return p.get(this);
        }

        private final void o(Object obj) {
            p.set(this, obj);
        }

        public final void a(Throwable th) {
            Throwable f = f();
            if (f == null) {
                p(th);
                return;
            }
            if (th == f) {
                return;
            }
            Object e = e();
            if (e == null) {
                o(th);
                return;
            }
            if (e instanceof Throwable) {
                if (th == e) {
                    return;
                }
                ArrayList d = d();
                d.add(e);
                d.add(th);
                o(d);
                return;
            }
            if (e instanceof ArrayList) {
                ((ArrayList) e).add(th);
                return;
            }
            throw new IllegalStateException(("State is " + e).toString());
        }

        @Override // defpackage.s21
        public boolean b() {
            return f() == null;
        }

        @Override // defpackage.s21
        public zv1 c() {
            return this.m;
        }

        public final Throwable f() {
            return (Throwable) o.get(this);
        }

        public final boolean j() {
            return f() != null;
        }

        public final boolean k() {
            return n.get(this) != 0;
        }

        public final boolean l() {
            sw2 sw2Var;
            Object e = e();
            sw2Var = f81.e;
            return e == sw2Var;
        }

        public final List m(Throwable th) {
            ArrayList arrayList;
            sw2 sw2Var;
            Object e = e();
            if (e == null) {
                arrayList = d();
            } else if (e instanceof Throwable) {
                ArrayList d = d();
                d.add(e);
                arrayList = d;
            } else {
                if (!(e instanceof ArrayList)) {
                    throw new IllegalStateException(("State is " + e).toString());
                }
                arrayList = (ArrayList) e;
            }
            Throwable f = f();
            if (f != null) {
                arrayList.add(0, f);
            }
            if (th != null && !k61.a(th, f)) {
                arrayList.add(th);
            }
            sw2Var = f81.e;
            o(sw2Var);
            return arrayList;
        }

        public final void n(boolean z) {
            n.set(this, z ? 1 : 0);
        }

        public final void p(Throwable th) {
            o.set(this, th);
        }

        public String toString() {
            return "Finishing[cancelling=" + j() + ", completing=" + k() + ", rootCause=" + f() + ", exceptions=" + e() + ", list=" + c() + ']';
        }
    }

    public e81(boolean z) {
        this._state$volatile = z ? f81.g : f81.f;
    }

    private final o00 B0(sd1 sd1Var) {
        while (sd1Var.r()) {
            sd1Var = sd1Var.n();
        }
        while (true) {
            sd1Var = sd1Var.m();
            if (!sd1Var.r()) {
                if (sd1Var instanceof o00) {
                    return (o00) sd1Var;
                }
                if (sd1Var instanceof zv1) {
                    return null;
                }
            }
        }
    }

    private final void C0(zv1 zv1Var, Throwable th) {
        E0(th);
        zv1Var.h(4);
        Object l = zv1Var.l();
        k61.c(l, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        g40 g40Var = null;
        for (sd1 sd1Var = (sd1) l; !k61.a(sd1Var, zv1Var); sd1Var = sd1Var.m()) {
            if ((sd1Var instanceof z71) && ((z71) sd1Var).w()) {
                try {
                    ((z71) sd1Var).x(th);
                } catch (Throwable th2) {
                    if (g40Var != null) {
                        nm0.a(g40Var, th2);
                    } else {
                        g40Var = new g40("Exception in completion handler " + sd1Var + " for " + this, th2);
                        b83 b83Var = b83.a;
                    }
                }
            }
        }
        if (g40Var != null) {
            r0(g40Var);
        }
        M(th);
    }

    private final void D(Throwable th, List list) {
        if (list.size() <= 1) {
            return;
        }
        Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap(list.size()));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Throwable th2 = (Throwable) it.next();
            if (th2 != th && th2 != th && !(th2 instanceof CancellationException) && newSetFromMap.add(th2)) {
                nm0.a(th, th2);
            }
        }
    }

    private final void D0(zv1 zv1Var, Throwable th) {
        zv1Var.h(1);
        Object l = zv1Var.l();
        k61.c(l, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        g40 g40Var = null;
        for (sd1 sd1Var = (sd1) l; !k61.a(sd1Var, zv1Var); sd1Var = sd1Var.m()) {
            if (sd1Var instanceof z71) {
                try {
                    ((z71) sd1Var).x(th);
                } catch (Throwable th2) {
                    if (g40Var != null) {
                        nm0.a(g40Var, th2);
                    } else {
                        g40Var = new g40("Exception in completion handler " + sd1Var + " for " + this, th2);
                        b83 b83Var = b83.a;
                    }
                }
            }
        }
        if (g40Var != null) {
            r0(g40Var);
        }
    }

    private final Object H(s80 s80Var) {
        a aVar = new a(l61.c(s80Var), this);
        aVar.E();
        qj.a(aVar, y71.i(this, false, new cf2(aVar), 1, null));
        Object x = aVar.x();
        if (x == l61.e()) {
            jc0.c(s80Var);
        }
        return x;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [r21] */
    private final void H0(dk0 dk0Var) {
        zv1 zv1Var = new zv1();
        if (!dk0Var.b()) {
            zv1Var = new r21(zv1Var);
        }
        x.a(m, this, dk0Var, zv1Var);
    }

    private final void I0(z71 z71Var) {
        z71Var.g(new zv1());
        x.a(m, this, z71Var, z71Var.m());
    }

    private final Object L(Object obj) {
        sw2 sw2Var;
        Object S0;
        sw2 sw2Var2;
        do {
            Object n0 = n0();
            if (!(n0 instanceof s21) || ((n0 instanceof c) && ((c) n0).k())) {
                sw2Var = f81.a;
                return sw2Var;
            }
            S0 = S0(n0, new f40(W(obj), false, 2, null));
            sw2Var2 = f81.c;
        } while (S0 == sw2Var2);
        return S0;
    }

    private final int L0(Object obj) {
        dk0 dk0Var;
        if (!(obj instanceof dk0)) {
            if (!(obj instanceof r21)) {
                return 0;
            }
            if (!x.a(m, this, obj, ((r21) obj).c())) {
                return -1;
            }
            G0();
            return 1;
        }
        if (((dk0) obj).b()) {
            return 0;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m;
        dk0Var = f81.g;
        if (!x.a(atomicReferenceFieldUpdater, this, obj, dk0Var)) {
            return -1;
        }
        G0();
        return 1;
    }

    private final boolean M(Throwable th) {
        if (u0()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        n00 m0 = m0();
        return (m0 == null || m0 == bw1.m) ? z : m0.d(th) || z;
    }

    private final String M0(Object obj) {
        if (!(obj instanceof c)) {
            return obj instanceof s21 ? ((s21) obj).b() ? "Active" : "New" : obj instanceof f40 ? "Cancelled" : "Completed";
        }
        c cVar = (c) obj;
        return cVar.j() ? "Cancelling" : cVar.k() ? "Completing" : "Active";
    }

    public static /* synthetic */ CancellationException O0(e81 e81Var, Throwable th, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        return e81Var.N0(th, str);
    }

    private final void P(s21 s21Var, Object obj) {
        n00 m0 = m0();
        if (m0 != null) {
            m0.f();
            K0(bw1.m);
        }
        f40 f40Var = obj instanceof f40 ? (f40) obj : null;
        Throwable th = f40Var != null ? f40Var.a : null;
        if (!(s21Var instanceof z71)) {
            zv1 c2 = s21Var.c();
            if (c2 != null) {
                D0(c2, th);
                return;
            }
            return;
        }
        try {
            ((z71) s21Var).x(th);
        } catch (Throwable th2) {
            r0(new g40("Exception in completion handler " + s21Var + " for " + this, th2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q(c cVar, o00 o00Var, Object obj) {
        o00 B0 = B0(o00Var);
        if (B0 == null || !U0(cVar, B0, obj)) {
            cVar.c().h(2);
            o00 B02 = B0(o00Var);
            if (B02 == null || !U0(cVar, B02, obj)) {
                F(X(cVar, obj));
            }
        }
    }

    private final boolean Q0(s21 s21Var, Object obj) {
        if (!x.a(m, this, s21Var, f81.g(obj))) {
            return false;
        }
        E0(null);
        F0(obj);
        P(s21Var, obj);
        return true;
    }

    private final boolean R0(s21 s21Var, Throwable th) {
        zv1 k0 = k0(s21Var);
        if (k0 == null) {
            return false;
        }
        if (!x.a(m, this, s21Var, new c(k0, false, th))) {
            return false;
        }
        C0(k0, th);
        return true;
    }

    private final Object S0(Object obj, Object obj2) {
        sw2 sw2Var;
        sw2 sw2Var2;
        if (!(obj instanceof s21)) {
            sw2Var2 = f81.a;
            return sw2Var2;
        }
        if ((!(obj instanceof dk0) && !(obj instanceof z71)) || (obj instanceof o00) || (obj2 instanceof f40)) {
            return T0((s21) obj, obj2);
        }
        if (Q0((s21) obj, obj2)) {
            return obj2;
        }
        sw2Var = f81.c;
        return sw2Var;
    }

    private final Object T0(s21 s21Var, Object obj) {
        sw2 sw2Var;
        sw2 sw2Var2;
        sw2 sw2Var3;
        zv1 k0 = k0(s21Var);
        if (k0 == null) {
            sw2Var3 = f81.c;
            return sw2Var3;
        }
        c cVar = s21Var instanceof c ? (c) s21Var : null;
        if (cVar == null) {
            cVar = new c(k0, false, null);
        }
        hd2 hd2Var = new hd2();
        synchronized (cVar) {
            if (cVar.k()) {
                sw2Var2 = f81.a;
                return sw2Var2;
            }
            cVar.n(true);
            if (cVar != s21Var && !x.a(m, this, s21Var, cVar)) {
                sw2Var = f81.c;
                return sw2Var;
            }
            boolean j = cVar.j();
            f40 f40Var = obj instanceof f40 ? (f40) obj : null;
            if (f40Var != null) {
                cVar.a(f40Var.a);
            }
            Throwable f = j ? null : cVar.f();
            hd2Var.m = f;
            b83 b83Var = b83.a;
            if (f != null) {
                C0(k0, f);
            }
            o00 B0 = B0(k0);
            if (B0 != null && U0(cVar, B0, obj)) {
                return f81.b;
            }
            k0.h(2);
            o00 B02 = B0(k0);
            return (B02 == null || !U0(cVar, B02, obj)) ? X(cVar, obj) : f81.b;
        }
    }

    private final boolean U0(c cVar, o00 o00Var, Object obj) {
        while (x71.h(o00Var.q, false, new b(this, cVar, o00Var, obj)) == bw1.m) {
            o00Var = B0(o00Var);
            if (o00Var == null) {
                return false;
            }
        }
        return true;
    }

    private final Throwable W(Object obj) {
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th = (Throwable) obj;
            return th == null ? new q71(N(), null, this) : th;
        }
        k61.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        return ((k12) obj).Y();
    }

    private final Object X(c cVar, Object obj) {
        boolean j;
        Throwable e0;
        f40 f40Var = obj instanceof f40 ? (f40) obj : null;
        Throwable th = f40Var != null ? f40Var.a : null;
        synchronized (cVar) {
            j = cVar.j();
            List m2 = cVar.m(th);
            e0 = e0(cVar, m2);
            if (e0 != null) {
                D(e0, m2);
            }
        }
        if (e0 != null && e0 != th) {
            obj = new f40(e0, false, 2, null);
        }
        if (e0 != null && (M(e0) || q0(e0))) {
            k61.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            ((f40) obj).c();
        }
        if (!j) {
            E0(e0);
        }
        F0(obj);
        x.a(m, this, cVar, f81.g(obj));
        P(cVar, obj);
        return obj;
    }

    private final Throwable a0(Object obj) {
        f40 f40Var = obj instanceof f40 ? (f40) obj : null;
        if (f40Var != null) {
            return f40Var.a;
        }
        return null;
    }

    private final Throwable e0(c cVar, List list) {
        Object obj;
        Object obj2 = null;
        if (list.isEmpty()) {
            if (cVar.j()) {
                return new q71(N(), null, this);
            }
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (!(((Throwable) obj) instanceof CancellationException)) {
                break;
            }
        }
        Throwable th = (Throwable) obj;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) list.get(0);
        if (th2 instanceof e23) {
            Iterator it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                Throwable th3 = (Throwable) next;
                if (th3 != th2 && (th3 instanceof e23)) {
                    obj2 = next;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj2;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    private final zv1 k0(s21 s21Var) {
        zv1 c2 = s21Var.c();
        if (c2 != null) {
            return c2;
        }
        if (s21Var instanceof dk0) {
            return new zv1();
        }
        if (s21Var instanceof z71) {
            I0((z71) s21Var);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + s21Var).toString());
    }

    private final boolean v0() {
        Object n0;
        do {
            n0 = n0();
            if (!(n0 instanceof s21)) {
                return false;
            }
        } while (L0(n0) < 0);
        return true;
    }

    private final Object w0(s80 s80Var) {
        oj ojVar = new oj(l61.c(s80Var), 1);
        ojVar.E();
        qj.a(ojVar, y71.i(this, false, new df2(ojVar), 1, null));
        Object x = ojVar.x();
        if (x == l61.e()) {
            jc0.c(s80Var);
        }
        return x == l61.e() ? x : b83.a;
    }

    private final Object x0(Object obj) {
        sw2 sw2Var;
        sw2 sw2Var2;
        sw2 sw2Var3;
        sw2 sw2Var4;
        sw2 sw2Var5;
        sw2 sw2Var6;
        Throwable th = null;
        while (true) {
            Object n0 = n0();
            if (n0 instanceof c) {
                synchronized (n0) {
                    if (((c) n0).l()) {
                        sw2Var2 = f81.d;
                        return sw2Var2;
                    }
                    boolean j = ((c) n0).j();
                    if (obj != null || !j) {
                        if (th == null) {
                            th = W(obj);
                        }
                        ((c) n0).a(th);
                    }
                    Throwable f = j ? null : ((c) n0).f();
                    if (f != null) {
                        C0(((c) n0).c(), f);
                    }
                    sw2Var = f81.a;
                    return sw2Var;
                }
            }
            if (!(n0 instanceof s21)) {
                sw2Var3 = f81.d;
                return sw2Var3;
            }
            if (th == null) {
                th = W(obj);
            }
            s21 s21Var = (s21) n0;
            if (!s21Var.b()) {
                Object S0 = S0(n0, new f40(th, false, 2, null));
                sw2Var5 = f81.a;
                if (S0 == sw2Var5) {
                    throw new IllegalStateException(("Cannot happen in " + n0).toString());
                }
                sw2Var6 = f81.c;
                if (S0 != sw2Var6) {
                    return S0;
                }
            } else if (R0(s21Var, th)) {
                sw2Var4 = f81.a;
                return sw2Var4;
            }
        }
    }

    @Override // defpackage.f90
    public f90 A(f90.c cVar) {
        return p71.a.d(this, cVar);
    }

    public String A0() {
        return kc0.a(this);
    }

    protected final Object G(s80 s80Var) {
        Object n0;
        do {
            n0 = n0();
            if (!(n0 instanceof s21)) {
                if (n0 instanceof f40) {
                    throw ((f40) n0).a;
                }
                return f81.h(n0);
            }
        } while (L0(n0) < 0);
        return H(s80Var);
    }

    public final boolean I(Throwable th) {
        return J(th);
    }

    public final boolean J(Object obj) {
        Object obj2;
        sw2 sw2Var;
        sw2 sw2Var2;
        sw2 sw2Var3;
        obj2 = f81.a;
        if (j0() && (obj2 = L(obj)) == f81.b) {
            return true;
        }
        sw2Var = f81.a;
        if (obj2 == sw2Var) {
            obj2 = x0(obj);
        }
        sw2Var2 = f81.a;
        if (obj2 == sw2Var2 || obj2 == f81.b) {
            return true;
        }
        sw2Var3 = f81.d;
        if (obj2 == sw2Var3) {
            return false;
        }
        F(obj2);
        return true;
    }

    public final void J0(z71 z71Var) {
        Object n0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        dk0 dk0Var;
        do {
            n0 = n0();
            if (!(n0 instanceof z71)) {
                if (!(n0 instanceof s21) || ((s21) n0).c() == null) {
                    return;
                }
                z71Var.s();
                return;
            }
            if (n0 != z71Var) {
                return;
            }
            atomicReferenceFieldUpdater = m;
            dk0Var = f81.g;
        } while (!x.a(atomicReferenceFieldUpdater, this, n0, dk0Var));
    }

    public void K(Throwable th) {
        J(th);
    }

    public final void K0(n00 n00Var) {
        n.set(this, n00Var);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String N() {
        return "Job was cancelled";
    }

    protected final CancellationException N0(Throwable th, String str) {
        CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        if (cancellationException == null) {
            if (str == null) {
                str = N();
            }
            cancellationException = new q71(str, th, this);
        }
        return cancellationException;
    }

    public boolean O(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return J(th) && f0();
    }

    public final String P0() {
        return A0() + '{' + M0(n0()) + '}';
    }

    @Override // defpackage.p00
    public final void R(k12 k12Var) {
        J(k12Var);
    }

    @Override // defpackage.f90
    public f90 U(f90 f90Var) {
        return p71.a.e(this, f90Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Throwable] */
    @Override // defpackage.k12
    public CancellationException Y() {
        CancellationException cancellationException;
        Object n0 = n0();
        if (n0 instanceof c) {
            cancellationException = ((c) n0).f();
        } else if (n0 instanceof f40) {
            cancellationException = ((f40) n0).a;
        } else {
            if (n0 instanceof s21) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + n0).toString());
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        if (cancellationException2 != null) {
            return cancellationException2;
        }
        return new q71("Parent job is " + M0(n0), cancellationException, this);
    }

    public final Object Z() {
        Object n0 = n0();
        if (n0 instanceof s21) {
            throw new IllegalStateException("This job has not completed yet");
        }
        if (n0 instanceof f40) {
            throw ((f40) n0).a;
        }
        return f81.h(n0);
    }

    @Override // defpackage.p71
    public boolean b() {
        Object n0 = n0();
        return (n0 instanceof s21) && ((s21) n0).b();
    }

    @Override // f90.b, defpackage.f90
    public f90.b c(f90.c cVar) {
        return p71.a.c(this, cVar);
    }

    @Override // defpackage.p71
    public final boolean d0() {
        return !(n0() instanceof s21);
    }

    @Override // defpackage.p71
    public void e(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new q71(N(), null, this);
        }
        K(cancellationException);
    }

    public boolean f0() {
        return true;
    }

    @Override // defpackage.p71
    public final n00 g0(p00 p00Var) {
        o00 o00Var = new o00(p00Var);
        o00Var.y(this);
        while (true) {
            Object n0 = n0();
            if (n0 instanceof dk0) {
                dk0 dk0Var = (dk0) n0;
                if (!dk0Var.b()) {
                    H0(dk0Var);
                } else if (x.a(m, this, n0, o00Var)) {
                    return o00Var;
                }
            } else {
                if (!(n0 instanceof s21)) {
                    Object n02 = n0();
                    f40 f40Var = n02 instanceof f40 ? (f40) n02 : null;
                    o00Var.x(f40Var != null ? f40Var.a : null);
                    return bw1.m;
                }
                zv1 c2 = ((s21) n0).c();
                if (c2 != null) {
                    if (!c2.a(o00Var, 7)) {
                        boolean a2 = c2.a(o00Var, 3);
                        Object n03 = n0();
                        if (n03 instanceof c) {
                            r2 = ((c) n03).f();
                        } else {
                            f40 f40Var2 = n03 instanceof f40 ? (f40) n03 : null;
                            if (f40Var2 != null) {
                                r2 = f40Var2.a;
                            }
                        }
                        o00Var.x(r2);
                        if (!a2) {
                            return bw1.m;
                        }
                    }
                    return o00Var;
                }
                k61.c(n0, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                I0((z71) n0);
            }
        }
    }

    @Override // f90.b
    public final f90.c getKey() {
        return p71.d;
    }

    @Override // defpackage.p71
    public final og0 h0(nv0 nv0Var) {
        return t0(true, new a71(nv0Var));
    }

    @Override // defpackage.p71
    public final boolean isCancelled() {
        Object n0 = n0();
        if (n0 instanceof f40) {
            return true;
        }
        return (n0 instanceof c) && ((c) n0).j();
    }

    public boolean j0() {
        return false;
    }

    @Override // defpackage.p71
    public final og0 l(boolean z, boolean z2, nv0 nv0Var) {
        return t0(z2, z ? new z61(nv0Var) : new a71(nv0Var));
    }

    public p71 l0() {
        n00 m0 = m0();
        if (m0 != null) {
            return m0.getParent();
        }
        return null;
    }

    public final n00 m0() {
        return (n00) n.get(this);
    }

    public final Object n0() {
        return m.get(this);
    }

    protected boolean q0(Throwable th) {
        return false;
    }

    protected final void s0(p71 p71Var) {
        if (p71Var == null) {
            K0(bw1.m);
            return;
        }
        p71Var.start();
        n00 g0 = p71Var.g0(this);
        K0(g0);
        if (d0()) {
            g0.f();
            K0(bw1.m);
        }
    }

    @Override // defpackage.p71
    public final boolean start() {
        int L0;
        do {
            L0 = L0(n0());
            if (L0 == 0) {
                return false;
            }
        } while (L0 != 1);
        return true;
    }

    @Override // defpackage.p71
    public final Object t(s80 s80Var) {
        if (v0()) {
            Object w0 = w0(s80Var);
            return w0 == l61.e() ? w0 : b83.a;
        }
        x71.f(s80Var.getContext());
        return b83.a;
    }

    public final og0 t0(boolean z, z71 z71Var) {
        boolean z2;
        boolean a2;
        z71Var.y(this);
        while (true) {
            Object n0 = n0();
            z2 = true;
            if (!(n0 instanceof dk0)) {
                if (!(n0 instanceof s21)) {
                    z2 = false;
                    break;
                }
                s21 s21Var = (s21) n0;
                zv1 c2 = s21Var.c();
                if (c2 == null) {
                    k61.c(n0, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    I0((z71) n0);
                } else {
                    if (z71Var.w()) {
                        c cVar = s21Var instanceof c ? (c) s21Var : null;
                        Throwable f = cVar != null ? cVar.f() : null;
                        if (f != null) {
                            if (z) {
                                z71Var.x(f);
                            }
                            return bw1.m;
                        }
                        a2 = c2.a(z71Var, 5);
                    } else {
                        a2 = c2.a(z71Var, 1);
                    }
                    if (a2) {
                        break;
                    }
                }
            } else {
                dk0 dk0Var = (dk0) n0;
                if (!dk0Var.b()) {
                    H0(dk0Var);
                } else if (x.a(m, this, n0, z71Var)) {
                    break;
                }
            }
        }
        if (z2) {
            return z71Var;
        }
        if (z) {
            Object n02 = n0();
            f40 f40Var = n02 instanceof f40 ? (f40) n02 : null;
            z71Var.x(f40Var != null ? f40Var.a : null);
        }
        return bw1.m;
    }

    public String toString() {
        return P0() + '@' + kc0.b(this);
    }

    protected boolean u0() {
        return false;
    }

    @Override // defpackage.p71
    public final CancellationException v() {
        Object n0 = n0();
        if (!(n0 instanceof c)) {
            if (n0 instanceof s21) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (n0 instanceof f40) {
                return O0(this, ((f40) n0).a, null, 1, null);
            }
            return new q71(kc0.a(this) + " has completed normally", null, this);
        }
        Throwable f = ((c) n0).f();
        if (f != null) {
            CancellationException N0 = N0(f, kc0.a(this) + " is cancelling");
            if (N0 != null) {
                return N0;
            }
        }
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    @Override // defpackage.f90
    public Object x(Object obj, bw0 bw0Var) {
        return p71.a.b(this, obj, bw0Var);
    }

    public final boolean y0(Object obj) {
        Object S0;
        sw2 sw2Var;
        sw2 sw2Var2;
        do {
            S0 = S0(n0(), obj);
            sw2Var = f81.a;
            if (S0 == sw2Var) {
                return false;
            }
            if (S0 == f81.b) {
                return true;
            }
            sw2Var2 = f81.c;
        } while (S0 == sw2Var2);
        F(S0);
        return true;
    }

    public final Object z0(Object obj) {
        Object S0;
        sw2 sw2Var;
        sw2 sw2Var2;
        do {
            S0 = S0(n0(), obj);
            sw2Var = f81.a;
            if (S0 == sw2Var) {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + obj, a0(obj));
            }
            sw2Var2 = f81.c;
        } while (S0 == sw2Var2);
        return S0;
    }

    protected void G0() {
    }

    protected void E0(Throwable th) {
    }

    protected void F(Object obj) {
    }

    protected void F0(Object obj) {
    }

    public void r0(Throwable th) {
        throw th;
    }
}
