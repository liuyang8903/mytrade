package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class k10 {
    public static List a(List list) {
        v11.e(list, "builder");
        return ((b71) list).w();
    }

    public static final Object[] b(Object[] objArr, boolean z) {
        v11.e(objArr, "<this>");
        if (z && v11.a(objArr.getClass(), Object[].class)) {
            return objArr;
        }
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length, Object[].class);
        v11.d(copyOf, "copyOf(...)");
        return copyOf;
    }

    public static List c() {
        return new b71(0, 1, null);
    }

    public static List d(Object obj) {
        List singletonList = Collections.singletonList(obj);
        v11.d(singletonList, "singletonList(...)");
        return singletonList;
    }

    public static Object[] e(int i, Object[] objArr) {
        v11.e(objArr, "array");
        if (i < objArr.length) {
            objArr[i] = null;
        }
        return objArr;
    }
}
