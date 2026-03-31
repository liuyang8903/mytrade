package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class td1 {
    private static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(td1.class, Object.class, "_cur$volatile");
    private volatile /* synthetic */ Object _cur$volatile;

    public td1(boolean z) {
        this._cur$volatile = new ud1(8, z);
    }

    public final boolean a(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        while (true) {
            ud1 ud1Var = (ud1) atomicReferenceFieldUpdater.get(this);
            int a2 = ud1Var.a(obj);
            if (a2 == 0) {
                return true;
            }
            if (a2 == 1) {
                x.a(a, this, ud1Var, ud1Var.l());
            } else if (a2 == 2) {
                return false;
            }
        }
    }

    public final void b() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        while (true) {
            ud1 ud1Var = (ud1) atomicReferenceFieldUpdater.get(this);
            if (ud1Var.d()) {
                return;
            } else {
                x.a(a, this, ud1Var, ud1Var.l());
            }
        }
    }

    public final int c() {
        return ((ud1) a.get(this)).g();
    }

    public final Object e() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        while (true) {
            ud1 ud1Var = (ud1) atomicReferenceFieldUpdater.get(this);
            Object m = ud1Var.m();
            if (m != ud1.h) {
                return m;
            }
            x.a(a, this, ud1Var, ud1Var.l());
        }
    }
}
