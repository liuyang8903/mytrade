package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class r81 {
    private static final AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(r81.class, Object.class, "_cur");
    private volatile Object _cur;

    public r81(boolean z) {
        this._cur = new s81(8, z);
    }

    public final boolean a(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        while (true) {
            s81 s81Var = (s81) atomicReferenceFieldUpdater.get(this);
            int a2 = s81Var.a(obj);
            if (a2 == 0) {
                return true;
            }
            if (a2 == 1) {
                u.a(a, this, s81Var, s81Var.i());
            } else if (a2 == 2) {
                return false;
            }
        }
    }

    public final void b() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        while (true) {
            s81 s81Var = (s81) atomicReferenceFieldUpdater.get(this);
            if (s81Var.d()) {
                return;
            } else {
                u.a(a, this, s81Var, s81Var.i());
            }
        }
    }

    public final int c() {
        return ((s81) a.get(this)).f();
    }

    public final Object d() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        while (true) {
            s81 s81Var = (s81) atomicReferenceFieldUpdater.get(this);
            Object j = s81Var.j();
            if (j != s81.h) {
                return j;
            }
            u.a(a, this, s81Var, s81Var.i());
        }
    }
}
