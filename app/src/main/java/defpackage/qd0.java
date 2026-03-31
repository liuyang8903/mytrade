package defpackage;

import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class qd0 implements m93 {
    private final String a;
    private final lx0 b;

    qd0(Set set, lx0 lx0Var) {
        this.a = d(set);
        this.b = lx0Var;
    }

    public static /* synthetic */ m93 b(r40 r40Var) {
        return new qd0(r40Var.e(gb1.class), lx0.a());
    }

    public static l40 c() {
        return l40.e(m93.class).b(ie0.m(gb1.class)).f(new x40() { // from class: pd0
            @Override // defpackage.x40
            public final Object a(r40 r40Var) {
                return qd0.b(r40Var);
            }
        }).d();
    }

    private static String d(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            gb1 gb1Var = (gb1) it.next();
            sb.append(gb1Var.b());
            sb.append('/');
            sb.append(gb1Var.c());
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    @Override // defpackage.m93
    public String a() {
        if (this.b.b().isEmpty()) {
            return this.a;
        }
        return this.a + ' ' + d(this.b.b());
    }
}
