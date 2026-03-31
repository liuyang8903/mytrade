package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ef0 {
    private static final String a;

    static {
        String i = ge1.i("DiagnosticsWrkr");
        k61.d(i, "tagWithPrefix(...)");
        a = i;
    }

    private static final String c(aj3 aj3Var, String str, Integer num, String str2) {
        return '\n' + aj3Var.a + "\t " + aj3Var.c + "\t " + num + "\t " + aj3Var.b.name() + "\t " + str + "\t " + str2 + '\t';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String d(li3 li3Var, kk3 kk3Var, qx2 qx2Var, List list) {
        StringBuilder sb = new StringBuilder();
        sb.append("\n Id \t Class Name\t Job Id\t State\t Unique Name\t Tags\t");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            aj3 aj3Var = (aj3) it.next();
            ox2 b = qx2Var.b(hk3.a(aj3Var));
            sb.append(c(aj3Var, j20.c0(li3Var.b(aj3Var.a), ",", null, null, 0, null, null, 62, null), b != null ? Integer.valueOf(b.c) : null, j20.c0(kk3Var.b(aj3Var.a), ",", null, null, 0, null, null, 62, null)));
        }
        return sb.toString();
    }
}
