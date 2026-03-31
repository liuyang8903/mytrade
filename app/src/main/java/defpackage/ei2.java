package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract /* synthetic */ class ei2 {
    public static final int a(ci2 ci2Var, String str) {
        k61.e(ci2Var, "<this>");
        k61.e(str, "name");
        int columnCount = ci2Var.getColumnCount();
        for (int i = 0; i < columnCount; i++) {
            if (k61.a(str, ci2Var.getColumnName(i))) {
                return i;
            }
        }
        return -1;
    }

    public static final int b(ci2 ci2Var, String str) {
        k61.e(ci2Var, "stmt");
        k61.e(str, "name");
        return di2.a(ci2Var, str);
    }

    public static final int c(ci2 ci2Var, String str) {
        k61.e(ci2Var, "stmt");
        k61.e(str, "name");
        int a = di2.a(ci2Var, str);
        if (a >= 0) {
            return a;
        }
        int columnCount = ci2Var.getColumnCount();
        ArrayList arrayList = new ArrayList(columnCount);
        for (int i = 0; i < columnCount; i++) {
            arrayList.add(ci2Var.getColumnName(i));
        }
        throw new IllegalArgumentException("Column '" + str + "' does not exist. Available columns: [" + j20.c0(arrayList, null, null, null, 0, null, null, 63, null) + ']');
    }
}
