package com.google.firebase.messaging;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import defpackage.as2;
import defpackage.av0;
import defpackage.g03;
import defpackage.j61;
import defpackage.km0;
import defpackage.mc0;
import defpackage.n30;
import defpackage.rj2;
import defpackage.sz1;
import defpackage.t30;
import defpackage.wv2;
import defpackage.xm0;
import defpackage.xr2;
import defpackage.z30;
import defpackage.zm0;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
@Keep
/* loaded from: classes.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    public static /* synthetic */ FirebaseMessaging a(sz1 sz1Var, t30 t30Var) {
        km0 km0Var = (km0) t30Var.a(km0.class);
        g03.a(t30Var.a(zm0.class));
        return new FirebaseMessaging(km0Var, null, t30Var.c(wv2.class), t30Var.c(av0.class), (xm0) t30Var.a(xm0.class), t30Var.f(sz1Var), (rj2) t30Var.a(rj2.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<n30> getComponents() {
        final sz1 a = sz1.a(xr2.class, as2.class);
        return Arrays.asList(n30.e(FirebaseMessaging.class).h(LIBRARY_NAME).b(mc0.k(km0.class)).b(mc0.g(zm0.class)).b(mc0.i(wv2.class)).b(mc0.i(av0.class)).b(mc0.k(xm0.class)).b(mc0.h(a)).b(mc0.k(rj2.class)).f(new z30() { // from class: fn0
            @Override // defpackage.z30
            public final Object a(t30 t30Var) {
                return FirebaseMessagingRegistrar.a(sz1.this, t30Var);
            }
        }).c().d(), j61.b(LIBRARY_NAME, "24.1.2"));
    }
}
