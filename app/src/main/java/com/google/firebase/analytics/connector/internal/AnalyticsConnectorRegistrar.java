package com.google.firebase.analytics.connector.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.j61;
import defpackage.km0;
import defpackage.mc0;
import defpackage.n30;
import defpackage.rj2;
import defpackage.s4;
import defpackage.t30;
import defpackage.t4;
import defpackage.z30;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
@Keep
/* loaded from: classes.dex */
public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    @SuppressLint({"MissingPermission"})
    public List<n30> getComponents() {
        return Arrays.asList(n30.e(s4.class).b(mc0.k(km0.class)).b(mc0.k(Context.class)).b(mc0.k(rj2.class)).f(new z30() { // from class: com.google.firebase.analytics.connector.internal.a
            @Override // defpackage.z30
            public final Object a(t30 t30Var) {
                s4 c;
                c = t4.c((km0) t30Var.a(km0.class), (Context) t30Var.a(Context.class), (rj2) t30Var.a(rj2.class));
                return c;
            }
        }).e().d(), j61.b("fire-analytics", "21.1.1"));
    }
}
