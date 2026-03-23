package defpackage;

import android.os.Bundle;
import defpackage.r82;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class r82 {
    public static final a c = new a(null);
    private final t82 a;
    private final p82 b;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final qu2 c(u82 u82Var) {
            u82Var.E().a(new l32(u82Var));
            return qu2.a;
        }

        public final r82 b(final u82 u82Var) {
            v11.e(u82Var, "owner");
            return new r82(new t82(u82Var, new jr0() { // from class: q82
                @Override // defpackage.jr0
                public final Object b() {
                    qu2 c;
                    c = r82.a.c(u82.this);
                    return c;
                }
            }), null);
        }

        private a() {
        }
    }

    public /* synthetic */ r82(t82 t82Var, sa0 sa0Var) {
        this(t82Var);
    }

    public static final r82 a(u82 u82Var) {
        return c.b(u82Var);
    }

    public final p82 b() {
        return this.b;
    }

    public final void c() {
        this.a.f();
    }

    public final void d(Bundle bundle) {
        this.a.h(bundle);
    }

    public final void e(Bundle bundle) {
        v11.e(bundle, "outBundle");
        this.a.i(bundle);
    }

    private r82(t82 t82Var) {
        this.a = t82Var;
        this.b = new p82(t82Var);
    }
}
