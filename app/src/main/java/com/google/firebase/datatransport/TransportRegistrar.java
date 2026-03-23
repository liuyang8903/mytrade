package com.google.firebase.datatransport;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.android.datatransport.cct.a;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.datatransport.TransportRegistrar;
import defpackage.as2;
import defpackage.e61;
import defpackage.is2;
import defpackage.j61;
import defpackage.mc0;
import defpackage.n30;
import defpackage.sz1;
import defpackage.t30;
import defpackage.xr2;
import defpackage.z30;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
@Keep
/* loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    public static /* synthetic */ as2 a(t30 t30Var) {
        is2.f((Context) t30Var.a(Context.class));
        return is2.c().g(a.g);
    }

    public static /* synthetic */ as2 b(t30 t30Var) {
        is2.f((Context) t30Var.a(Context.class));
        return is2.c().g(a.h);
    }

    public static /* synthetic */ as2 c(t30 t30Var) {
        is2.f((Context) t30Var.a(Context.class));
        return is2.c().g(a.h);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<n30> getComponents() {
        return Arrays.asList(n30.e(as2.class).h(LIBRARY_NAME).b(mc0.k(Context.class)).f(new z30() { // from class: fs2
            @Override // defpackage.z30
            public final Object a(t30 t30Var) {
                return TransportRegistrar.c(t30Var);
            }
        }).d(), n30.c(sz1.a(e61.class, as2.class)).b(mc0.k(Context.class)).f(new z30() { // from class: gs2
            @Override // defpackage.z30
            public final Object a(t30 t30Var) {
                return TransportRegistrar.b(t30Var);
            }
        }).d(), n30.c(sz1.a(xr2.class, as2.class)).b(mc0.k(Context.class)).f(new z30() { // from class: hs2
            @Override // defpackage.z30
            public final Object a(t30 t30Var) {
                return TransportRegistrar.a(t30Var);
            }
        }).d(), j61.b(LIBRARY_NAME, "18.2.0"));
    }
}
