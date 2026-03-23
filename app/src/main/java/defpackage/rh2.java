package defpackage;

import defpackage.b52;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class rh2 extends x {
    private static final AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(rh2.class, Object.class, "_state");
    private volatile Object _state;

    @Override // defpackage.x
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(ph2 ph2Var) {
        qk2 qk2Var;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        if (atomicReferenceFieldUpdater.get(this) != null) {
            return false;
        }
        qk2Var = qh2.a;
        atomicReferenceFieldUpdater.set(this, qk2Var);
        return true;
    }

    public final Object e(n70 n70Var) {
        qk2 qk2Var;
        xi xiVar = new xi(w11.b(n70Var), 1);
        xiVar.D();
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        qk2Var = qh2.a;
        if (!u.a(atomicReferenceFieldUpdater, this, qk2Var, xiVar)) {
            b52.a aVar = b52.m;
            xiVar.i(b52.a(qu2.a));
        }
        Object z = xiVar.z();
        if (z == w11.c()) {
            la0.c(n70Var);
        }
        return z == w11.c() ? z : qu2.a;
    }

    @Override // defpackage.x
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public n70[] b(ph2 ph2Var) {
        a.set(this, null);
        return w.a;
    }

    public final void g() {
        qk2 qk2Var;
        qk2 qk2Var2;
        qk2 qk2Var3;
        qk2 qk2Var4;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                return;
            }
            qk2Var = qh2.b;
            if (obj == qk2Var) {
                return;
            }
            qk2Var2 = qh2.a;
            if (obj == qk2Var2) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = a;
                qk2Var3 = qh2.b;
                if (u.a(atomicReferenceFieldUpdater2, this, obj, qk2Var3)) {
                    return;
                }
            } else {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = a;
                qk2Var4 = qh2.a;
                if (u.a(atomicReferenceFieldUpdater3, this, obj, qk2Var4)) {
                    b52.a aVar = b52.m;
                    ((xi) obj).i(b52.a(qu2.a));
                    return;
                }
            }
        }
    }

    public final boolean h() {
        qk2 qk2Var;
        qk2 qk2Var2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        qk2Var = qh2.a;
        Object andSet = atomicReferenceFieldUpdater.getAndSet(this, qk2Var);
        v11.b(andSet);
        qk2Var2 = qh2.b;
        return andSet == qk2Var2;
    }
}
