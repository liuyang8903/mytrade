package defpackage;

import androidx.lifecycle.q;
import androidx.lifecycle.r;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class h43 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a implements zx1, lw0 {
        private final /* synthetic */ nv0 m;

        a(nv0 nv0Var) {
            k61.e(nv0Var, "function");
            this.m = nv0Var;
        }

        @Override // defpackage.lw0
        public final cw0 b() {
            return this.m;
        }

        @Override // defpackage.zx1
        public final /* synthetic */ void d(Object obj) {
            this.m.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof zx1) && (obj instanceof lw0)) {
                return k61.a(b(), ((lw0) obj).b());
            }
            return false;
        }

        public final int hashCode() {
            return b().hashCode();
        }
    }

    public static final q b(q qVar, final nv0 nv0Var) {
        k61.e(qVar, "<this>");
        k61.e(nv0Var, "transform");
        final r rVar = qVar.i() ? new r(nv0Var.invoke(qVar.f())) : new r();
        rVar.r(qVar, new a(new nv0() { // from class: g43
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                b83 c;
                c = h43.c(r.this, nv0Var, obj);
                return c;
            }
        }));
        return rVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 c(r rVar, nv0 nv0Var, Object obj) {
        rVar.q(nv0Var.invoke(obj));
        return b83.a;
    }
}
