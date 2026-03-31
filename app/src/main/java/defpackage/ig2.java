package defpackage;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ig2 {
    private static final void b(j91 j91Var, Map map, dw0 dw0Var) {
        int d = j91Var.a().d();
        for (int i = 0; i < d; i++) {
            String e = j91Var.a().e(i);
            ur1 ur1Var = (ur1) map.get(e);
            if (ur1Var == null) {
                throw new IllegalStateException(("Cannot locate NavType for argument [" + e + ']').toString());
            }
            dw0Var.b(Integer.valueOf(i), e, ur1Var);
        }
    }

    public static final int c(j91 j91Var) {
        k61.e(j91Var, "<this>");
        int hashCode = j91Var.a().a().hashCode();
        int d = j91Var.a().d();
        for (int i = 0; i < d; i++) {
            hashCode = (hashCode * 31) + j91Var.a().e(i).hashCode();
        }
        return hashCode;
    }

    public static final String d(Object obj, Map map) {
        k61.e(obj, "route");
        k61.e(map, "typeMap");
        j91 a = vn2.a(kd2.b(obj.getClass()));
        final Map B = new gg2(a, map).B(obj);
        final fg2 fg2Var = new fg2(a);
        b(a, map, new dw0() { // from class: hg2
            @Override // defpackage.dw0
            public final Object b(Object obj2, Object obj3, Object obj4) {
                b83 e;
                e = ig2.e(B, fg2Var, ((Integer) obj2).intValue(), (String) obj3, (ur1) obj4);
                return e;
            }
        });
        return fg2Var.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 e(Map map, fg2 fg2Var, int i, String str, ur1 ur1Var) {
        k61.e(str, "argName");
        k61.e(ur1Var, "navType");
        Object obj = map.get(str);
        k61.b(obj);
        fg2Var.c(i, str, ur1Var, (List) obj);
        return b83.a;
    }
}
