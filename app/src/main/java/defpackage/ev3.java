package defpackage;

import java.util.Arrays;
import java.util.Comparator;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class ev3 implements Comparator {
    final /* synthetic */ ws3 a;
    final /* synthetic */ v14 b;

    ev3(ws3 ws3Var, v14 v14Var) {
        this.a = ws3Var;
        this.b = v14Var;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        rt3 rt3Var = (rt3) obj;
        rt3 rt3Var2 = (rt3) obj2;
        ws3 ws3Var = this.a;
        v14 v14Var = this.b;
        if (rt3Var instanceof cu3) {
            return !(rt3Var2 instanceof cu3) ? 1 : 0;
        }
        if (rt3Var2 instanceof cu3) {
            return -1;
        }
        return ws3Var == null ? rt3Var.f().compareTo(rt3Var2.f()) : (int) i34.a(ws3Var.b(v14Var, Arrays.asList(rt3Var, rt3Var2)).e().doubleValue());
    }
}
