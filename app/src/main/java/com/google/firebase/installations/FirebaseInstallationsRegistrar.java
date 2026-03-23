package com.google.firebase.installations;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import defpackage.gf;
import defpackage.j61;
import defpackage.km0;
import defpackage.lb;
import defpackage.mc0;
import defpackage.n30;
import defpackage.rm0;
import defpackage.sz1;
import defpackage.t30;
import defpackage.xm0;
import defpackage.yu0;
import defpackage.z30;
import defpackage.zu0;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
@Keep
/* loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    public static /* synthetic */ xm0 a(t30 t30Var) {
        return new c((km0) t30Var.a(km0.class), t30Var.c(zu0.class), (ExecutorService) t30Var.g(sz1.a(lb.class, ExecutorService.class)), rm0.a((Executor) t30Var.g(sz1.a(gf.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<n30> getComponents() {
        return Arrays.asList(n30.e(xm0.class).h(LIBRARY_NAME).b(mc0.k(km0.class)).b(mc0.i(zu0.class)).b(mc0.j(sz1.a(lb.class, ExecutorService.class))).b(mc0.j(sz1.a(gf.class, Executor.class))).f(new z30() { // from class: ym0
            @Override // defpackage.z30
            public final Object a(t30 t30Var) {
                return FirebaseInstallationsRegistrar.a(t30Var);
            }
        }).d(), yu0.a(), j61.b(LIBRARY_NAME, "17.2.0"));
    }
}
