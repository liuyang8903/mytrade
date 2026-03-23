package androidx.appcompat.app;

import defpackage.d81;
import java.util.LinkedHashSet;
import java.util.Locale;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract class f {
    private static d81 a(d81 d81Var, d81 d81Var2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i = 0;
        while (i < d81Var.g() + d81Var2.g()) {
            Locale d = i < d81Var.g() ? d81Var.d(i) : d81Var2.d(i - d81Var.g());
            if (d != null) {
                linkedHashSet.add(d);
            }
            i++;
        }
        return d81.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
    }

    static d81 b(d81 d81Var, d81 d81Var2) {
        return (d81Var == null || d81Var.f()) ? d81.e() : a(d81Var, d81Var2);
    }
}
