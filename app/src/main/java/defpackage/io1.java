package defpackage;

import defpackage.yc1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class io1 {
    private yc1 a;
    private yc1 b;
    private yc1 c;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[bd1.values().length];
            try {
                iArr[bd1.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[bd1.APPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[bd1.PREPEND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public io1() {
        yc1.c.a aVar = yc1.c.b;
        this.a = aVar.b();
        this.b = aVar.b();
        this.c = aVar.b();
    }

    public final yc1 a(bd1 bd1Var) {
        k61.e(bd1Var, "loadType");
        int i = a.a[bd1Var.ordinal()];
        if (i == 1) {
            return this.a;
        }
        if (i == 2) {
            return this.c;
        }
        if (i == 3) {
            return this.b;
        }
        throw new yv1();
    }

    public final void b(ad1 ad1Var) {
        k61.e(ad1Var, "states");
        this.a = ad1Var.f();
        this.c = ad1Var.d();
        this.b = ad1Var.e();
    }

    public final void c(bd1 bd1Var, yc1 yc1Var) {
        k61.e(bd1Var, "type");
        k61.e(yc1Var, "state");
        int i = a.a[bd1Var.ordinal()];
        if (i == 1) {
            this.a = yc1Var;
        } else if (i == 2) {
            this.c = yc1Var;
        } else {
            if (i != 3) {
                throw new yv1();
            }
            this.b = yc1Var;
        }
    }

    public final ad1 d() {
        return new ad1(this.a, this.b, this.c);
    }
}
