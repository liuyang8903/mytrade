package defpackage;

import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class sf3 extends de3 {
    protected sf3() {
        this.a.add(yf3.ADD);
        this.a.add(yf3.DIVIDE);
        this.a.add(yf3.MODULUS);
        this.a.add(yf3.MULTIPLY);
        this.a.add(yf3.NEGATE);
        this.a.add(yf3.POST_DECREMENT);
        this.a.add(yf3.POST_INCREMENT);
        this.a.add(yf3.PRE_DECREMENT);
        this.a.add(yf3.PRE_INCREMENT);
        this.a.add(yf3.SUBTRACT);
    }

    @Override // defpackage.de3
    public final nd3 a(String str, rl3 rl3Var, List list) {
        yf3 yf3Var = yf3.ADD;
        int ordinal = en3.e(str).ordinal();
        if (ordinal == 0) {
            en3.h(yf3.ADD.name(), 2, list);
            nd3 b = rl3Var.b((nd3) list.get(0));
            nd3 b2 = rl3Var.b((nd3) list.get(1));
            return ((b instanceof cd3) || (b instanceof wd3) || (b2 instanceof cd3) || (b2 instanceof wd3)) ? new wd3(String.valueOf(b.f()).concat(String.valueOf(b2.f()))) : new oc3(Double.valueOf(b.e().doubleValue() + b2.e().doubleValue()));
        }
        if (ordinal == 21) {
            en3.h(yf3.DIVIDE.name(), 2, list);
            return new oc3(Double.valueOf(rl3Var.b((nd3) list.get(0)).e().doubleValue() / rl3Var.b((nd3) list.get(1)).e().doubleValue()));
        }
        if (ordinal == 59) {
            en3.h(yf3.SUBTRACT.name(), 2, list);
            return new oc3(Double.valueOf(rl3Var.b((nd3) list.get(0)).e().doubleValue() + new oc3(Double.valueOf(-rl3Var.b((nd3) list.get(1)).e().doubleValue())).e().doubleValue()));
        }
        if (ordinal == 52 || ordinal == 53) {
            en3.h(str, 2, list);
            nd3 b3 = rl3Var.b((nd3) list.get(0));
            rl3Var.b((nd3) list.get(1));
            return b3;
        }
        if (ordinal == 55 || ordinal == 56) {
            en3.h(str, 1, list);
            return rl3Var.b((nd3) list.get(0));
        }
        switch (ordinal) {
            case 44:
                en3.h(yf3.MODULUS.name(), 2, list);
                return new oc3(Double.valueOf(rl3Var.b((nd3) list.get(0)).e().doubleValue() % rl3Var.b((nd3) list.get(1)).e().doubleValue()));
            case 45:
                en3.h(yf3.MULTIPLY.name(), 2, list);
                return new oc3(Double.valueOf(rl3Var.b((nd3) list.get(0)).e().doubleValue() * rl3Var.b((nd3) list.get(1)).e().doubleValue()));
            case 46:
                en3.h(yf3.NEGATE.name(), 1, list);
                return new oc3(Double.valueOf(-rl3Var.b((nd3) list.get(0)).e().doubleValue()));
            default:
                return super.b(str);
        }
    }
}
