package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ne0 {
    public static final ne0 a = new ne0();

    private ne0() {
    }

    private final void a(f71 f71Var, int i, int i2, int i3, int i4, Object obj) {
        int i5 = i - i3;
        if (i5 > 0) {
            f71Var.d(i3, i5, obj);
        }
        int i6 = i4 - i2;
        if (i6 > 0) {
            f71Var.d(i2, i6, obj);
        }
    }

    public final void b(f71 f71Var, eu1 eu1Var, eu1 eu1Var2) {
        v11.e(f71Var, "callback");
        v11.e(eu1Var, "oldList");
        v11.e(eu1Var2, "newList");
        int max = Math.max(eu1Var.b(), eu1Var2.b());
        int min = Math.min(eu1Var.b() + eu1Var.a(), eu1Var2.b() + eu1Var2.a());
        int i = min - max;
        if (i > 0) {
            f71Var.c(max, i);
            f71Var.b(max, i);
        }
        int min2 = Math.min(max, min);
        int max2 = Math.max(max, min);
        a(f71Var, min2, max2, z22.c(eu1Var.b(), eu1Var2.d()), z22.c(eu1Var.b() + eu1Var.a(), eu1Var2.d()), od0.ITEM_TO_PLACEHOLDER);
        a(f71Var, min2, max2, z22.c(eu1Var2.b(), eu1Var.d()), z22.c(eu1Var2.b() + eu1Var2.a(), eu1Var.d()), od0.PLACEHOLDER_TO_ITEM);
        int d = eu1Var2.d() - eu1Var.d();
        if (d > 0) {
            f71Var.b(eu1Var.d(), d);
        } else if (d < 0) {
            f71Var.c(eu1Var.d() + d, -d);
        }
    }
}
