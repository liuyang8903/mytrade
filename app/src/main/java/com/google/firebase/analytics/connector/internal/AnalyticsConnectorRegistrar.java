package com.google.firebase.analytics.connector.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.ib1;
import defpackage.ie0;
import defpackage.l40;
import defpackage.m4;
import defpackage.n4;
import defpackage.qv2;
import defpackage.r40;
import defpackage.vp0;
import defpackage.x40;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
@Keep
/* loaded from: classes.dex */
public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    @SuppressLint({"MissingPermission"})
    public List<l40> getComponents() {
        return Arrays.asList(l40.e(m4.class).b(ie0.k(vp0.class)).b(ie0.k(Context.class)).b(ie0.k(qv2.class)).f(new x40() { // from class: com.google.firebase.analytics.connector.internal.a
            @Override // defpackage.x40
            public final Object a(r40 r40Var) {
                m4 c;
                c = n4.c((vp0) r40Var.a(vp0.class), (Context) r40Var.a(Context.class), (qv2) r40Var.a(qv2.class));
                return c;
            }
        }).e().d(), ib1.b("fire-analytics", "21.1.1"));
    }
}
