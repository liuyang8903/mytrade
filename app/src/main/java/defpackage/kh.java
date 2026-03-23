package defpackage;

import defpackage.b52;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class kh implements mj {
    private static final AtomicLongFieldUpdater p = AtomicLongFieldUpdater.newUpdater(kh.class, "sendersAndCloseStatus");
    private static final AtomicLongFieldUpdater q = AtomicLongFieldUpdater.newUpdater(kh.class, "receivers");
    private static final AtomicLongFieldUpdater r = AtomicLongFieldUpdater.newUpdater(kh.class, "bufferEnd");
    private static final AtomicLongFieldUpdater s = AtomicLongFieldUpdater.newUpdater(kh.class, "completedExpandBuffersAndPauseFlag");
    private static final AtomicReferenceFieldUpdater t = AtomicReferenceFieldUpdater.newUpdater(kh.class, Object.class, "sendSegment");
    private static final AtomicReferenceFieldUpdater u = AtomicReferenceFieldUpdater.newUpdater(kh.class, Object.class, "receiveSegment");
    private static final AtomicReferenceFieldUpdater v = AtomicReferenceFieldUpdater.newUpdater(kh.class, Object.class, "bufferEndSegment");
    private static final AtomicReferenceFieldUpdater w = AtomicReferenceFieldUpdater.newUpdater(kh.class, Object.class, "_closeCause");
    private static final AtomicReferenceFieldUpdater x = AtomicReferenceFieldUpdater.newUpdater(kh.class, Object.class, "closeHandler");
    private volatile Object _closeCause;
    private volatile long bufferEnd;
    private volatile Object bufferEndSegment;
    private volatile Object closeHandler;
    private volatile long completedExpandBuffersAndPauseFlag;
    private final int m;
    public final lr0 n;
    private final bs0 o;
    private volatile Object receiveSegment;
    private volatile long receivers;
    private volatile Object sendSegment;
    private volatile long sendersAndCloseStatus;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private final class a implements wj, sz2 {
        private Object m;
        private xi n;

        public a() {
            qk2 qk2Var;
            qk2Var = lh.p;
            this.m = qk2Var;
        }

        private final Object f(bk bkVar, int i, long j, n70 n70Var) {
            qk2 qk2Var;
            qk2 qk2Var2;
            Boolean a;
            lr0 lr0Var;
            z70 e;
            bk bkVar2;
            qk2 qk2Var3;
            qk2 qk2Var4;
            qk2 qk2Var5;
            kh khVar = kh.this;
            xi b = zi.b(w11.b(n70Var));
            try {
                this.n = b;
            } catch (Throwable th) {
                th = th;
            }
            try {
                Object D0 = khVar.D0(bkVar, i, j, this);
                qk2Var = lh.m;
                if (D0 == qk2Var) {
                    khVar.o0(this, bkVar, i);
                } else {
                    qk2Var2 = lh.o;
                    lr0 lr0Var2 = null;
                    if (D0 == qk2Var2) {
                        if (j < khVar.Q()) {
                            bkVar.b();
                        }
                        bk bkVar3 = (bk) kh.u.get(khVar);
                        while (true) {
                            if (khVar.Y()) {
                                h();
                                break;
                            }
                            long andIncrement = kh.q.getAndIncrement(khVar);
                            int i2 = lh.b;
                            long j2 = andIncrement / i2;
                            int i3 = (int) (andIncrement % i2);
                            if (bkVar3.o != j2) {
                                bkVar2 = khVar.J(j2, bkVar3);
                                if (bkVar2 == null) {
                                }
                            } else {
                                bkVar2 = bkVar3;
                            }
                            D0 = khVar.D0(bkVar2, i3, andIncrement, this);
                            qk2Var3 = lh.m;
                            if (D0 == qk2Var3) {
                                khVar.o0(this, bkVar2, i3);
                                break;
                            }
                            qk2Var4 = lh.o;
                            if (D0 == qk2Var4) {
                                if (andIncrement < khVar.Q()) {
                                    bkVar2.b();
                                }
                                bkVar3 = bkVar2;
                            } else {
                                qk2Var5 = lh.n;
                                if (D0 == qk2Var5) {
                                    throw new IllegalStateException("unexpected");
                                }
                                bkVar2.b();
                                this.m = D0;
                                this.n = null;
                                a = ig.a(true);
                                lr0Var = khVar.n;
                                if (lr0Var != null) {
                                    e = b.e();
                                }
                            }
                        }
                    } else {
                        bkVar.b();
                        this.m = D0;
                        this.n = null;
                        a = ig.a(true);
                        lr0Var = khVar.n;
                        if (lr0Var != null) {
                            e = b.e();
                            lr0Var2 = zq1.a(lr0Var, D0, e);
                        }
                        b.p(a, lr0Var2);
                    }
                }
                Object z = b.z();
                if (z == w11.c()) {
                    la0.c(n70Var);
                }
                return z;
            } catch (Throwable th2) {
                th = th2;
                Throwable th3 = th;
                b.M();
                throw th3;
            }
        }

        private final boolean g() {
            this.m = lh.z();
            Throwable M = kh.this.M();
            if (M == null) {
                return false;
            }
            throw dh2.a(M);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void h() {
            xi xiVar = this.n;
            v11.b(xiVar);
            this.n = null;
            this.m = lh.z();
            Throwable M = kh.this.M();
            if (M == null) {
                b52.a aVar = b52.m;
                xiVar.i(b52.a(Boolean.FALSE));
            } else {
                b52.a aVar2 = b52.m;
                xiVar.i(b52.a(g52.a(M)));
            }
        }

        @Override // defpackage.sz2
        public void a(ua2 ua2Var, int i) {
            xi xiVar = this.n;
            if (xiVar != null) {
                xiVar.a(ua2Var, i);
            }
        }

        @Override // defpackage.wj
        public Object b(n70 n70Var) {
            qk2 qk2Var;
            qk2 qk2Var2;
            qk2 qk2Var3;
            kh khVar = kh.this;
            bk bkVar = (bk) kh.u.get(khVar);
            while (!khVar.Y()) {
                long andIncrement = kh.q.getAndIncrement(khVar);
                int i = lh.b;
                long j = andIncrement / i;
                int i2 = (int) (andIncrement % i);
                if (bkVar.o != j) {
                    bk J = khVar.J(j, bkVar);
                    if (J == null) {
                        continue;
                    } else {
                        bkVar = J;
                    }
                }
                Object D0 = khVar.D0(bkVar, i2, andIncrement, null);
                qk2Var = lh.m;
                if (D0 == qk2Var) {
                    throw new IllegalStateException("unreachable");
                }
                qk2Var2 = lh.o;
                if (D0 != qk2Var2) {
                    qk2Var3 = lh.n;
                    if (D0 == qk2Var3) {
                        return f(bkVar, i2, andIncrement, n70Var);
                    }
                    bkVar.b();
                    this.m = D0;
                    return ig.a(true);
                }
                if (andIncrement < khVar.Q()) {
                    bkVar.b();
                }
            }
            return ig.a(g());
        }

        public final boolean i(Object obj) {
            boolean B;
            xi xiVar = this.n;
            v11.b(xiVar);
            this.n = null;
            this.m = obj;
            Boolean bool = Boolean.TRUE;
            lr0 lr0Var = kh.this.n;
            B = lh.B(xiVar, bool, lr0Var != null ? zq1.a(lr0Var, obj, xiVar.e()) : null);
            return B;
        }

        public final void j() {
            xi xiVar = this.n;
            v11.b(xiVar);
            this.n = null;
            this.m = lh.z();
            Throwable M = kh.this.M();
            if (M == null) {
                b52.a aVar = b52.m;
                xiVar.i(b52.a(Boolean.FALSE));
            } else {
                b52.a aVar2 = b52.m;
                xiVar.i(b52.a(g52.a(M)));
            }
        }

        @Override // defpackage.wj
        public Object next() {
            qk2 qk2Var;
            qk2 qk2Var2;
            Object obj = this.m;
            qk2Var = lh.p;
            if (obj == qk2Var) {
                throw new IllegalStateException("`hasNext()` has not been invoked");
            }
            qk2Var2 = lh.p;
            this.m = qk2Var2;
            if (obj != lh.z()) {
                return obj;
            }
            throw dh2.a(kh.this.N());
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends z41 implements bs0 {

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        static final class a extends z41 implements lr0 {
            final /* synthetic */ Object n;
            final /* synthetic */ kh o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Object obj, kh khVar, wa2 wa2Var) {
                super(1);
                this.n = obj;
                this.o = khVar;
            }

            public final void a(Throwable th) {
                if (this.n == lh.z()) {
                    return;
                }
                lr0 lr0Var = this.o.n;
                throw null;
            }

            @Override // defpackage.lr0
            public /* bridge */ /* synthetic */ Object g(Object obj) {
                a((Throwable) obj);
                return qu2.a;
            }
        }

        b() {
            super(3);
        }

        public final lr0 a(wa2 wa2Var, Object obj, Object obj2) {
            return new a(obj2, kh.this, wa2Var);
        }

        @Override // defpackage.bs0
        public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2, Object obj3) {
            g03.a(obj);
            return a(null, obj2, obj3);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class c extends p70 {
        /* synthetic */ Object p;
        int r;

        c(n70 n70Var) {
            super(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            Object q0 = kh.q0(kh.this, this);
            return q0 == w11.c() ? q0 : zj.b(q0);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class d extends p70 {
        Object p;
        Object q;
        int r;
        long s;
        /* synthetic */ Object t;
        int v;

        d(n70 n70Var) {
            super(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            this.t = obj;
            this.v |= Integer.MIN_VALUE;
            Object r0 = kh.this.r0(null, 0, 0L, this);
            return r0 == w11.c() ? r0 : zj.b(r0);
        }
    }

    public kh(int i, lr0 lr0Var) {
        long A;
        qk2 qk2Var;
        this.m = i;
        this.n = lr0Var;
        if (i < 0) {
            throw new IllegalArgumentException(("Invalid channel capacity: " + i + ", should be >=0").toString());
        }
        A = lh.A(i);
        this.bufferEnd = A;
        this.completedExpandBuffersAndPauseFlag = L();
        bk bkVar = new bk(0L, null, this, 3);
        this.sendSegment = bkVar;
        this.receiveSegment = bkVar;
        if (c0()) {
            bkVar = lh.a;
            v11.c(bkVar, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment = bkVar;
        this.o = lr0Var != null ? new b() : null;
        qk2Var = lh.s;
        this._closeCause = qk2Var;
    }

    private final void A(bk bkVar, long j) {
        qk2 qk2Var;
        Object b2 = t01.b(null, 1, null);
        loop0: while (bkVar != null) {
            for (int i = lh.b - 1; -1 < i; i--) {
                if ((bkVar.o * lh.b) + i < j) {
                    break loop0;
                }
                while (true) {
                    Object w2 = bkVar.w(i);
                    if (w2 != null) {
                        qk2Var = lh.e;
                        if (w2 != qk2Var) {
                            if (!(w2 instanceof tz2)) {
                                if (!(w2 instanceof sz2)) {
                                    break;
                                }
                                if (bkVar.r(i, w2, lh.z())) {
                                    b2 = t01.c(b2, w2);
                                    bkVar.x(i, true);
                                    break;
                                }
                            } else {
                                if (bkVar.r(i, w2, lh.z())) {
                                    b2 = t01.c(b2, ((tz2) w2).a);
                                    bkVar.x(i, true);
                                    break;
                                }
                            }
                        }
                    }
                    if (bkVar.r(i, w2, lh.z())) {
                        bkVar.p();
                        break;
                    }
                }
            }
            bkVar = (bk) bkVar.g();
        }
        if (b2 != null) {
            if (!(b2 instanceof ArrayList)) {
                t0((sz2) b2);
                return;
            }
            v11.c(b2, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }");
            ArrayList arrayList = (ArrayList) b2;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                t0((sz2) arrayList.get(size));
            }
        }
    }

    private final boolean A0(Object obj, bk bkVar, int i) {
        if (obj instanceof wi) {
            v11.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return lh.C((wi) obj, qu2.a, null, 2, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    private final bk B() {
        Object obj = v.get(this);
        bk bkVar = (bk) t.get(this);
        if (bkVar.o > ((bk) obj).o) {
            obj = bkVar;
        }
        bk bkVar2 = (bk) u.get(this);
        if (bkVar2.o > ((bk) obj).o) {
            obj = bkVar2;
        }
        return (bk) r40.b((s40) obj);
    }

    private final boolean B0(bk bkVar, int i, long j) {
        qk2 qk2Var;
        qk2 qk2Var2;
        Object w2 = bkVar.w(i);
        if ((w2 instanceof sz2) && j >= q.get(this)) {
            qk2Var = lh.g;
            if (bkVar.r(i, w2, qk2Var)) {
                if (A0(w2, bkVar, i)) {
                    bkVar.A(i, lh.d);
                    return true;
                }
                qk2Var2 = lh.j;
                bkVar.A(i, qk2Var2);
                bkVar.x(i, false);
                return false;
            }
        }
        return C0(bkVar, i, j);
    }

    private final boolean C0(bk bkVar, int i, long j) {
        qk2 qk2Var;
        qk2 qk2Var2;
        qk2 qk2Var3;
        qk2 qk2Var4;
        qk2 qk2Var5;
        qk2 qk2Var6;
        qk2 qk2Var7;
        qk2 qk2Var8;
        while (true) {
            Object w2 = bkVar.w(i);
            if (!(w2 instanceof sz2)) {
                qk2Var3 = lh.j;
                if (w2 != qk2Var3) {
                    if (w2 != null) {
                        if (w2 != lh.d) {
                            qk2Var5 = lh.h;
                            if (w2 == qk2Var5) {
                                break;
                            }
                            qk2Var6 = lh.i;
                            if (w2 == qk2Var6) {
                                break;
                            }
                            qk2Var7 = lh.k;
                            if (w2 == qk2Var7 || w2 == lh.z()) {
                                return true;
                            }
                            qk2Var8 = lh.f;
                            if (w2 != qk2Var8) {
                                throw new IllegalStateException(("Unexpected cell state: " + w2).toString());
                            }
                        } else {
                            return true;
                        }
                    } else {
                        qk2Var4 = lh.e;
                        if (bkVar.r(i, w2, qk2Var4)) {
                            return true;
                        }
                    }
                } else {
                    return false;
                }
            } else if (j >= q.get(this)) {
                qk2Var = lh.g;
                if (bkVar.r(i, w2, qk2Var)) {
                    if (A0(w2, bkVar, i)) {
                        bkVar.A(i, lh.d);
                        return true;
                    }
                    qk2Var2 = lh.j;
                    bkVar.A(i, qk2Var2);
                    bkVar.x(i, false);
                    return false;
                }
            } else if (bkVar.r(i, w2, new tz2((sz2) w2))) {
                return true;
            }
        }
    }

    private final void D(long j) {
        s0(E(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object D0(bk bkVar, int i, long j, Object obj) {
        qk2 qk2Var;
        qk2 qk2Var2;
        qk2 qk2Var3;
        Object w2 = bkVar.w(i);
        if (w2 == null) {
            if (j >= (p.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    qk2Var3 = lh.n;
                    return qk2Var3;
                }
                if (bkVar.r(i, w2, obj)) {
                    H();
                    qk2Var2 = lh.m;
                    return qk2Var2;
                }
            }
        } else if (w2 == lh.d) {
            qk2Var = lh.i;
            if (bkVar.r(i, w2, qk2Var)) {
                H();
                return bkVar.y(i);
            }
        }
        return E0(bkVar, i, j, obj);
    }

    private final bk E(long j) {
        bk B = B();
        if (b0()) {
            long d0 = d0(B);
            if (d0 != -1) {
                G(d0);
            }
        }
        A(B, j);
        return B;
    }

    private final Object E0(bk bkVar, int i, long j, Object obj) {
        qk2 qk2Var;
        qk2 qk2Var2;
        qk2 qk2Var3;
        qk2 qk2Var4;
        qk2 qk2Var5;
        qk2 qk2Var6;
        qk2 qk2Var7;
        qk2 qk2Var8;
        qk2 qk2Var9;
        qk2 qk2Var10;
        qk2 qk2Var11;
        qk2 qk2Var12;
        qk2 qk2Var13;
        qk2 qk2Var14;
        qk2 qk2Var15;
        qk2 qk2Var16;
        while (true) {
            Object w2 = bkVar.w(i);
            if (w2 != null) {
                qk2Var5 = lh.e;
                if (w2 != qk2Var5) {
                    if (w2 == lh.d) {
                        qk2Var6 = lh.i;
                        if (bkVar.r(i, w2, qk2Var6)) {
                            H();
                            return bkVar.y(i);
                        }
                    } else {
                        qk2Var7 = lh.j;
                        if (w2 == qk2Var7) {
                            qk2Var8 = lh.o;
                            return qk2Var8;
                        }
                        qk2Var9 = lh.h;
                        if (w2 == qk2Var9) {
                            qk2Var10 = lh.o;
                            return qk2Var10;
                        }
                        if (w2 == lh.z()) {
                            H();
                            qk2Var11 = lh.o;
                            return qk2Var11;
                        }
                        qk2Var12 = lh.g;
                        if (w2 != qk2Var12) {
                            qk2Var13 = lh.f;
                            if (bkVar.r(i, w2, qk2Var13)) {
                                boolean z = w2 instanceof tz2;
                                if (z) {
                                    w2 = ((tz2) w2).a;
                                }
                                if (A0(w2, bkVar, i)) {
                                    qk2Var16 = lh.i;
                                    bkVar.A(i, qk2Var16);
                                    H();
                                    return bkVar.y(i);
                                }
                                qk2Var14 = lh.j;
                                bkVar.A(i, qk2Var14);
                                bkVar.x(i, false);
                                if (z) {
                                    H();
                                }
                                qk2Var15 = lh.o;
                                return qk2Var15;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            if (j < (p.get(this) & 1152921504606846975L)) {
                qk2Var = lh.h;
                if (bkVar.r(i, w2, qk2Var)) {
                    H();
                    qk2Var2 = lh.o;
                    return qk2Var2;
                }
            } else {
                if (obj == null) {
                    qk2Var3 = lh.n;
                    return qk2Var3;
                }
                if (bkVar.r(i, w2, obj)) {
                    H();
                    qk2Var4 = lh.m;
                    return qk2Var4;
                }
            }
        }
    }

    private final void F() {
        z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int F0(bk bkVar, int i, Object obj, long j, Object obj2, boolean z) {
        qk2 qk2Var;
        qk2 qk2Var2;
        qk2 qk2Var3;
        bkVar.B(i, obj);
        if (z) {
            return G0(bkVar, i, obj, j, obj2, z);
        }
        Object w2 = bkVar.w(i);
        if (w2 == null) {
            if (v(j)) {
                if (bkVar.r(i, null, lh.d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (bkVar.r(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (w2 instanceof sz2) {
            bkVar.s(i);
            if (z0(w2, obj)) {
                qk2Var3 = lh.i;
                bkVar.A(i, qk2Var3);
                m0();
                return 0;
            }
            qk2Var = lh.k;
            Object t2 = bkVar.t(i, qk2Var);
            qk2Var2 = lh.k;
            if (t2 == qk2Var2) {
                return 5;
            }
            bkVar.x(i, true);
            return 5;
        }
        return G0(bkVar, i, obj, j, obj2, z);
    }

    private final int G0(bk bkVar, int i, Object obj, long j, Object obj2, boolean z) {
        qk2 qk2Var;
        qk2 qk2Var2;
        qk2 qk2Var3;
        qk2 qk2Var4;
        qk2 qk2Var5;
        qk2 qk2Var6;
        qk2 qk2Var7;
        while (true) {
            Object w2 = bkVar.w(i);
            if (w2 != null) {
                qk2Var2 = lh.e;
                if (w2 != qk2Var2) {
                    qk2Var3 = lh.k;
                    if (w2 == qk2Var3) {
                        bkVar.s(i);
                        return 5;
                    }
                    qk2Var4 = lh.h;
                    if (w2 == qk2Var4) {
                        bkVar.s(i);
                        return 5;
                    }
                    if (w2 == lh.z()) {
                        bkVar.s(i);
                        F();
                        return 4;
                    }
                    bkVar.s(i);
                    if (w2 instanceof tz2) {
                        w2 = ((tz2) w2).a;
                    }
                    if (z0(w2, obj)) {
                        qk2Var7 = lh.i;
                        bkVar.A(i, qk2Var7);
                        m0();
                        return 0;
                    }
                    qk2Var5 = lh.k;
                    Object t2 = bkVar.t(i, qk2Var5);
                    qk2Var6 = lh.k;
                    if (t2 != qk2Var6) {
                        bkVar.x(i, true);
                    }
                    return 5;
                }
                if (bkVar.r(i, w2, lh.d)) {
                    return 1;
                }
            } else if (!v(j) || z) {
                if (z) {
                    qk2Var = lh.j;
                    if (bkVar.r(i, null, qk2Var)) {
                        bkVar.x(i, false);
                        return 4;
                    }
                } else {
                    if (obj2 == null) {
                        return 3;
                    }
                    if (bkVar.r(i, null, obj2)) {
                        return 2;
                    }
                }
            } else if (bkVar.r(i, null, lh.d)) {
                return 1;
            }
        }
    }

    private final void H() {
        if (c0()) {
            return;
        }
        bk bkVar = (bk) v.get(this);
        while (true) {
            long andIncrement = r.getAndIncrement(this);
            int i = lh.b;
            long j = andIncrement / i;
            if (Q() <= andIncrement) {
                if (bkVar.o < j && bkVar.e() != null) {
                    h0(j, bkVar);
                }
                T(this, 0L, 1, null);
                return;
            }
            if (bkVar.o != j) {
                bk I = I(j, bkVar, andIncrement);
                if (I == null) {
                    continue;
                } else {
                    bkVar = I;
                }
            }
            if (B0(bkVar, (int) (andIncrement % i), andIncrement)) {
                T(this, 0L, 1, null);
                return;
            }
            T(this, 0L, 1, null);
        }
    }

    private final void H0(long j) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = q;
        while (true) {
            long j2 = atomicLongFieldUpdater.get(this);
            if (j2 >= j) {
                return;
            }
            long j3 = j;
            if (q.compareAndSet(this, j2, j3)) {
                return;
            } else {
                j = j3;
            }
        }
    }

    private final bk I(long j, bk bkVar, long j2) {
        Object c2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = v;
        zr0 zr0Var = (zr0) lh.y();
        loop0: while (true) {
            c2 = r40.c(bkVar, j, zr0Var);
            if (!va2.c(c2)) {
                ua2 b2 = va2.b(c2);
                while (true) {
                    ua2 ua2Var = (ua2) atomicReferenceFieldUpdater.get(this);
                    if (ua2Var.o >= b2.o) {
                        break loop0;
                    }
                    if (!b2.q()) {
                        break;
                    }
                    if (u.a(atomicReferenceFieldUpdater, this, ua2Var, b2)) {
                        if (ua2Var.m()) {
                            ua2Var.k();
                        }
                    } else if (b2.m()) {
                        b2.k();
                    }
                }
            } else {
                break;
            }
        }
        if (va2.c(c2)) {
            F();
            h0(j, bkVar);
            T(this, 0L, 1, null);
            return null;
        }
        bk bkVar2 = (bk) va2.b(c2);
        long j3 = bkVar2.o;
        if (j3 <= j) {
            return bkVar2;
        }
        int i = lh.b;
        if (r.compareAndSet(this, j2 + 1, j3 * i)) {
            S((bkVar2.o * i) - j2);
        } else {
            T(this, 0L, 1, null);
        }
        return null;
    }

    private final void I0(long j) {
        long j2;
        long w2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = p;
        do {
            j2 = atomicLongFieldUpdater.get(this);
            long j3 = 1152921504606846975L & j2;
            if (j3 >= j) {
                return;
            } else {
                w2 = lh.w(j3, (int) (j2 >> 60));
            }
        } while (!p.compareAndSet(this, j2, w2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final bk J(long j, bk bkVar) {
        Object c2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = u;
        zr0 zr0Var = (zr0) lh.y();
        loop0: while (true) {
            c2 = r40.c(bkVar, j, zr0Var);
            if (!va2.c(c2)) {
                ua2 b2 = va2.b(c2);
                while (true) {
                    ua2 ua2Var = (ua2) atomicReferenceFieldUpdater.get(this);
                    if (ua2Var.o >= b2.o) {
                        break loop0;
                    }
                    if (!b2.q()) {
                        break;
                    }
                    if (u.a(atomicReferenceFieldUpdater, this, ua2Var, b2)) {
                        if (ua2Var.m()) {
                            ua2Var.k();
                        }
                    } else if (b2.m()) {
                        b2.k();
                    }
                }
            } else {
                break;
            }
        }
        if (va2.c(c2)) {
            F();
            if (bkVar.o * lh.b < Q()) {
                bkVar.b();
            }
            return null;
        }
        bk bkVar2 = (bk) va2.b(c2);
        if (!c0() && j <= L() / lh.b) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = v;
            while (true) {
                ua2 ua2Var2 = (ua2) atomicReferenceFieldUpdater2.get(this);
                if (ua2Var2.o >= bkVar2.o || !bkVar2.q()) {
                    break;
                }
                if (u.a(atomicReferenceFieldUpdater2, this, ua2Var2, bkVar2)) {
                    if (ua2Var2.m()) {
                        ua2Var2.k();
                    }
                } else if (bkVar2.m()) {
                    bkVar2.k();
                }
            }
        }
        long j2 = bkVar2.o;
        if (j2 <= j) {
            return bkVar2;
        }
        int i = lh.b;
        H0(j2 * i);
        if (bkVar2.o * i < Q()) {
            bkVar2.b();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final bk K(long j, bk bkVar) {
        Object c2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = t;
        zr0 zr0Var = (zr0) lh.y();
        loop0: while (true) {
            c2 = r40.c(bkVar, j, zr0Var);
            if (!va2.c(c2)) {
                ua2 b2 = va2.b(c2);
                while (true) {
                    ua2 ua2Var = (ua2) atomicReferenceFieldUpdater.get(this);
                    if (ua2Var.o >= b2.o) {
                        break loop0;
                    }
                    if (!b2.q()) {
                        break;
                    }
                    if (u.a(atomicReferenceFieldUpdater, this, ua2Var, b2)) {
                        if (ua2Var.m()) {
                            ua2Var.k();
                        }
                    } else if (b2.m()) {
                        b2.k();
                    }
                }
            } else {
                break;
            }
        }
        if (va2.c(c2)) {
            F();
            if (bkVar.o * lh.b < O()) {
                bkVar.b();
            }
            return null;
        }
        bk bkVar2 = (bk) va2.b(c2);
        long j2 = bkVar2.o;
        if (j2 <= j) {
            return bkVar2;
        }
        int i = lh.b;
        I0(j2 * i);
        if (bkVar2.o * i < O()) {
            bkVar2.b();
        }
        return null;
    }

    private final long L() {
        return r.get(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Throwable N() {
        Throwable M = M();
        return M == null ? new x00("Channel was closed") : M;
    }

    private final void S(long j) {
        if ((s.addAndGet(this, j) & 4611686018427387904L) != 0) {
            while ((s.get(this) & 4611686018427387904L) != 0) {
            }
        }
    }

    static /* synthetic */ void T(kh khVar, long j, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incCompletedExpandBufferAttempts");
        }
        if ((i & 1) != 0) {
            j = 1;
        }
        khVar.S(j);
    }

    private final void U() {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = x;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
        } while (!u.a(atomicReferenceFieldUpdater, this, obj, obj == null ? lh.q : lh.r));
        if (obj == null) {
            return;
        }
        ((lr0) obj).g(M());
    }

    private final boolean V(bk bkVar, int i, long j) {
        Object w2;
        qk2 qk2Var;
        qk2 qk2Var2;
        qk2 qk2Var3;
        qk2 qk2Var4;
        qk2 qk2Var5;
        qk2 qk2Var6;
        qk2 qk2Var7;
        do {
            w2 = bkVar.w(i);
            if (w2 != null) {
                qk2Var2 = lh.e;
                if (w2 != qk2Var2) {
                    if (w2 == lh.d) {
                        return true;
                    }
                    qk2Var3 = lh.j;
                    if (w2 == qk2Var3 || w2 == lh.z()) {
                        return false;
                    }
                    qk2Var4 = lh.i;
                    if (w2 == qk2Var4) {
                        return false;
                    }
                    qk2Var5 = lh.h;
                    if (w2 == qk2Var5) {
                        return false;
                    }
                    qk2Var6 = lh.g;
                    if (w2 == qk2Var6) {
                        return true;
                    }
                    qk2Var7 = lh.f;
                    return w2 != qk2Var7 && j == O();
                }
            }
            qk2Var = lh.h;
        } while (!bkVar.r(i, w2, qk2Var));
        H();
        return false;
    }

    private final boolean W(long j, boolean z) {
        int i = (int) (j >> 60);
        if (i == 0 || i == 1) {
            return false;
        }
        if (i == 2) {
            E(j & 1152921504606846975L);
            return (z && R()) ? false : true;
        }
        if (i == 3) {
            D(j & 1152921504606846975L);
            return true;
        }
        throw new IllegalStateException(("unexpected close status: " + i).toString());
    }

    private final boolean Z(long j) {
        return W(j, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a0(long j) {
        return W(j, false);
    }

    private final boolean c0() {
        long L = L();
        return L == 0 || L == Long.MAX_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x003d, code lost:
    
        r9 = (defpackage.bk) r9.g();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final long d0(defpackage.bk r9) {
        /*
            r8 = this;
        L0:
            int r0 = defpackage.lh.b
            int r0 = r0 + (-1)
        L4:
            r1 = -1
            r3 = -1
            if (r3 >= r0) goto L3d
            long r3 = r9.o
            int r5 = defpackage.lh.b
            long r5 = (long) r5
            long r3 = r3 * r5
            long r5 = (long) r0
            long r3 = r3 + r5
            long r5 = r8.O()
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 >= 0) goto L1b
            return r1
        L1b:
            java.lang.Object r1 = r9.w(r0)
            if (r1 == 0) goto L2d
            qk2 r2 = defpackage.lh.k()
            if (r1 != r2) goto L28
            goto L2d
        L28:
            qk2 r2 = defpackage.lh.d
            if (r1 != r2) goto L3a
            return r3
        L2d:
            qk2 r2 = defpackage.lh.z()
            boolean r1 = r9.r(r0, r1, r2)
            if (r1 == 0) goto L1b
            r9.p()
        L3a:
            int r0 = r0 + (-1)
            goto L4
        L3d:
            s40 r9 = r9.g()
            bk r9 = (defpackage.bk) r9
            if (r9 != 0) goto L0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kh.d0(bk):long");
    }

    private final void e0() {
        long j;
        long w2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = p;
        do {
            j = atomicLongFieldUpdater.get(this);
            if (((int) (j >> 60)) != 0) {
                return;
            } else {
                w2 = lh.w(1152921504606846975L & j, 1);
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j, w2));
    }

    private final void f0() {
        long j;
        long w2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = p;
        do {
            j = atomicLongFieldUpdater.get(this);
            w2 = lh.w(1152921504606846975L & j, 3);
        } while (!atomicLongFieldUpdater.compareAndSet(this, j, w2));
    }

    private final void g0() {
        long j;
        long w2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = p;
        do {
            j = atomicLongFieldUpdater.get(this);
            int i = (int) (j >> 60);
            if (i == 0) {
                w2 = lh.w(1152921504606846975L & j, 2);
            } else if (i != 1) {
                return;
            } else {
                w2 = lh.w(1152921504606846975L & j, 3);
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j, w2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0011, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void h0(long r6, defpackage.bk r8) {
        /*
            r5 = this;
        L0:
            long r0 = r8.o
            int r2 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r2 >= 0) goto L11
            s40 r0 = r8.e()
            bk r0 = (defpackage.bk) r0
            if (r0 != 0) goto Lf
            goto L11
        Lf:
            r8 = r0
            goto L0
        L11:
            boolean r6 = r8.h()
            if (r6 == 0) goto L22
            s40 r6 = r8.e()
            bk r6 = (defpackage.bk) r6
            if (r6 != 0) goto L20
            goto L22
        L20:
            r8 = r6
            goto L11
        L22:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r6 = defpackage.kh.v
        L24:
            java.lang.Object r7 = r6.get(r5)
            ua2 r7 = (defpackage.ua2) r7
            long r0 = r7.o
            long r2 = r8.o
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 < 0) goto L33
            return
        L33:
            boolean r0 = r8.q()
            if (r0 != 0) goto L3a
            goto L11
        L3a:
            boolean r0 = defpackage.u.a(r6, r5, r7, r8)
            if (r0 == 0) goto L4a
            boolean r6 = r7.m()
            if (r6 == 0) goto L49
            r7.k()
        L49:
            return
        L4a:
            boolean r7 = r8.m()
            if (r7 == 0) goto L24
            r8.k()
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kh.h0(long, bk):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j0(wi wiVar) {
        b52.a aVar = b52.m;
        wiVar.i(b52.a(zj.b(zj.b.a(M()))));
    }

    private final Object k0(Object obj, n70 n70Var) {
        fu2 d2;
        xi xiVar = new xi(w11.b(n70Var), 1);
        xiVar.D();
        lr0 lr0Var = this.n;
        if (lr0Var == null || (d2 = zq1.d(lr0Var, obj, null, 2, null)) == null) {
            Throwable P = P();
            b52.a aVar = b52.m;
            xiVar.i(b52.a(g52.a(P)));
        } else {
            ak0.a(d2, P());
            b52.a aVar2 = b52.m;
            xiVar.i(b52.a(g52.a(d2)));
        }
        Object z = xiVar.z();
        if (z == w11.c()) {
            la0.c(n70Var);
        }
        return z == w11.c() ? z : qu2.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l0(Object obj, wi wiVar) {
        lr0 lr0Var = this.n;
        if (lr0Var != null) {
            zq1.b(lr0Var, obj, wiVar.e());
        }
        Throwable P = P();
        b52.a aVar = b52.m;
        wiVar.i(b52.a(g52.a(P)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o0(sz2 sz2Var, bk bkVar, int i) {
        n0();
        sz2Var.a(bkVar, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p0(sz2 sz2Var, bk bkVar, int i) {
        sz2Var.a(bkVar, i + lh.b);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static /* synthetic */ java.lang.Object q0(defpackage.kh r13, defpackage.n70 r14) {
        /*
            boolean r0 = r14 instanceof kh.c
            if (r0 == 0) goto L14
            r0 = r14
            kh$c r0 = (kh.c) r0
            int r1 = r0.r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.r = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            kh$c r0 = new kh$c
            r0.<init>(r14)
            goto L12
        L1a:
            java.lang.Object r14 = r6.p
            java.lang.Object r0 = defpackage.w11.c()
            int r1 = r6.r
            r2 = 1
            if (r1 == 0) goto L39
            if (r1 != r2) goto L31
            defpackage.g52.b(r14)
            zj r14 = (defpackage.zj) r14
            java.lang.Object r13 = r14.k()
            return r13
        L31:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L39:
            defpackage.g52.b(r14)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r14 = g()
            java.lang.Object r14 = r14.get(r13)
            bk r14 = (defpackage.bk) r14
        L46:
            boolean r1 = r13.Y()
            if (r1 == 0) goto L57
            zj$b r14 = defpackage.zj.b
            java.lang.Throwable r13 = r13.M()
            java.lang.Object r13 = r14.a(r13)
            return r13
        L57:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = h()
            long r4 = r1.getAndIncrement(r13)
            int r1 = defpackage.lh.b
            long r7 = (long) r1
            long r7 = r4 / r7
            long r9 = (long) r1
            long r9 = r4 % r9
            int r3 = (int) r9
            long r9 = r14.o
            int r1 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r1 == 0) goto L77
            bk r1 = a(r13, r7, r14)
            if (r1 != 0) goto L75
            goto L46
        L75:
            r8 = r1
            goto L78
        L77:
            r8 = r14
        L78:
            r12 = 0
            r7 = r13
            r9 = r3
            r10 = r4
            java.lang.Object r13 = s(r7, r8, r9, r10, r12)
            r1 = r7
            qk2 r14 = defpackage.lh.r()
            if (r13 == r14) goto Lb6
            qk2 r14 = defpackage.lh.h()
            if (r13 != r14) goto L9b
            long r13 = r1.Q()
            int r3 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r3 >= 0) goto L98
            r8.b()
        L98:
            r13 = r1
            r14 = r8
            goto L46
        L9b:
            qk2 r14 = defpackage.lh.s()
            if (r13 != r14) goto Lac
            r6.r = r2
            r2 = r8
            java.lang.Object r13 = r1.r0(r2, r3, r4, r6)
            if (r13 != r0) goto Lab
            return r0
        Lab:
            return r13
        Lac:
            r8.b()
            zj$b r14 = defpackage.zj.b
            java.lang.Object r13 = r14.c(r13)
            return r13
        Lb6:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "unexpected"
            r13.<init>(r14)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kh.q0(kh, n70):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object r0(defpackage.bk r11, int r12, long r13, defpackage.n70 r15) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kh.r0(bk, int, long, n70):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x00b4, code lost:
    
        r13 = (defpackage.bk) r13.g();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void s0(defpackage.bk r13) {
        /*
            r12 = this;
            lr0 r0 = r12.n
            r1 = 0
            r2 = 1
            java.lang.Object r3 = defpackage.t01.b(r1, r2, r1)
        L8:
            int r4 = defpackage.lh.b
            int r4 = r4 - r2
        Lb:
            r5 = -1
            if (r5 >= r4) goto Lb4
            long r6 = r13.o
            int r8 = defpackage.lh.b
            long r8 = (long) r8
            long r6 = r6 * r8
            long r8 = (long) r4
            long r6 = r6 + r8
        L17:
            java.lang.Object r8 = r13.w(r4)
            qk2 r9 = defpackage.lh.f()
            if (r8 == r9) goto Lbc
            qk2 r9 = defpackage.lh.d
            if (r8 != r9) goto L49
            long r9 = r12.O()
            int r11 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r11 < 0) goto Lbc
            qk2 r9 = defpackage.lh.z()
            boolean r8 = r13.r(r4, r8, r9)
            if (r8 == 0) goto L17
            if (r0 == 0) goto L41
            java.lang.Object r5 = r13.v(r4)
            fu2 r1 = defpackage.zq1.c(r0, r5, r1)
        L41:
            r13.s(r4)
            r13.p()
            goto Lb0
        L49:
            qk2 r9 = defpackage.lh.k()
            if (r8 == r9) goto La3
            if (r8 != 0) goto L52
            goto La3
        L52:
            boolean r9 = r8 instanceof defpackage.sz2
            if (r9 != 0) goto L6f
            boolean r9 = r8 instanceof defpackage.tz2
            if (r9 == 0) goto L5b
            goto L6f
        L5b:
            qk2 r9 = defpackage.lh.p()
            if (r8 == r9) goto Lbc
            qk2 r9 = defpackage.lh.q()
            if (r8 != r9) goto L68
            goto Lbc
        L68:
            qk2 r9 = defpackage.lh.p()
            if (r8 == r9) goto L17
            goto Lb0
        L6f:
            long r9 = r12.O()
            int r11 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r11 < 0) goto Lbc
            boolean r9 = r8 instanceof defpackage.tz2
            if (r9 == 0) goto L81
            r9 = r8
            tz2 r9 = (defpackage.tz2) r9
            sz2 r9 = r9.a
            goto L84
        L81:
            r9 = r8
            sz2 r9 = (defpackage.sz2) r9
        L84:
            qk2 r10 = defpackage.lh.z()
            boolean r8 = r13.r(r4, r8, r10)
            if (r8 == 0) goto L17
            if (r0 == 0) goto L98
            java.lang.Object r5 = r13.v(r4)
            fu2 r1 = defpackage.zq1.c(r0, r5, r1)
        L98:
            java.lang.Object r3 = defpackage.t01.c(r3, r9)
            r13.s(r4)
            r13.p()
            goto Lb0
        La3:
            qk2 r9 = defpackage.lh.z()
            boolean r8 = r13.r(r4, r8, r9)
            if (r8 == 0) goto L17
            r13.p()
        Lb0:
            int r4 = r4 + (-1)
            goto Lb
        Lb4:
            s40 r13 = r13.g()
            bk r13 = (defpackage.bk) r13
            if (r13 != 0) goto L8
        Lbc:
            if (r3 == 0) goto Le2
            boolean r13 = r3 instanceof java.util.ArrayList
            if (r13 != 0) goto Lc8
            sz2 r3 = (defpackage.sz2) r3
            r12.u0(r3)
            goto Le2
        Lc8:
            java.lang.String r13 = "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }"
            defpackage.v11.c(r3, r13)
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            int r13 = r3.size()
            int r13 = r13 - r2
        Ld4:
            if (r5 >= r13) goto Le2
            java.lang.Object r0 = r3.get(r13)
            sz2 r0 = (defpackage.sz2) r0
            r12.u0(r0)
            int r13 = r13 + (-1)
            goto Ld4
        Le2:
            if (r1 != 0) goto Le5
            return
        Le5:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kh.s0(bk):void");
    }

    private final void t0(sz2 sz2Var) {
        v0(sz2Var, true);
    }

    private final void u0(sz2 sz2Var) {
        v0(sz2Var, false);
    }

    private final boolean v(long j) {
        return j < L() || j < O() + ((long) this.m);
    }

    private final void v0(sz2 sz2Var, boolean z) {
        if (sz2Var instanceof wi) {
            n70 n70Var = (n70) sz2Var;
            b52.a aVar = b52.m;
            n70Var.i(b52.a(g52.a(z ? N() : P())));
        } else if (sz2Var instanceof j32) {
            xi xiVar = ((j32) sz2Var).m;
            b52.a aVar2 = b52.m;
            xiVar.i(b52.a(zj.b(zj.b.a(M()))));
        } else {
            if (sz2Var instanceof a) {
                ((a) sz2Var).j();
                return;
            }
            throw new IllegalStateException(("Unexpected waiter: " + sz2Var).toString());
        }
    }

    static /* synthetic */ Object w0(kh khVar, Object obj, n70 n70Var) {
        bk bkVar;
        bk bkVar2 = (bk) t.get(khVar);
        while (true) {
            long andIncrement = p.getAndIncrement(khVar);
            long j = andIncrement & 1152921504606846975L;
            boolean a0 = khVar.a0(andIncrement);
            int i = lh.b;
            long j2 = j / i;
            int i2 = (int) (j % i);
            if (bkVar2.o != j2) {
                bk K = khVar.K(j2, bkVar2);
                if (K != null) {
                    bkVar = K;
                } else if (a0) {
                    Object k0 = khVar.k0(obj, n70Var);
                    if (k0 == w11.c()) {
                        return k0;
                    }
                }
            } else {
                bkVar = bkVar2;
            }
            kh khVar2 = khVar;
            Object obj2 = obj;
            int F0 = khVar2.F0(bkVar, i2, obj2, j, null, a0);
            if (F0 == 0) {
                bkVar.b();
                break;
            }
            if (F0 == 1) {
                break;
            }
            if (F0 != 2) {
                if (F0 == 3) {
                    Object x0 = khVar2.x0(bkVar, i2, obj2, j, n70Var);
                    if (x0 == w11.c()) {
                        return x0;
                    }
                } else if (F0 != 4) {
                    if (F0 == 5) {
                        bkVar.b();
                    }
                    khVar = khVar2;
                    bkVar2 = bkVar;
                    obj = obj2;
                } else {
                    if (j < khVar2.O()) {
                        bkVar.b();
                    }
                    Object k02 = khVar2.k0(obj2, n70Var);
                    if (k02 == w11.c()) {
                        return k02;
                    }
                }
            } else if (a0) {
                bkVar.p();
                Object k03 = khVar2.k0(obj2, n70Var);
                if (k03 == w11.c()) {
                    return k03;
                }
            }
        }
        return qu2.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0100 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Object x0(defpackage.bk r17, int r18, java.lang.Object r19, long r20, defpackage.n70 r22) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kh.x0(bk, int, java.lang.Object, long, n70):java.lang.Object");
    }

    private final boolean y0(long j) {
        if (a0(j)) {
            return false;
        }
        return !v(j & 1152921504606846975L);
    }

    private final boolean z0(Object obj, Object obj2) {
        boolean B;
        boolean B2;
        if (obj instanceof j32) {
            v11.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>");
            j32 j32Var = (j32) obj;
            xi xiVar = j32Var.m;
            zj b2 = zj.b(zj.b.c(obj2));
            lr0 lr0Var = this.n;
            B2 = lh.B(xiVar, b2, lr0Var != null ? zq1.a(lr0Var, obj2, j32Var.m.e()) : null);
            return B2;
        }
        if (obj instanceof a) {
            v11.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
            return ((a) obj).i(obj2);
        }
        if (!(obj instanceof wi)) {
            throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
        }
        v11.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
        wi wiVar = (wi) obj;
        lr0 lr0Var2 = this.n;
        B = lh.B(wiVar, obj2, lr0Var2 != null ? zq1.a(lr0Var2, obj2, wiVar.e()) : null);
        return B;
    }

    protected boolean C(Throwable th, boolean z) {
        qk2 qk2Var;
        if (z) {
            e0();
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = w;
        qk2Var = lh.s;
        boolean a2 = u.a(atomicReferenceFieldUpdater, this, qk2Var, th);
        if (z) {
            f0();
        } else {
            g0();
        }
        F();
        i0();
        if (a2) {
            U();
        }
        return a2;
    }

    protected final void G(long j) {
        qk2 qk2Var;
        fu2 d2;
        bk bkVar = (bk) u.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = q;
            long j2 = atomicLongFieldUpdater.get(this);
            if (j < Math.max(this.m + j2, L())) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j2, 1 + j2)) {
                int i = lh.b;
                long j3 = j2 / i;
                int i2 = (int) (j2 % i);
                if (bkVar.o != j3) {
                    bk J = J(j3, bkVar);
                    if (J == null) {
                        continue;
                    } else {
                        bkVar = J;
                    }
                }
                bk bkVar2 = bkVar;
                Object D0 = D0(bkVar2, i2, j2, null);
                qk2Var = lh.o;
                if (D0 != qk2Var) {
                    bkVar2.b();
                    lr0 lr0Var = this.n;
                    if (lr0Var != null && (d2 = zq1.d(lr0Var, D0, null, 2, null)) != null) {
                        throw d2;
                    }
                } else if (j2 < Q()) {
                    bkVar2.b();
                }
                bkVar = bkVar2;
            }
        }
    }

    public final void J0(long j) {
        int i;
        long v2;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long v3;
        long v4;
        kh khVar = this;
        if (khVar.c0()) {
            return;
        }
        while (khVar.L() <= j) {
            khVar = this;
        }
        i = lh.c;
        for (int i2 = 0; i2 < i; i2++) {
            long L = khVar.L();
            if (L == (4611686018427387903L & s.get(khVar)) && L == khVar.L()) {
                return;
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = s;
        while (true) {
            long j2 = atomicLongFieldUpdater2.get(khVar);
            v2 = lh.v(j2 & 4611686018427387903L, true);
            if (atomicLongFieldUpdater2.compareAndSet(khVar, j2, v2)) {
                break;
            } else {
                khVar = this;
            }
        }
        while (true) {
            long L2 = khVar.L();
            atomicLongFieldUpdater = s;
            long j3 = atomicLongFieldUpdater.get(khVar);
            long j4 = j3 & 4611686018427387903L;
            boolean z = (4611686018427387904L & j3) != 0;
            if (L2 == j4 && L2 == khVar.L()) {
                break;
            }
            if (z) {
                khVar = this;
            } else {
                v3 = lh.v(j4, true);
                khVar = this;
                atomicLongFieldUpdater.compareAndSet(khVar, j3, v3);
            }
        }
        while (true) {
            long j5 = atomicLongFieldUpdater.get(khVar);
            v4 = lh.v(j5 & 4611686018427387903L, false);
            if (atomicLongFieldUpdater.compareAndSet(khVar, j5, v4)) {
                return;
            } else {
                khVar = this;
            }
        }
    }

    protected final Throwable M() {
        return (Throwable) w.get(this);
    }

    public final long O() {
        return q.get(this);
    }

    protected final Throwable P() {
        Throwable M = M();
        return M == null ? new y00("Channel was closed") : M;
    }

    public final long Q() {
        return p.get(this) & 1152921504606846975L;
    }

    public final boolean R() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = u;
            bk bkVar = (bk) atomicReferenceFieldUpdater.get(this);
            long O = O();
            if (Q() <= O) {
                return false;
            }
            int i = lh.b;
            long j = O / i;
            if (bkVar.o == j || (bkVar = J(j, bkVar)) != null) {
                bkVar.b();
                if (V(bkVar, (int) (O % i), O)) {
                    return true;
                }
                q.compareAndSet(this, O, O + 1);
            } else if (((bk) atomicReferenceFieldUpdater.get(this)).o < j) {
                return false;
            }
        }
    }

    public boolean Y() {
        return Z(p.get(this));
    }

    protected boolean b0() {
        return false;
    }

    @Override // defpackage.k32
    public final void c(CancellationException cancellationException) {
        w(cancellationException);
    }

    @Override // defpackage.kb2
    public void d(lr0 lr0Var) {
        qk2 qk2Var;
        qk2 qk2Var2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        qk2 qk2Var3;
        qk2 qk2Var4;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = x;
        if (u.a(atomicReferenceFieldUpdater2, this, null, lr0Var)) {
            return;
        }
        do {
            Object obj = atomicReferenceFieldUpdater2.get(this);
            qk2Var = lh.q;
            if (obj != qk2Var) {
                qk2Var2 = lh.r;
                if (obj == qk2Var2) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked");
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
            atomicReferenceFieldUpdater = x;
            qk2Var3 = lh.q;
            qk2Var4 = lh.r;
        } while (!u.a(atomicReferenceFieldUpdater, this, qk2Var3, qk2Var4));
        lr0Var.g(M());
    }

    @Override // defpackage.k32
    public Object f(n70 n70Var) {
        return q0(this, n70Var);
    }

    @Override // defpackage.k32
    public wj iterator() {
        return new a();
    }

    @Override // defpackage.kb2
    public Object l(Object obj, n70 n70Var) {
        return w0(this, obj, n70Var);
    }

    @Override // defpackage.k32
    public Object m() {
        Object obj;
        bk bkVar;
        qk2 qk2Var;
        qk2 qk2Var2;
        qk2 qk2Var3;
        long j = q.get(this);
        long j2 = p.get(this);
        if (Z(j2)) {
            return zj.b.a(M());
        }
        if (j >= (j2 & 1152921504606846975L)) {
            return zj.b.b();
        }
        obj = lh.k;
        bk bkVar2 = (bk) u.get(this);
        while (!Y()) {
            long andIncrement = q.getAndIncrement(this);
            int i = lh.b;
            long j3 = andIncrement / i;
            int i2 = (int) (andIncrement % i);
            if (bkVar2.o != j3) {
                bkVar = J(j3, bkVar2);
                if (bkVar == null) {
                    continue;
                }
            } else {
                bkVar = bkVar2;
            }
            Object D0 = D0(bkVar, i2, andIncrement, obj);
            qk2Var = lh.m;
            if (D0 == qk2Var) {
                sz2 sz2Var = obj instanceof sz2 ? (sz2) obj : null;
                if (sz2Var != null) {
                    o0(sz2Var, bkVar, i2);
                }
                J0(andIncrement);
                bkVar.p();
                return zj.b.b();
            }
            qk2Var2 = lh.o;
            if (D0 != qk2Var2) {
                qk2Var3 = lh.n;
                if (D0 == qk2Var3) {
                    throw new IllegalStateException("unexpected");
                }
                bkVar.b();
                return zj.b.c(D0);
            }
            if (andIncrement < Q()) {
                bkVar.b();
            }
            bkVar2 = bkVar;
        }
        return zj.b.a(M());
    }

    @Override // defpackage.kb2
    public boolean t(Throwable th) {
        return C(th, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x01c0, code lost:
    
        r3 = (defpackage.bk) r3.e();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 500
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kh.toString():java.lang.String");
    }

    public boolean w(Throwable th) {
        if (th == null) {
            th = new CancellationException("Channel was cancelled");
        }
        return C(th, true);
    }

    @Override // defpackage.kb2
    public Object y(Object obj) {
        Object obj2;
        bk bkVar;
        long j;
        kh khVar;
        if (y0(p.get(this))) {
            return zj.b.b();
        }
        obj2 = lh.j;
        bk bkVar2 = (bk) t.get(this);
        while (true) {
            long andIncrement = p.getAndIncrement(this);
            long j2 = 1152921504606846975L & andIncrement;
            boolean a0 = a0(andIncrement);
            int i = lh.b;
            long j3 = j2 / i;
            int i2 = (int) (j2 % i);
            if (bkVar2.o != j3) {
                bkVar = K(j3, bkVar2);
                if (bkVar != null) {
                    khVar = this;
                    j = j2;
                } else if (a0) {
                    return zj.b.a(P());
                }
            } else {
                bkVar = bkVar2;
                j = j2;
                khVar = this;
            }
            Object obj3 = obj;
            int F0 = khVar.F0(bkVar, i2, obj3, j, obj2, a0);
            bkVar2 = bkVar;
            if (F0 == 0) {
                bkVar2.b();
                return zj.b.c(qu2.a);
            }
            if (F0 == 1) {
                return zj.b.c(qu2.a);
            }
            if (F0 == 2) {
                if (a0) {
                    bkVar2.p();
                    return zj.b.a(P());
                }
                sz2 sz2Var = obj2 instanceof sz2 ? (sz2) obj2 : null;
                if (sz2Var != null) {
                    p0(sz2Var, bkVar2, i2);
                }
                bkVar2.p();
                return zj.b.b();
            }
            if (F0 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (F0 == 4) {
                if (j < O()) {
                    bkVar2.b();
                }
                return zj.b.a(P());
            }
            if (F0 == 5) {
                bkVar2.b();
            }
            obj = obj3;
        }
    }

    @Override // defpackage.kb2
    public boolean z() {
        return a0(p.get(this));
    }

    protected void i0() {
    }

    protected void m0() {
    }

    protected void n0() {
    }
}
