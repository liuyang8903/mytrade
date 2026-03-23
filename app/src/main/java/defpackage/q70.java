package defpackage;

import defpackage.z70;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public interface q70 extends z70.b {
    public static final b b = b.m;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public static z70.b a(q70 q70Var, z70.c cVar) {
            v11.e(cVar, "key");
            if (!(cVar instanceof i)) {
                if (q70.b != cVar) {
                    return null;
                }
                v11.c(q70Var, "null cannot be cast to non-null type E of kotlin.coroutines.ContinuationInterceptor.get");
                return q70Var;
            }
            i iVar = (i) cVar;
            if (iVar.a(q70Var.getKey())) {
                z70.b b = iVar.b(q70Var);
                if (cq1.a(b)) {
                    return b;
                }
            }
            return null;
        }

        public static z70 b(q70 q70Var, z70.c cVar) {
            v11.e(cVar, "key");
            if (!(cVar instanceof i)) {
                return q70.b == cVar ? sh0.m : q70Var;
            }
            i iVar = (i) cVar;
            return (!iVar.a(q70Var.getKey()) || iVar.b(q70Var) == null) ? q70Var : sh0.m;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b implements z70.c {
        static final /* synthetic */ b m = new b();

        private b() {
        }
    }

    n70 I(n70 n70Var);

    void j(n70 n70Var);
}
