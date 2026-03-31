package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ib1 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface a {
        String a(Object obj);
    }

    public static l40 b(String str, String str2) {
        return l40.l(gb1.a(str, str2), gb1.class);
    }

    public static l40 c(final String str, final a aVar) {
        return l40.m(gb1.class).b(ie0.k(Context.class)).f(new x40() { // from class: hb1
            @Override // defpackage.x40
            public final Object a(r40 r40Var) {
                gb1 a2;
                a2 = gb1.a(str, aVar.a((Context) r40Var.a(Context.class)));
                return a2;
            }
        }).d();
    }
}
