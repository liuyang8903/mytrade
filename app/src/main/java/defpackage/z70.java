package defpackage;

import defpackage.q70;
import defpackage.z70;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public interface z70 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public static z70 b(z70 z70Var, z70 z70Var2) {
            v11.e(z70Var2, "context");
            return z70Var2 == sh0.m ? z70Var : (z70) z70Var2.s(z70Var, new zr0() { // from class: y70
                @Override // defpackage.zr0
                public final Object r(Object obj, Object obj2) {
                    z70 c;
                    c = z70.a.c((z70) obj, (z70.b) obj2);
                    return c;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static z70 c(z70 z70Var, b bVar) {
            v11.e(z70Var, "acc");
            v11.e(bVar, "element");
            z70 v = z70Var.v(bVar.getKey());
            sh0 sh0Var = sh0.m;
            if (v == sh0Var) {
                return bVar;
            }
            q70.b bVar2 = q70.b;
            q70 q70Var = (q70) v.b(bVar2);
            if (q70Var == null) {
                return new d20(v, bVar);
            }
            z70 v2 = v.v(bVar2);
            return v2 == sh0Var ? new d20(bVar, q70Var) : new d20(new d20(v2, bVar), q70Var);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface b extends z70 {

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        public static final class a {
            public static Object a(b bVar, Object obj, zr0 zr0Var) {
                v11.e(zr0Var, "operation");
                return zr0Var.r(obj, bVar);
            }

            public static b b(b bVar, c cVar) {
                v11.e(cVar, "key");
                if (!v11.a(bVar.getKey(), cVar)) {
                    return null;
                }
                v11.c(bVar, "null cannot be cast to non-null type E of kotlin.coroutines.CoroutineContext.Element.get");
                return bVar;
            }

            public static z70 c(b bVar, c cVar) {
                v11.e(cVar, "key");
                return v11.a(bVar.getKey(), cVar) ? sh0.m : bVar;
            }

            public static z70 d(b bVar, z70 z70Var) {
                v11.e(z70Var, "context");
                return a.b(bVar, z70Var);
            }
        }

        @Override // defpackage.z70
        b b(c cVar);

        c getKey();
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface c {
    }

    z70 N(z70 z70Var);

    b b(c cVar);

    Object s(Object obj, zr0 zr0Var);

    z70 v(c cVar);
}
