package defpackage;

import android.os.Bundle;
import defpackage.hj2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class hj2 {
    public static final a c = new a(null);
    private final jj2 a;
    private final fj2 b;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final b83 c(kj2 kj2Var) {
            kj2Var.G().a(new cd2(kj2Var));
            return b83.a;
        }

        public final hj2 b(final kj2 kj2Var) {
            k61.e(kj2Var, "owner");
            return new hj2(new jj2(kj2Var, new lv0() { // from class: gj2
                @Override // defpackage.lv0
                public final Object invoke() {
                    b83 c;
                    c = hj2.a.c(kj2.this);
                    return c;
                }
            }), null);
        }

        private a() {
        }
    }

    public /* synthetic */ hj2(jj2 jj2Var, qc0 qc0Var) {
        this(jj2Var);
    }

    public static final hj2 a(kj2 kj2Var) {
        return c.b(kj2Var);
    }

    public final fj2 b() {
        return this.b;
    }

    public final void c() {
        this.a.f();
    }

    public final void d(Bundle bundle) {
        this.a.h(bundle);
    }

    public final void e(Bundle bundle) {
        k61.e(bundle, "outBundle");
        this.a.i(bundle);
    }

    private hj2(jj2 jj2Var) {
        this.a = jj2Var;
        this.b = new fj2(jj2Var);
    }
}
