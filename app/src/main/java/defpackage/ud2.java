package defpackage;

import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class ud2 extends td2 {
    public static Set d() {
        return bi0.m;
    }

    public static Set e(Object... objArr) {
        v11.e(objArr, "elements");
        return (Set) n8.U(objArr, new LinkedHashSet(fc1.e(objArr.length)));
    }

    public static final Set f(Set set) {
        v11.e(set, "<this>");
        int size = set.size();
        return size != 0 ? size != 1 ? set : td2.c(set.iterator().next()) : d();
    }

    public static Set g(Object... objArr) {
        v11.e(objArr, "elements");
        return n8.f0(objArr);
    }
}
