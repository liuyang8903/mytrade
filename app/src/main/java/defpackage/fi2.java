package defpackage;

import android.os.Build;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract /* synthetic */ class fi2 {
    public static final int a(ci2 ci2Var, String str) {
        k61.e(ci2Var, "<this>");
        k61.e(str, "name");
        int b = di2.b(ci2Var, str);
        if (b >= 0) {
            return b;
        }
        int b2 = di2.b(ci2Var, '`' + str + '`');
        return b2 >= 0 ? b2 : b(ci2Var, str);
    }

    private static final int b(ci2 ci2Var, String str) {
        if (Build.VERSION.SDK_INT <= 25 && str.length() != 0) {
            int columnCount = ci2Var.getColumnCount();
            String str2 = '.' + str;
            String str3 = '.' + str + '`';
            for (int i = 0; i < columnCount; i++) {
                String columnName = ci2Var.getColumnName(i);
                if (columnName.length() >= str.length() + 2 && (vu2.w(columnName, str2, false, 2, null) || (columnName.charAt(0) == '`' && vu2.w(columnName, str3, false, 2, null)))) {
                    return i;
                }
            }
        }
        return -1;
    }
}
