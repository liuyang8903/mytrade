package defpackage;

import java.util.Arrays;
import java.util.Iterator;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class y22 {
    public static final int a(gn2 gn2Var, gn2[] gn2VarArr) {
        k61.e(gn2Var, "<this>");
        k61.e(gn2VarArr, "typeParams");
        int hashCode = (gn2Var.a().hashCode() * 31) + Arrays.hashCode(gn2VarArr);
        Iterable a = kn2.a(gn2Var);
        Iterator it = a.iterator();
        int i = 1;
        int i2 = 1;
        while (true) {
            int i3 = 0;
            if (!it.hasNext()) {
                break;
            }
            int i4 = i2 * 31;
            String a2 = ((gn2) it.next()).a();
            if (a2 != null) {
                i3 = a2.hashCode();
            }
            i2 = i4 + i3;
        }
        Iterator it2 = a.iterator();
        while (it2.hasNext()) {
            int i5 = i * 31;
            pn2 c = ((gn2) it2.next()).c();
            i = i5 + (c != null ? c.hashCode() : 0);
        }
        return (((hashCode * 31) + i2) * 31) + i;
    }
}
