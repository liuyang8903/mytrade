package defpackage;

import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class be3 extends de3 {
    public be3() {
        this.a.add(yf3.BITWISE_AND);
        this.a.add(yf3.BITWISE_LEFT_SHIFT);
        this.a.add(yf3.BITWISE_NOT);
        this.a.add(yf3.BITWISE_OR);
        this.a.add(yf3.BITWISE_RIGHT_SHIFT);
        this.a.add(yf3.BITWISE_UNSIGNED_RIGHT_SHIFT);
        this.a.add(yf3.BITWISE_XOR);
    }

    @Override // defpackage.de3
    public final nd3 a(String str, rl3 rl3Var, List list) {
        yf3 yf3Var = yf3.ADD;
        switch (en3.e(str).ordinal()) {
            case 4:
                en3.h(yf3.BITWISE_AND.name(), 2, list);
                return new oc3(Double.valueOf(en3.b(rl3Var.b((nd3) list.get(0)).e().doubleValue()) & en3.b(rl3Var.b((nd3) list.get(1)).e().doubleValue())));
            case 5:
                en3.h(yf3.BITWISE_LEFT_SHIFT.name(), 2, list);
                return new oc3(Double.valueOf(en3.b(rl3Var.b((nd3) list.get(0)).e().doubleValue()) << ((int) (en3.d(rl3Var.b((nd3) list.get(1)).e().doubleValue()) & 31))));
            case 6:
                en3.h(yf3.BITWISE_NOT.name(), 1, list);
                return new oc3(Double.valueOf(~en3.b(rl3Var.b((nd3) list.get(0)).e().doubleValue())));
            case 7:
                en3.h(yf3.BITWISE_OR.name(), 2, list);
                return new oc3(Double.valueOf(en3.b(rl3Var.b((nd3) list.get(0)).e().doubleValue()) | en3.b(rl3Var.b((nd3) list.get(1)).e().doubleValue())));
            case 8:
                en3.h(yf3.BITWISE_RIGHT_SHIFT.name(), 2, list);
                return new oc3(Double.valueOf(en3.b(rl3Var.b((nd3) list.get(0)).e().doubleValue()) >> ((int) (en3.d(rl3Var.b((nd3) list.get(1)).e().doubleValue()) & 31))));
            case 9:
                en3.h(yf3.BITWISE_UNSIGNED_RIGHT_SHIFT.name(), 2, list);
                return new oc3(Double.valueOf(en3.d(rl3Var.b((nd3) list.get(0)).e().doubleValue()) >>> ((int) (en3.d(rl3Var.b((nd3) list.get(1)).e().doubleValue()) & 31))));
            case 10:
                en3.h(yf3.BITWISE_XOR.name(), 2, list);
                return new oc3(Double.valueOf(en3.b(rl3Var.b((nd3) list.get(0)).e().doubleValue()) ^ en3.b(rl3Var.b((nd3) list.get(1)).e().doubleValue())));
            default:
                return super.b(str);
        }
    }
}
