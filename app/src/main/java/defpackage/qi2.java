package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class qi2 implements ra1, Serializable {
    public static final a p = new a(null);
    private static final AtomicReferenceFieldUpdater q = AtomicReferenceFieldUpdater.newUpdater(qi2.class, Object.class, "n");
    private volatile lv0 m;
    private volatile Object n;
    private final Object o;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        private a() {
        }
    }

    public qi2(lv0 lv0Var) {
        k61.e(lv0Var, "initializer");
        this.m = lv0Var;
        b73 b73Var = b73.a;
        this.n = b73Var;
        this.o = b73Var;
    }

    @Override // defpackage.ra1
    public boolean a() {
        return this.n != b73.a;
    }

    @Override // defpackage.ra1
    public Object getValue() {
        Object obj = this.n;
        b73 b73Var = b73.a;
        if (obj != b73Var) {
            return obj;
        }
        lv0 lv0Var = this.m;
        if (lv0Var != null) {
            Object invoke = lv0Var.invoke();
            if (x.a(q, this, b73Var, invoke)) {
                this.m = null;
                return invoke;
            }
        }
        return this.n;
    }

    public String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
