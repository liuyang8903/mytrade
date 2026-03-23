package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class a6 implements j9 {
    final /* synthetic */ m6 a;

    a6(m6 m6Var) {
        this.a = m6Var;
    }

    @Override // com.google.android.gms.measurement.internal.j9
    public final void a(String str, String str2, Bundle bundle) {
        if (TextUtils.isEmpty(str)) {
            this.a.r("auto", "_err", bundle);
        } else {
            this.a.t("auto", "_err", bundle, str);
        }
    }
}
