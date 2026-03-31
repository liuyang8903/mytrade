package defpackage;

import defpackage.v60;
import java.util.ArrayList;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class py0 {
    public static yd3 a(v60 v60Var, int i, ArrayList arrayList, yd3 yd3Var) {
        int n1;
        int i2 = i == 0 ? v60Var.Q0 : v60Var.R0;
        if (i2 != -1 && (yd3Var == null || i2 != yd3Var.b)) {
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    break;
                }
                yd3 yd3Var2 = (yd3) arrayList.get(i3);
                if (yd3Var2.c() == i2) {
                    if (yd3Var != null) {
                        yd3Var.g(i, yd3Var2);
                        arrayList.remove(yd3Var);
                    }
                    yd3Var = yd3Var2;
                } else {
                    i3++;
                }
            }
        } else if (i2 != -1) {
            return yd3Var;
        }
        if (yd3Var == null) {
            if ((v60Var instanceof yz0) && (n1 = ((yz0) v60Var).n1(i)) != -1) {
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        break;
                    }
                    yd3 yd3Var3 = (yd3) arrayList.get(i4);
                    if (yd3Var3.c() == n1) {
                        yd3Var = yd3Var3;
                        break;
                    }
                    i4++;
                }
            }
            if (yd3Var == null) {
                yd3Var = new yd3(i);
            }
            arrayList.add(yd3Var);
        }
        if (yd3Var.a(v60Var)) {
            if (v60Var instanceof ry0) {
                ry0 ry0Var = (ry0) v60Var;
                ry0Var.m1().c(ry0Var.n1() == 0 ? 1 : 0, arrayList, yd3Var);
            }
            if (i == 0) {
                v60Var.Q0 = yd3Var.c();
                v60Var.P.c(i, arrayList, yd3Var);
                v60Var.R.c(i, arrayList, yd3Var);
            } else {
                v60Var.R0 = yd3Var.c();
                v60Var.Q.c(i, arrayList, yd3Var);
                v60Var.T.c(i, arrayList, yd3Var);
                v60Var.S.c(i, arrayList, yd3Var);
            }
            v60Var.W.c(i, arrayList, yd3Var);
        }
        return yd3Var;
    }

    private static yd3 b(ArrayList arrayList, int i) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            yd3 yd3Var = (yd3) arrayList.get(i2);
            if (i == yd3Var.b) {
                return yd3Var;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:200:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0387 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0383  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean c(defpackage.w60 r17, zc.b r18) {
        /*
            Method dump skipped, instructions count: 910
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.py0.c(w60, zc$b):boolean");
    }

    public static boolean d(v60.b bVar, v60.b bVar2, v60.b bVar3, v60.b bVar4) {
        v60.b bVar5;
        v60.b bVar6;
        v60.b bVar7 = v60.b.FIXED;
        return (bVar3 == bVar7 || bVar3 == (bVar6 = v60.b.WRAP_CONTENT) || (bVar3 == v60.b.MATCH_PARENT && bVar != bVar6)) || (bVar4 == bVar7 || bVar4 == (bVar5 = v60.b.WRAP_CONTENT) || (bVar4 == v60.b.MATCH_PARENT && bVar2 != bVar5));
    }
}
