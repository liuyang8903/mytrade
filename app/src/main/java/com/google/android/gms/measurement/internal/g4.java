package com.google.android.gms.measurement.internal;

import defpackage.wu3;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class g4 implements wu3 {
    final /* synthetic */ String a;
    final /* synthetic */ h4 b;

    g4(h4 h4Var, String str) {
        this.b = h4Var;
        this.a = str;
    }

    @Override // defpackage.wu3
    public final String l(String str) {
        Map map;
        map = this.b.d;
        Map map2 = (Map) map.get(this.a);
        if (map2 == null || !map2.containsKey(str)) {
            return null;
        }
        return (String) map2.get(str);
    }
}
