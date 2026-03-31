package com.google.firebase.installations;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import defpackage.c92;
import defpackage.cq0;
import defpackage.fz0;
import defpackage.gz0;
import defpackage.ib1;
import defpackage.ie0;
import defpackage.iq0;
import defpackage.l40;
import defpackage.pb;
import defpackage.pf;
import defpackage.r40;
import defpackage.vp0;
import defpackage.x40;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
@Keep
/* loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    public static /* synthetic */ iq0 a(r40 r40Var) {
        return new c((vp0) r40Var.a(vp0.class), r40Var.c(gz0.class), (ExecutorService) r40Var.g(c92.a(pb.class, ExecutorService.class)), cq0.a((Executor) r40Var.g(c92.a(pf.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<l40> getComponents() {
        return Arrays.asList(l40.e(iq0.class).h(LIBRARY_NAME).b(ie0.k(vp0.class)).b(ie0.i(gz0.class)).b(ie0.j(c92.a(pb.class, ExecutorService.class))).b(ie0.j(c92.a(pf.class, Executor.class))).f(new x40() { // from class: jq0
            @Override // defpackage.x40
            public final Object a(r40 r40Var) {
                return FirebaseInstallationsRegistrar.a(r40Var);
            }
        }).d(), fz0.a(), ib1.b(LIBRARY_NAME, "18.0.0"));
    }
}
