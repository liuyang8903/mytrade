package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class a82 implements t51, Serializable {
    public static final a p = new a(null);
    private static final AtomicReferenceFieldUpdater q = AtomicReferenceFieldUpdater.newUpdater(a82.class, Object.class, "n");
    private volatile jr0 m;
    private volatile Object n;
    private final Object o;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        private a() {
        }
    }

    public a82(jr0 jr0Var) {
        v11.e(jr0Var, "initializer");
        this.m = jr0Var;
        tt2 tt2Var = tt2.a;
        this.n = tt2Var;
        this.o = tt2Var;
    }

    @Override // defpackage.t51
    public boolean a() {
        return this.n != tt2.a;
    }

    @Override // defpackage.t51
    public Object getValue() {
        Object obj = this.n;
        tt2 tt2Var = tt2.a;
        if (obj != tt2Var) {
            return obj;
        }
        jr0 jr0Var = this.m;
        if (jr0Var != null) {
            Object b = jr0Var.b();
            if (u.a(q, this, tt2Var, b)) {
                this.m = null;
                return b;
            }
        }
        return this.n;
    }

    public String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
