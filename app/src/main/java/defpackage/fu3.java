package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class fu3 extends hu3 {
    public fu3() {
        this.a.add(cw3.BITWISE_AND);
        this.a.add(cw3.BITWISE_LEFT_SHIFT);
        this.a.add(cw3.BITWISE_NOT);
        this.a.add(cw3.BITWISE_OR);
        this.a.add(cw3.BITWISE_RIGHT_SHIFT);
        this.a.add(cw3.BITWISE_UNSIGNED_RIGHT_SHIFT);
        this.a.add(cw3.BITWISE_XOR);
    }

    @Override // defpackage.hu3
    public final rt3 a(String str, v14 v14Var, List list) {
        cw3 cw3Var = cw3.ADD;
        switch (i34.e(str).ordinal()) {
            case 4:
                i34.h(cw3.BITWISE_AND.name(), 2, list);
                return new ss3(Double.valueOf(i34.b(v14Var.b((rt3) list.get(0)).e().doubleValue()) & i34.b(v14Var.b((rt3) list.get(1)).e().doubleValue())));
            case 5:
                i34.h(cw3.BITWISE_LEFT_SHIFT.name(), 2, list);
                return new ss3(Double.valueOf(i34.b(v14Var.b((rt3) list.get(0)).e().doubleValue()) << ((int) (i34.d(v14Var.b((rt3) list.get(1)).e().doubleValue()) & 31))));
            case 6:
                i34.h(cw3.BITWISE_NOT.name(), 1, list);
                return new ss3(Double.valueOf(~i34.b(v14Var.b((rt3) list.get(0)).e().doubleValue())));
            case 7:
                i34.h(cw3.BITWISE_OR.name(), 2, list);
                return new ss3(Double.valueOf(i34.b(v14Var.b((rt3) list.get(0)).e().doubleValue()) | i34.b(v14Var.b((rt3) list.get(1)).e().doubleValue())));
            case 8:
                i34.h(cw3.BITWISE_RIGHT_SHIFT.name(), 2, list);
                return new ss3(Double.valueOf(i34.b(v14Var.b((rt3) list.get(0)).e().doubleValue()) >> ((int) (i34.d(v14Var.b((rt3) list.get(1)).e().doubleValue()) & 31))));
            case 9:
                i34.h(cw3.BITWISE_UNSIGNED_RIGHT_SHIFT.name(), 2, list);
                return new ss3(Double.valueOf(i34.d(v14Var.b((rt3) list.get(0)).e().doubleValue()) >>> ((int) (i34.d(v14Var.b((rt3) list.get(1)).e().doubleValue()) & 31))));
            case 10:
                i34.h(cw3.BITWISE_XOR.name(), 2, list);
                return new ss3(Double.valueOf(i34.b(v14Var.b((rt3) list.get(0)).e().doubleValue()) ^ i34.b(v14Var.b((rt3) list.get(1)).e().doubleValue())));
            default:
                return super.b(str);
        }
    }
}
