package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class q81 {
    private static final AtomicReferenceFieldUpdater m = AtomicReferenceFieldUpdater.newUpdater(q81.class, Object.class, "_next");
    private static final AtomicReferenceFieldUpdater n = AtomicReferenceFieldUpdater.newUpdater(q81.class, Object.class, "_prev");
    private static final AtomicReferenceFieldUpdater o = AtomicReferenceFieldUpdater.newUpdater(q81.class, Object.class, "_removedRef");
    private volatile Object _next = this;
    private volatile Object _prev = this;
    private volatile Object _removedRef;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static abstract class a extends a9 {
        public final q81 b;
        public q81 c;

        public a(q81 q81Var) {
            this.b = q81Var;
        }

        @Override // defpackage.a9
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void b(q81 q81Var, Object obj) {
            boolean z = obj == null;
            q81 q81Var2 = z ? this.b : this.c;
            if (q81Var2 != null && u.a(q81.m, q81Var, this, q81Var2) && z) {
                q81 q81Var3 = this.b;
                q81 q81Var4 = this.c;
                v11.b(q81Var4);
                q81Var3.o(q81Var4);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0041, code lost:
    
        if (defpackage.u.a(r4, r3, r2, ((defpackage.g42) r5).a) != false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final defpackage.q81 l(defpackage.cr1 r9) {
        /*
            r8 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = defpackage.q81.n
            java.lang.Object r0 = r0.get(r8)
            q81 r0 = (defpackage.q81) r0
            r1 = 0
            r2 = r0
        La:
            r3 = r1
        Lb:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = defpackage.q81.m
            java.lang.Object r5 = r4.get(r2)
            if (r5 != r8) goto L1f
            if (r0 != r2) goto L16
            goto L28
        L16:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = defpackage.q81.n
            boolean r0 = defpackage.u.a(r1, r8, r0, r2)
            if (r0 != 0) goto L28
            goto L0
        L1f:
            boolean r6 = r8.u()
            if (r6 == 0) goto L26
            return r1
        L26:
            if (r5 != r9) goto L29
        L28:
            return r2
        L29:
            boolean r6 = r5 instanceof defpackage.cr1
            if (r6 == 0) goto L33
            cr1 r5 = (defpackage.cr1) r5
            r5.a(r2)
            goto L0
        L33:
            boolean r6 = r5 instanceof defpackage.g42
            if (r6 == 0) goto L4f
            if (r3 == 0) goto L46
            g42 r5 = (defpackage.g42) r5
            q81 r5 = r5.a
            boolean r2 = defpackage.u.a(r4, r3, r2, r5)
            if (r2 != 0) goto L44
            goto L0
        L44:
            r2 = r3
            goto La
        L46:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = defpackage.q81.n
            java.lang.Object r2 = r4.get(r2)
            q81 r2 = (defpackage.q81) r2
            goto Lb
        L4f:
            java.lang.String r3 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }"
            defpackage.v11.c(r5, r3)
            r3 = r5
            q81 r3 = (defpackage.q81) r3
            r7 = r3
            r3 = r2
            r2 = r7
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q81.l(cr1):q81");
    }

    private final q81 n(q81 q81Var) {
        while (q81Var.u()) {
            q81Var = (q81) n.get(q81Var);
        }
        return q81Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o(q81 q81Var) {
        q81 q81Var2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = n;
        do {
            q81Var2 = (q81) atomicReferenceFieldUpdater.get(q81Var);
            if (p() != q81Var) {
                return;
            }
        } while (!u.a(n, q81Var, q81Var2, this));
        if (u()) {
            q81Var.l(null);
        }
    }

    private final g42 x() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = o;
        g42 g42Var = (g42) atomicReferenceFieldUpdater.get(this);
        if (g42Var != null) {
            return g42Var;
        }
        g42 g42Var2 = new g42(this);
        atomicReferenceFieldUpdater.lazySet(this, g42Var2);
        return g42Var2;
    }

    public final boolean k(q81 q81Var) {
        n.lazySet(q81Var, this);
        m.lazySet(q81Var, this);
        while (p() == this) {
            if (u.a(m, this, this, q81Var)) {
                q81Var.o(this);
                return true;
            }
        }
        return false;
    }

    public final Object p() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof cr1)) {
                return obj;
            }
            ((cr1) obj).a(this);
        }
    }

    public final q81 s() {
        return p81.b(p());
    }

    public final q81 t() {
        q81 l = l(null);
        return l == null ? n((q81) n.get(this)) : l;
    }

    public String toString() {
        return new zx1(this) { // from class: q81.b
            @Override // defpackage.j41
            public Object get() {
                return ma0.a(this.n);
            }
        } + '@' + ma0.b(this);
    }

    public boolean u() {
        return p() instanceof g42;
    }

    public boolean v() {
        return w() == null;
    }

    public final q81 w() {
        Object p;
        q81 q81Var;
        do {
            p = p();
            if (p instanceof g42) {
                return ((g42) p).a;
            }
            if (p == this) {
                return (q81) p;
            }
            v11.c(p, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
            q81Var = (q81) p;
        } while (!u.a(m, this, p, q81Var.x()));
        q81Var.l(null);
        return null;
    }

    public final int y(q81 q81Var, q81 q81Var2, a aVar) {
        n.lazySet(q81Var, this);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m;
        atomicReferenceFieldUpdater.lazySet(q81Var, q81Var2);
        aVar.c = q81Var2;
        if (u.a(atomicReferenceFieldUpdater, this, q81Var2, aVar)) {
            return aVar.a(this) == null ? 1 : 2;
        }
        return 0;
    }
}
