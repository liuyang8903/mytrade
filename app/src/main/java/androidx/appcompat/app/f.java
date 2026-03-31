package androidx.appcompat.app;

import defpackage.gd1;
import java.util.LinkedHashSet;
import java.util.Locale;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class f {
    private static gd1 a(gd1 gd1Var, gd1 gd1Var2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i = 0;
        while (i < gd1Var.g() + gd1Var2.g()) {
            Locale d = i < gd1Var.g() ? gd1Var.d(i) : gd1Var2.d(i - gd1Var.g());
            if (d != null) {
                linkedHashSet.add(d);
            }
            i++;
        }
        return gd1.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
    }

    static gd1 b(gd1 gd1Var, gd1 gd1Var2) {
        return (gd1Var == null || gd1Var.f()) ? gd1.e() : a(gd1Var, gd1Var2);
    }
}
