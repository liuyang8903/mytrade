package defpackage;

import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ie3 extends de3 {
    public ie3() {
        this.a.add(yf3.EQUALS);
        this.a.add(yf3.GREATER_THAN);
        this.a.add(yf3.GREATER_THAN_EQUALS);
        this.a.add(yf3.IDENTITY_EQUALS);
        this.a.add(yf3.IDENTITY_NOT_EQUALS);
        this.a.add(yf3.LESS_THAN);
        this.a.add(yf3.LESS_THAN_EQUALS);
        this.a.add(yf3.NOT_EQUALS);
    }

    private static boolean c(nd3 nd3Var, nd3 nd3Var2) {
        if (nd3Var.getClass().equals(nd3Var2.getClass())) {
            if ((nd3Var instanceof yd3) || (nd3Var instanceof id3)) {
                return true;
            }
            return nd3Var instanceof oc3 ? (Double.isNaN(nd3Var.e().doubleValue()) || Double.isNaN(nd3Var2.e().doubleValue()) || nd3Var.e().doubleValue() != nd3Var2.e().doubleValue()) ? false : true : nd3Var instanceof wd3 ? nd3Var.f().equals(nd3Var2.f()) : nd3Var instanceof gc3 ? nd3Var.h().equals(nd3Var2.h()) : nd3Var == nd3Var2;
        }
        if (((nd3Var instanceof yd3) || (nd3Var instanceof id3)) && ((nd3Var2 instanceof yd3) || (nd3Var2 instanceof id3))) {
            return true;
        }
        boolean z = nd3Var instanceof oc3;
        if (z && (nd3Var2 instanceof wd3)) {
            return c(nd3Var, new oc3(nd3Var2.e()));
        }
        boolean z2 = nd3Var instanceof wd3;
        if (z2 && (nd3Var2 instanceof oc3)) {
            return c(new oc3(nd3Var.e()), nd3Var2);
        }
        if (nd3Var instanceof gc3) {
            return c(new oc3(nd3Var.e()), nd3Var2);
        }
        if (nd3Var2 instanceof gc3) {
            return c(nd3Var, new oc3(nd3Var2.e()));
        }
        if ((z2 || z) && (nd3Var2 instanceof cd3)) {
            return c(nd3Var, new wd3(nd3Var2.f()));
        }
        if ((nd3Var instanceof cd3) && ((nd3Var2 instanceof wd3) || (nd3Var2 instanceof oc3))) {
            return c(new wd3(nd3Var.f()), nd3Var2);
        }
        return false;
    }

    private static boolean d(nd3 nd3Var, nd3 nd3Var2) {
        if (nd3Var instanceof cd3) {
            nd3Var = new wd3(nd3Var.f());
        }
        if (nd3Var2 instanceof cd3) {
            nd3Var2 = new wd3(nd3Var2.f());
        }
        if ((nd3Var instanceof wd3) && (nd3Var2 instanceof wd3)) {
            return nd3Var.f().compareTo(nd3Var2.f()) < 0;
        }
        double doubleValue = nd3Var.e().doubleValue();
        double doubleValue2 = nd3Var2.e().doubleValue();
        return (Double.isNaN(doubleValue) || Double.isNaN(doubleValue2) || (doubleValue == 0.0d && doubleValue2 == 0.0d) || ((doubleValue == 0.0d && doubleValue2 == 0.0d) || Double.compare(doubleValue, doubleValue2) >= 0)) ? false : true;
    }

    private static boolean e(nd3 nd3Var, nd3 nd3Var2) {
        if (nd3Var instanceof cd3) {
            nd3Var = new wd3(nd3Var.f());
        }
        if (nd3Var2 instanceof cd3) {
            nd3Var2 = new wd3(nd3Var2.f());
        }
        return (((nd3Var instanceof wd3) && (nd3Var2 instanceof wd3)) || !(Double.isNaN(nd3Var.e().doubleValue()) || Double.isNaN(nd3Var2.e().doubleValue()))) && !d(nd3Var2, nd3Var);
    }

    @Override // defpackage.de3
    public final nd3 a(String str, rl3 rl3Var, List list) {
        boolean c;
        boolean c2;
        en3.h(en3.e(str).name(), 2, list);
        nd3 b = rl3Var.b((nd3) list.get(0));
        nd3 b2 = rl3Var.b((nd3) list.get(1));
        int ordinal = en3.e(str).ordinal();
        if (ordinal != 23) {
            if (ordinal == 48) {
                c2 = c(b, b2);
            } else if (ordinal == 42) {
                c = d(b, b2);
            } else if (ordinal != 43) {
                switch (ordinal) {
                    case 37:
                        c = d(b2, b);
                        break;
                    case 38:
                        c = e(b2, b);
                        break;
                    case 39:
                        c = en3.l(b, b2);
                        break;
                    case 40:
                        c2 = en3.l(b, b2);
                        break;
                    default:
                        return super.b(str);
                }
            } else {
                c = e(b, b2);
            }
            c = !c2;
        } else {
            c = c(b, b2);
        }
        return c ? nd3.j : nd3.k;
    }
}
