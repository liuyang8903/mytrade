package defpackage;

import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class wo2 extends vo2 {
    public static Set d() {
        return ok0.m;
    }

    public static Set e(Object... objArr) {
        k61.e(objArr, "elements");
        return (Set) k8.e0(objArr, new LinkedHashSet(nh1.e(objArr.length)));
    }

    public static final Set f(Set set) {
        k61.e(set, "<this>");
        int size = set.size();
        return size != 0 ? size != 1 ? set : vo2.c(set.iterator().next()) : d();
    }

    public static Set g(Object... objArr) {
        k61.e(objArr, "elements");
        return k8.p0(objArr);
    }
}
