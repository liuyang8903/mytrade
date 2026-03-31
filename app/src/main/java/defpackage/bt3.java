package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class bt3 {
    public static rt3 a(gt3 gt3Var, rt3 rt3Var, v14 v14Var, List list) {
        if (gt3Var.a(rt3Var.f())) {
            rt3 n = gt3Var.n(rt3Var.f());
            if (n instanceof ws3) {
                return ((ws3) n).b(v14Var, list);
            }
            throw new IllegalArgumentException(String.format("%s is not a function", rt3Var.f()));
        }
        if (!"hasOwnProperty".equals(rt3Var.f())) {
            throw new IllegalArgumentException(String.format("Object has no function %s", rt3Var.f()));
        }
        i34.h("hasOwnProperty", 1, list);
        return gt3Var.a(v14Var.b((rt3) list.get(0)).f()) ? rt3.j : rt3.k;
    }

    public static Iterator b(Map map) {
        return new et3(map.keySet().iterator());
    }
}
