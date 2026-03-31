package com.google.android.gms.measurement.internal;

import defpackage.za4;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class g4 implements za4 {
    final /* synthetic */ String a;
    final /* synthetic */ h4 b;

    g4(h4 h4Var, String str) {
        this.b = h4Var;
        this.a = str;
    }

    @Override // defpackage.za4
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
