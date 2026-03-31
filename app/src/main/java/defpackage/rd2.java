package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract /* synthetic */ class rd2 {
    public static final void a(z7 z7Var, boolean z, nv0 nv0Var) {
        k61.e(z7Var, "map");
        k61.e(nv0Var, "fetchBlock");
        z7 z7Var2 = new z7(999);
        int size = z7Var.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (z) {
                z7Var2.put(z7Var.i(i), z7Var.m(i));
            } else {
                z7Var2.put(z7Var.i(i), null);
            }
            i++;
            i2++;
            if (i2 == 999) {
                nv0Var.invoke(z7Var2);
                if (!z) {
                    z7Var.putAll(z7Var2);
                }
                z7Var2.clear();
                i2 = 0;
            }
        }
        if (i2 > 0) {
            nv0Var.invoke(z7Var2);
            if (z) {
                return;
            }
            z7Var.putAll(z7Var2);
        }
    }
}
