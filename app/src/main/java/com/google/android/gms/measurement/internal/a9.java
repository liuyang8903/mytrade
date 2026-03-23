package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class a9 implements j9 {
    final /* synthetic */ d9 a;

    a9(d9 d9Var) {
        this.a = d9Var;
    }

    @Override // com.google.android.gms.measurement.internal.j9
    public final void a(String str, String str2, Bundle bundle) {
        n4 n4Var;
        n4 n4Var2;
        if (!TextUtils.isEmpty(str)) {
            this.a.a().z(new z8(this, str, "_err", bundle));
            return;
        }
        d9 d9Var = this.a;
        n4Var = d9Var.l;
        if (n4Var != null) {
            n4Var2 = d9Var.l;
            n4Var2.b().r().b("AppId not known when logging event", "_err");
        }
    }
}
