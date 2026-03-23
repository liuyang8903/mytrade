package defpackage;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class mu1 {
    private static final fc2[] a = new fc2[0];

    public static final Set a(fc2 fc2Var) {
        v11.e(fc2Var, "<this>");
        if (fc2Var instanceof ci) {
            return ((ci) fc2Var).b();
        }
        HashSet hashSet = new HashSet(fc2Var.d());
        int d = fc2Var.d();
        for (int i = 0; i < d; i++) {
            hashSet.add(fc2Var.e(i));
        }
        return hashSet;
    }

    public static final fc2[] b(List list) {
        fc2[] fc2VarArr;
        if (list == null || list.isEmpty()) {
            list = null;
        }
        return (list == null || (fc2VarArr = (fc2[]) list.toArray(new fc2[0])) == null) ? a : fc2VarArr;
    }

    public static final String c(c41 c41Var) {
        v11.e(c41Var, "<this>");
        String b = c41Var.b();
        if (b == null) {
            b = "<local class name not available>";
        }
        return d(b);
    }

    public static final String d(String str) {
        v11.e(str, "className");
        return "Serializer for class '" + str + "' is not found.\nPlease ensure that class is marked as '@Serializable' and that the serialization compiler plugin is applied.\n";
    }

    public static final Void e(c41 c41Var) {
        v11.e(c41Var, "<this>");
        throw new rc2(c(c41Var));
    }
}
