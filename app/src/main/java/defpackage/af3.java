package defpackage;

import java.util.Arrays;
import java.util.Comparator;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class af3 implements Comparator {
    final /* synthetic */ sc3 a;
    final /* synthetic */ rl3 b;

    af3(sc3 sc3Var, rl3 rl3Var) {
        this.a = sc3Var;
        this.b = rl3Var;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        nd3 nd3Var = (nd3) obj;
        nd3 nd3Var2 = (nd3) obj2;
        sc3 sc3Var = this.a;
        rl3 rl3Var = this.b;
        if (nd3Var instanceof yd3) {
            return !(nd3Var2 instanceof yd3) ? 1 : 0;
        }
        if (nd3Var2 instanceof yd3) {
            return -1;
        }
        return sc3Var == null ? nd3Var.f().compareTo(nd3Var2.f()) : (int) en3.a(sc3Var.a(rl3Var, Arrays.asList(nd3Var, nd3Var2)).e().doubleValue());
    }
}
