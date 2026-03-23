package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class ze2 {
    private final t52 a;
    private final AtomicBoolean b;
    private final t51 c;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends z41 implements jr0 {
        a() {
            super(0);
        }

        @Override // defpackage.jr0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final lk2 b() {
            return ze2.this.d();
        }
    }

    public ze2(t52 t52Var) {
        v11.e(t52Var, "database");
        this.a = t52Var;
        this.b = new AtomicBoolean(false);
        this.c = w51.a(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final lk2 d() {
        return this.a.f(e());
    }

    private final lk2 f() {
        return (lk2) this.c.getValue();
    }

    private final lk2 g(boolean z) {
        return z ? f() : d();
    }

    public lk2 b() {
        c();
        return g(this.b.compareAndSet(false, true));
    }

    protected void c() {
        this.a.c();
    }

    protected abstract String e();

    public void h(lk2 lk2Var) {
        v11.e(lk2Var, "statement");
        if (lk2Var == f()) {
            this.b.set(false);
        }
    }
}
