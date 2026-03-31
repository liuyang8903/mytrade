package defpackage;

import defpackage.la0;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class do1 extends la0 {
    public do1() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // defpackage.la0
    public Object a(la0.c cVar) {
        k61.e(cVar, "key");
        return b().get(cVar);
    }

    public final void c(la0.c cVar, Object obj) {
        k61.e(cVar, "key");
        b().put(cVar, obj);
    }

    public do1(Map map) {
        k61.e(map, "initialExtras");
        b().putAll(map);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public do1(la0 la0Var) {
        this(la0Var.b());
        k61.e(la0Var, "initialExtras");
    }

    public /* synthetic */ do1(la0 la0Var, int i, qc0 qc0Var) {
        this((i & 1) != 0 ? la0.b.c : la0Var);
    }
}
