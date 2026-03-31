package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class mu3 extends hu3 {
    public mu3() {
        this.a.add(cw3.EQUALS);
        this.a.add(cw3.GREATER_THAN);
        this.a.add(cw3.GREATER_THAN_EQUALS);
        this.a.add(cw3.IDENTITY_EQUALS);
        this.a.add(cw3.IDENTITY_NOT_EQUALS);
        this.a.add(cw3.LESS_THAN);
        this.a.add(cw3.LESS_THAN_EQUALS);
        this.a.add(cw3.NOT_EQUALS);
    }

    private static boolean c(rt3 rt3Var, rt3 rt3Var2) {
        if (rt3Var.getClass().equals(rt3Var2.getClass())) {
            if ((rt3Var instanceof cu3) || (rt3Var instanceof mt3)) {
                return true;
            }
            return rt3Var instanceof ss3 ? (Double.isNaN(rt3Var.e().doubleValue()) || Double.isNaN(rt3Var2.e().doubleValue()) || rt3Var.e().doubleValue() != rt3Var2.e().doubleValue()) ? false : true : rt3Var instanceof au3 ? rt3Var.f().equals(rt3Var2.f()) : rt3Var instanceof ks3 ? rt3Var.h().equals(rt3Var2.h()) : rt3Var == rt3Var2;
        }
        if (((rt3Var instanceof cu3) || (rt3Var instanceof mt3)) && ((rt3Var2 instanceof cu3) || (rt3Var2 instanceof mt3))) {
            return true;
        }
        boolean z = rt3Var instanceof ss3;
        if (z && (rt3Var2 instanceof au3)) {
            return c(rt3Var, new ss3(rt3Var2.e()));
        }
        boolean z2 = rt3Var instanceof au3;
        if (z2 && (rt3Var2 instanceof ss3)) {
            return c(new ss3(rt3Var.e()), rt3Var2);
        }
        if (rt3Var instanceof ks3) {
            return c(new ss3(rt3Var.e()), rt3Var2);
        }
        if (rt3Var2 instanceof ks3) {
            return c(rt3Var, new ss3(rt3Var2.e()));
        }
        if ((z2 || z) && (rt3Var2 instanceof gt3)) {
            return c(rt3Var, new au3(rt3Var2.f()));
        }
        if ((rt3Var instanceof gt3) && ((rt3Var2 instanceof au3) || (rt3Var2 instanceof ss3))) {
            return c(new au3(rt3Var.f()), rt3Var2);
        }
        return false;
    }

    private static boolean d(rt3 rt3Var, rt3 rt3Var2) {
        if (rt3Var instanceof gt3) {
            rt3Var = new au3(rt3Var.f());
        }
        if (rt3Var2 instanceof gt3) {
            rt3Var2 = new au3(rt3Var2.f());
        }
        if ((rt3Var instanceof au3) && (rt3Var2 instanceof au3)) {
            return rt3Var.f().compareTo(rt3Var2.f()) < 0;
        }
        double doubleValue = rt3Var.e().doubleValue();
        double doubleValue2 = rt3Var2.e().doubleValue();
        return (Double.isNaN(doubleValue) || Double.isNaN(doubleValue2) || (doubleValue == 0.0d && doubleValue2 == 0.0d) || ((doubleValue == 0.0d && doubleValue2 == 0.0d) || Double.compare(doubleValue, doubleValue2) >= 0)) ? false : true;
    }

    private static boolean e(rt3 rt3Var, rt3 rt3Var2) {
        if (rt3Var instanceof gt3) {
            rt3Var = new au3(rt3Var.f());
        }
        if (rt3Var2 instanceof gt3) {
            rt3Var2 = new au3(rt3Var2.f());
        }
        return (((rt3Var instanceof au3) && (rt3Var2 instanceof au3)) || !(Double.isNaN(rt3Var.e().doubleValue()) || Double.isNaN(rt3Var2.e().doubleValue()))) && !d(rt3Var2, rt3Var);
    }

    @Override // defpackage.hu3
    public final rt3 a(String str, v14 v14Var, List list) {
        boolean c;
        boolean c2;
        i34.h(i34.e(str).name(), 2, list);
        rt3 b = v14Var.b((rt3) list.get(0));
        rt3 b2 = v14Var.b((rt3) list.get(1));
        int ordinal = i34.e(str).ordinal();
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
                        c = i34.l(b, b2);
                        break;
                    case 40:
                        c2 = i34.l(b, b2);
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
        return c ? rt3.j : rt3.k;
    }
}
