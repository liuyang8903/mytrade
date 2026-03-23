package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class j61 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface a {
        String a(Object obj);
    }

    public static n30 b(String str, String str2) {
        return n30.l(h61.a(str, str2), h61.class);
    }

    public static n30 c(final String str, final a aVar) {
        return n30.m(h61.class).b(mc0.k(Context.class)).f(new z30() { // from class: i61
            @Override // defpackage.z30
            public final Object a(t30 t30Var) {
                h61 a2;
                a2 = h61.a(str, aVar.a((Context) t30Var.a(Context.class)));
                return a2;
            }
        }).d();
    }
}
