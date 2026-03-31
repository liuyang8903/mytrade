package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class k20 {
    public static List a(List list) {
        k61.e(list, "builder");
        return ((ac1) list).x();
    }

    public static final Object[] b(Object[] objArr, boolean z) {
        k61.e(objArr, "<this>");
        if (z && k61.a(objArr.getClass(), Object[].class)) {
            return objArr;
        }
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length, Object[].class);
        k61.d(copyOf, "copyOf(...)");
        return copyOf;
    }

    public static List c() {
        return new ac1(0, 1, null);
    }

    public static List d(Object obj) {
        List singletonList = Collections.singletonList(obj);
        k61.d(singletonList, "singletonList(...)");
        return singletonList;
    }

    public static Object[] e(int i, Object[] objArr) {
        k61.e(objArr, "array");
        if (i < objArr.length) {
            objArr[i] = null;
        }
        return objArr;
    }
}
