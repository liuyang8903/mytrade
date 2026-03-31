package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class wv3 extends hu3 {
    protected wv3() {
        this.a.add(cw3.ADD);
        this.a.add(cw3.DIVIDE);
        this.a.add(cw3.MODULUS);
        this.a.add(cw3.MULTIPLY);
        this.a.add(cw3.NEGATE);
        this.a.add(cw3.POST_DECREMENT);
        this.a.add(cw3.POST_INCREMENT);
        this.a.add(cw3.PRE_DECREMENT);
        this.a.add(cw3.PRE_INCREMENT);
        this.a.add(cw3.SUBTRACT);
    }

    @Override // defpackage.hu3
    public final rt3 a(String str, v14 v14Var, List list) {
        cw3 cw3Var = cw3.ADD;
        int ordinal = i34.e(str).ordinal();
        if (ordinal == 0) {
            i34.h(cw3.ADD.name(), 2, list);
            rt3 b = v14Var.b((rt3) list.get(0));
            rt3 b2 = v14Var.b((rt3) list.get(1));
            return ((b instanceof gt3) || (b instanceof au3) || (b2 instanceof gt3) || (b2 instanceof au3)) ? new au3(String.valueOf(b.f()).concat(String.valueOf(b2.f()))) : new ss3(Double.valueOf(b.e().doubleValue() + b2.e().doubleValue()));
        }
        if (ordinal == 21) {
            i34.h(cw3.DIVIDE.name(), 2, list);
            return new ss3(Double.valueOf(v14Var.b((rt3) list.get(0)).e().doubleValue() / v14Var.b((rt3) list.get(1)).e().doubleValue()));
        }
        if (ordinal == 59) {
            i34.h(cw3.SUBTRACT.name(), 2, list);
            return new ss3(Double.valueOf(v14Var.b((rt3) list.get(0)).e().doubleValue() + new ss3(Double.valueOf(-v14Var.b((rt3) list.get(1)).e().doubleValue())).e().doubleValue()));
        }
        if (ordinal == 52 || ordinal == 53) {
            i34.h(str, 2, list);
            rt3 b3 = v14Var.b((rt3) list.get(0));
            v14Var.b((rt3) list.get(1));
            return b3;
        }
        if (ordinal == 55 || ordinal == 56) {
            i34.h(str, 1, list);
            return v14Var.b((rt3) list.get(0));
        }
        switch (ordinal) {
            case 44:
                i34.h(cw3.MODULUS.name(), 2, list);
                return new ss3(Double.valueOf(v14Var.b((rt3) list.get(0)).e().doubleValue() % v14Var.b((rt3) list.get(1)).e().doubleValue()));
            case 45:
                i34.h(cw3.MULTIPLY.name(), 2, list);
                return new ss3(Double.valueOf(v14Var.b((rt3) list.get(0)).e().doubleValue() * v14Var.b((rt3) list.get(1)).e().doubleValue()));
            case 46:
                i34.h(cw3.NEGATE.name(), 1, list);
                return new ss3(Double.valueOf(-v14Var.b((rt3) list.get(0)).e().doubleValue()));
            default:
                return super.b(str);
        }
    }
}
