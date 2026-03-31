package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class sg0 {
    public static final sg0 a = new sg0();

    private sg0() {
    }

    private final void a(jc1 jc1Var, int i, int i2, int i3, int i4, Object obj) {
        int i5 = i - i3;
        if (i5 > 0) {
            jc1Var.d(i3, i5, obj);
        }
        int i6 = i4 - i2;
        if (i6 > 0) {
            jc1Var.d(i2, i6, obj);
        }
    }

    public final void b(jc1 jc1Var, k22 k22Var, k22 k22Var2) {
        k61.e(jc1Var, "callback");
        k61.e(k22Var, "oldList");
        k61.e(k22Var2, "newList");
        int max = Math.max(k22Var.b(), k22Var2.b());
        int min = Math.min(k22Var.b() + k22Var.a(), k22Var2.b() + k22Var2.a());
        int i = min - max;
        if (i > 0) {
            jc1Var.c(max, i);
            jc1Var.b(max, i);
        }
        int min2 = Math.min(max, min);
        int max2 = Math.max(max, min);
        a(jc1Var, min2, max2, jc2.c(k22Var.b(), k22Var2.d()), jc2.c(k22Var.b() + k22Var.a(), k22Var2.d()), qf0.ITEM_TO_PLACEHOLDER);
        a(jc1Var, min2, max2, jc2.c(k22Var2.b(), k22Var.d()), jc2.c(k22Var2.b() + k22Var2.a(), k22Var.d()), qf0.PLACEHOLDER_TO_ITEM);
        int d = k22Var2.d() - k22Var.d();
        if (d > 0) {
            jc1Var.b(k22Var.d(), d);
        } else if (d < 0) {
            jc1Var.c(k22Var.d() + d, -d);
        }
    }
}
