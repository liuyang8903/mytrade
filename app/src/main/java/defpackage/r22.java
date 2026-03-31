package defpackage;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class r22 {
    private static final gn2[] a = new gn2[0];

    public static final Set a(gn2 gn2Var) {
        k61.e(gn2Var, "<this>");
        if (gn2Var instanceof si) {
            return ((si) gn2Var).b();
        }
        HashSet hashSet = new HashSet(gn2Var.d());
        int d = gn2Var.d();
        for (int i = 0; i < d; i++) {
            hashSet.add(gn2Var.e(i));
        }
        return hashSet;
    }

    public static final gn2[] b(List list) {
        gn2[] gn2VarArr;
        if (list == null || list.isEmpty()) {
            list = null;
        }
        return (list == null || (gn2VarArr = (gn2[]) list.toArray(new gn2[0])) == null) ? a : gn2VarArr;
    }

    public static final String c(w81 w81Var) {
        k61.e(w81Var, "<this>");
        String b = w81Var.b();
        if (b == null) {
            b = "<local class name not available>";
        }
        return d(b);
    }

    public static final String d(String str) {
        k61.e(str, "className");
        return "Serializer for class '" + str + "' is not found.\nPlease ensure that class is marked as '@Serializable' and that the serialization compiler plugin is applied.\n";
    }

    public static final Void e(w81 w81Var) {
        k61.e(w81Var, "<this>");
        throw new sn2(c(w81Var));
    }
}
