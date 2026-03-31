package com.google.firebase.messaging;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import defpackage.c92;
import defpackage.he3;
import defpackage.hz0;
import defpackage.ib1;
import defpackage.ie0;
import defpackage.iq0;
import defpackage.kq0;
import defpackage.l40;
import defpackage.m93;
import defpackage.n43;
import defpackage.q43;
import defpackage.qv2;
import defpackage.r40;
import defpackage.vp0;
import defpackage.x40;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
@Keep
/* loaded from: classes.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    public static /* synthetic */ FirebaseMessaging a(c92 c92Var, r40 r40Var) {
        vp0 vp0Var = (vp0) r40Var.a(vp0.class);
        he3.a(r40Var.a(kq0.class));
        return new FirebaseMessaging(vp0Var, null, r40Var.c(m93.class), r40Var.c(hz0.class), (iq0) r40Var.a(iq0.class), r40Var.f(c92Var), (qv2) r40Var.a(qv2.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<l40> getComponents() {
        final c92 a = c92.a(n43.class, q43.class);
        return Arrays.asList(l40.e(FirebaseMessaging.class).h(LIBRARY_NAME).b(ie0.k(vp0.class)).b(ie0.g(kq0.class)).b(ie0.i(m93.class)).b(ie0.i(hz0.class)).b(ie0.k(iq0.class)).b(ie0.h(a)).b(ie0.k(qv2.class)).f(new x40() { // from class: qq0
            @Override // defpackage.x40
            public final Object a(r40 r40Var) {
                return FirebaseMessagingRegistrar.a(c92.this, r40Var);
            }
        }).c().d(), ib1.b(LIBRARY_NAME, "25.0.1"));
    }
}
