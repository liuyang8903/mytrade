package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class sd1 {
    private static final /* synthetic */ AtomicReferenceFieldUpdater m = AtomicReferenceFieldUpdater.newUpdater(sd1.class, Object.class, "_next$volatile");
    private static final /* synthetic */ AtomicReferenceFieldUpdater n = AtomicReferenceFieldUpdater.newUpdater(sd1.class, Object.class, "_prev$volatile");
    private static final /* synthetic */ AtomicReferenceFieldUpdater o = AtomicReferenceFieldUpdater.newUpdater(sd1.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
    
        if (defpackage.x.a(defpackage.sd1.m, r3, r2, ((defpackage.zd2) r4).a) != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0025, code lost:
    
        return r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final defpackage.sd1 i() {
        /*
            r7 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = p()
            java.lang.Object r0 = r0.get(r7)
            sd1 r0 = (defpackage.sd1) r0
            r1 = 0
            r2 = r0
        Lc:
            r3 = r1
        Ld:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = o()
            java.lang.Object r4 = r4.get(r2)
            if (r4 != r7) goto L26
            if (r0 != r2) goto L1a
            goto L25
        L1a:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = p()
            boolean r0 = defpackage.x.a(r1, r7, r0, r2)
            if (r0 != 0) goto L25
            goto L0
        L25:
            return r2
        L26:
            boolean r5 = r7.r()
            if (r5 == 0) goto L2d
            return r1
        L2d:
            boolean r5 = r4 instanceof defpackage.zd2
            if (r5 == 0) goto L4f
            if (r3 == 0) goto L44
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = o()
            zd2 r4 = (defpackage.zd2) r4
            sd1 r4 = r4.a
            boolean r2 = defpackage.x.a(r5, r3, r2, r4)
            if (r2 != 0) goto L42
            goto L0
        L42:
            r2 = r3
            goto Lc
        L44:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = p()
            java.lang.Object r2 = r4.get(r2)
            sd1 r2 = (defpackage.sd1) r2
            goto Ld
        L4f:
            java.lang.String r3 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode"
            defpackage.k61.c(r4, r3)
            r3 = r4
            sd1 r3 = (defpackage.sd1) r3
            r6 = r3
            r3 = r2
            r2 = r6
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sd1.i():sd1");
    }

    private final sd1 j(sd1 sd1Var) {
        while (sd1Var.r()) {
            sd1Var = (sd1) n.get(sd1Var);
        }
        return sd1Var;
    }

    private final void k(sd1 sd1Var) {
        sd1 sd1Var2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = n;
        do {
            sd1Var2 = (sd1) atomicReferenceFieldUpdater.get(sd1Var);
            if (l() != sd1Var) {
                return;
            }
        } while (!x.a(n, sd1Var, sd1Var2, this));
        if (r()) {
            sd1Var.i();
        }
    }

    private final zd2 u() {
        zd2 zd2Var = (zd2) o.get(this);
        if (zd2Var != null) {
            return zd2Var;
        }
        zd2 zd2Var2 = new zd2(this);
        o.set(this, zd2Var2);
        return zd2Var2;
    }

    public final boolean a(sd1 sd1Var, int i) {
        sd1 n2;
        do {
            n2 = n();
            if (n2 instanceof cc1) {
                return (((cc1) n2).p & i) == 0 && n2.a(sd1Var, i);
            }
        } while (!n2.e(sd1Var, this));
        return true;
    }

    public final boolean e(sd1 sd1Var, sd1 sd1Var2) {
        n.set(sd1Var, this);
        m.set(sd1Var, sd1Var2);
        if (!x.a(m, this, sd1Var2, sd1Var)) {
            return false;
        }
        sd1Var.k(sd1Var2);
        return true;
    }

    public final boolean g(sd1 sd1Var) {
        n.set(sd1Var, this);
        m.set(sd1Var, this);
        while (l() == this) {
            if (x.a(m, this, this, sd1Var)) {
                sd1Var.k(this);
                return true;
            }
        }
        return false;
    }

    public final void h(int i) {
        a(new cc1(i), i);
    }

    public final Object l() {
        return m.get(this);
    }

    public final sd1 m() {
        sd1 sd1Var;
        Object l = l();
        zd2 zd2Var = l instanceof zd2 ? (zd2) l : null;
        if (zd2Var != null && (sd1Var = zd2Var.a) != null) {
            return sd1Var;
        }
        k61.c(l, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        return (sd1) l;
    }

    public final sd1 n() {
        sd1 i = i();
        return i == null ? j((sd1) n.get(this)) : i;
    }

    public boolean r() {
        return l() instanceof zd2;
    }

    public boolean s() {
        return t() == null;
    }

    public final sd1 t() {
        Object l;
        sd1 sd1Var;
        do {
            l = l();
            if (l instanceof zd2) {
                return ((zd2) l).a;
            }
            if (l == this) {
                return (sd1) l;
            }
            k61.c(l, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
            sd1Var = (sd1) l;
        } while (!x.a(m, this, l, sd1Var.u()));
        sd1Var.i();
        return null;
    }

    public String toString() {
        return new e72(this) { // from class: sd1.a
            @Override // defpackage.f91
            public Object get() {
                return kc0.a(this.n);
            }
        } + '@' + kc0.b(this);
    }
}
