package defpackage;

import defpackage.gd3;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class s01 {
    public static final boolean a(gd3 gd3Var, gd3 gd3Var2, bd1 bd1Var) {
        k61.e(gd3Var, "<this>");
        k61.e(bd1Var, "loadType");
        if (gd3Var2 == null) {
            return true;
        }
        if ((gd3Var2 instanceof gd3.b) && (gd3Var instanceof gd3.a)) {
            return true;
        }
        if ((gd3Var instanceof gd3.b) && (gd3Var2 instanceof gd3.a)) {
            return false;
        }
        return (gd3Var.a() == gd3Var2.a() && gd3Var.b() == gd3Var2.b() && gd3Var2.e(bd1Var) <= gd3Var.e(bd1Var)) ? false : true;
    }
}
