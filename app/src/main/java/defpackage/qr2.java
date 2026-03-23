package defpackage;

import androidx.lifecycle.q;
import androidx.lifecycle.r;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class qr2 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a implements yp1, js0 {
        private final /* synthetic */ lr0 m;

        a(lr0 lr0Var) {
            v11.e(lr0Var, "function");
            this.m = lr0Var;
        }

        @Override // defpackage.js0
        public final as0 b() {
            return this.m;
        }

        @Override // defpackage.yp1
        public final /* synthetic */ void d(Object obj) {
            this.m.g(obj);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof yp1) && (obj instanceof js0)) {
                return v11.a(b(), ((js0) obj).b());
            }
            return false;
        }

        public final int hashCode() {
            return b().hashCode();
        }
    }

    public static final q b(q qVar, final lr0 lr0Var) {
        v11.e(qVar, "<this>");
        v11.e(lr0Var, "transform");
        final r rVar = qVar.i() ? new r(lr0Var.g(qVar.f())) : new r();
        rVar.r(qVar, new a(new lr0() { // from class: pr2
            @Override // defpackage.lr0
            public final Object g(Object obj) {
                qu2 c;
                c = qr2.c(r.this, lr0Var, obj);
                return c;
            }
        }));
        return rVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final qu2 c(r rVar, lr0 lr0Var, Object obj) {
        rVar.q(lr0Var.g(obj));
        return qu2.a;
    }
}
