package defpackage;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class wa1 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ab1.values().length];
            try {
                iArr[ab1.m.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ab1.n.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ab1.o.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public static ra1 a(lv0 lv0Var) {
        k61.e(lv0Var, "initializer");
        qc0 qc0Var = null;
        return new hx2(lv0Var, qc0Var, 2, qc0Var);
    }

    public static ra1 b(ab1 ab1Var, lv0 lv0Var) {
        k61.e(ab1Var, "mode");
        k61.e(lv0Var, "initializer");
        int i = a.a[ab1Var.ordinal()];
        int i2 = 2;
        if (i == 1) {
            qc0 qc0Var = null;
            return new hx2(lv0Var, qc0Var, i2, qc0Var);
        }
        if (i == 2) {
            return new qi2(lv0Var);
        }
        if (i == 3) {
            return new m83(lv0Var);
        }
        throw new yv1();
    }
}
