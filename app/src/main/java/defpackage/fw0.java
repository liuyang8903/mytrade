package defpackage;

import defpackage.lz2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class fw0 {
    public static final boolean a(lz2 lz2Var, lz2 lz2Var2, y71 y71Var) {
        v11.e(lz2Var, "<this>");
        v11.e(y71Var, "loadType");
        if (lz2Var2 == null) {
            return true;
        }
        if ((lz2Var2 instanceof lz2.b) && (lz2Var instanceof lz2.a)) {
            return true;
        }
        if ((lz2Var instanceof lz2.b) && (lz2Var2 instanceof lz2.a)) {
            return false;
        }
        return (lz2Var.a() == lz2Var2.a() && lz2Var.b() == lz2Var2.b() && lz2Var2.e(y71Var) <= lz2Var.e(y71Var)) ? false : true;
    }
}
