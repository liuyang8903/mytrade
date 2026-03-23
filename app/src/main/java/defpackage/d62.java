package defpackage;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class d62 {
    private static final void b(m41 m41Var, Map map, bs0 bs0Var) {
        int d = m41Var.a().d();
        for (int i = 0; i < d; i++) {
            String e = m41Var.a().e(i);
            ml1 ml1Var = (ml1) map.get(e);
            if (ml1Var == null) {
                throw new IllegalStateException(("Cannot locate NavType for argument [" + e + ']').toString());
            }
            bs0Var.f(Integer.valueOf(i), e, ml1Var);
        }
    }

    public static final int c(m41 m41Var) {
        v11.e(m41Var, "<this>");
        int hashCode = m41Var.a().a().hashCode();
        int d = m41Var.a().d();
        for (int i = 0; i < d; i++) {
            hashCode = (hashCode * 31) + m41Var.a().e(i).hashCode();
        }
        return hashCode;
    }

    public static final String d(Object obj, Map map) {
        v11.e(obj, "route");
        v11.e(map, "typeMap");
        m41 a = tc2.a(s32.b(obj.getClass()));
        final Map B = new b62(a, map).B(obj);
        final a62 a62Var = new a62(a);
        b(a, map, new bs0() { // from class: c62
            @Override // defpackage.bs0
            public final Object f(Object obj2, Object obj3, Object obj4) {
                qu2 e;
                e = d62.e(B, a62Var, ((Integer) obj2).intValue(), (String) obj3, (ml1) obj4);
                return e;
            }
        });
        return a62Var.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final qu2 e(Map map, a62 a62Var, int i, String str, ml1 ml1Var) {
        v11.e(str, "argName");
        v11.e(ml1Var, "navType");
        Object obj = map.get(str);
        v11.b(obj);
        a62Var.c(i, str, ml1Var, (List) obj);
        return qu2.a;
    }
}
