package defpackage;

import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class sb0 implements wv2 {
    private final String a;
    private final ht0 b;

    sb0(Set set, ht0 ht0Var) {
        this.a = d(set);
        this.b = ht0Var;
    }

    public static /* synthetic */ wv2 b(t30 t30Var) {
        return new sb0(t30Var.e(h61.class), ht0.a());
    }

    public static n30 c() {
        return n30.e(wv2.class).b(mc0.m(h61.class)).f(new z30() { // from class: rb0
            @Override // defpackage.z30
            public final Object a(t30 t30Var) {
                return sb0.b(t30Var);
            }
        }).d();
    }

    private static String d(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            h61 h61Var = (h61) it.next();
            sb.append(h61Var.b());
            sb.append('/');
            sb.append(h61Var.c());
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    @Override // defpackage.wv2
    public String a() {
        if (this.b.b().isEmpty()) {
            return this.a;
        }
        return this.a + ' ' + d(this.b.b());
    }
}
