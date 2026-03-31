package com.google.firebase.datatransport;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.android.datatransport.cct.a;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.datatransport.TransportRegistrar;
import defpackage.c92;
import defpackage.db1;
import defpackage.ib1;
import defpackage.ie0;
import defpackage.l40;
import defpackage.n43;
import defpackage.q43;
import defpackage.r40;
import defpackage.x40;
import defpackage.y43;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
@Keep
/* loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    public static /* synthetic */ q43 a(r40 r40Var) {
        y43.f((Context) r40Var.a(Context.class));
        return y43.c().g(a.g);
    }

    public static /* synthetic */ q43 b(r40 r40Var) {
        y43.f((Context) r40Var.a(Context.class));
        return y43.c().g(a.h);
    }

    public static /* synthetic */ q43 c(r40 r40Var) {
        y43.f((Context) r40Var.a(Context.class));
        return y43.c().g(a.h);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<l40> getComponents() {
        return Arrays.asList(l40.e(q43.class).h(LIBRARY_NAME).b(ie0.k(Context.class)).f(new x40() { // from class: v43
            @Override // defpackage.x40
            public final Object a(r40 r40Var) {
                return TransportRegistrar.c(r40Var);
            }
        }).d(), l40.c(c92.a(db1.class, q43.class)).b(ie0.k(Context.class)).f(new x40() { // from class: w43
            @Override // defpackage.x40
            public final Object a(r40 r40Var) {
                return TransportRegistrar.b(r40Var);
            }
        }).d(), l40.c(c92.a(n43.class, q43.class)).b(ie0.k(Context.class)).f(new x40() { // from class: x43
            @Override // defpackage.x40
            public final Object a(r40 r40Var) {
                return TransportRegistrar.a(r40Var);
            }
        }).d(), ib1.b(LIBRARY_NAME, "18.2.0"));
    }
}
