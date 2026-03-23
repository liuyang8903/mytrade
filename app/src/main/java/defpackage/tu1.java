package defpackage;

import java.util.Arrays;
import java.util.Iterator;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class tu1 {
    public static final int a(fc2 fc2Var, fc2[] fc2VarArr) {
        v11.e(fc2Var, "<this>");
        v11.e(fc2VarArr, "typeParams");
        int hashCode = (fc2Var.a().hashCode() * 31) + Arrays.hashCode(fc2VarArr);
        Iterable a = jc2.a(fc2Var);
        Iterator it = a.iterator();
        int i = 1;
        int i2 = 1;
        while (true) {
            int i3 = 0;
            if (!it.hasNext()) {
                break;
            }
            int i4 = i2 * 31;
            String a2 = ((fc2) it.next()).a();
            if (a2 != null) {
                i3 = a2.hashCode();
            }
            i2 = i4 + i3;
        }
        Iterator it2 = a.iterator();
        while (it2.hasNext()) {
            int i5 = i * 31;
            oc2 c = ((fc2) it2.next()).c();
            i = i5 + (c != null ? c.hashCode() : 0);
        }
        return (((hashCode * 31) + i2) * 31) + i;
    }
}
