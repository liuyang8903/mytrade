package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class aw3 extends hu3 {
    protected aw3() {
        this.a.add(cw3.ASSIGN);
        this.a.add(cw3.CONST);
        this.a.add(cw3.CREATE_ARRAY);
        this.a.add(cw3.CREATE_OBJECT);
        this.a.add(cw3.EXPRESSION_LIST);
        this.a.add(cw3.GET);
        this.a.add(cw3.GET_INDEX);
        this.a.add(cw3.GET_PROPERTY);
        this.a.add(cw3.NULL);
        this.a.add(cw3.SET_PROPERTY);
        this.a.add(cw3.TYPEOF);
        this.a.add(cw3.UNDEFINED);
        this.a.add(cw3.VAR);
    }

    @Override // defpackage.hu3
    public final rt3 a(String str, v14 v14Var, List list) {
        String str2;
        cw3 cw3Var = cw3.ADD;
        int ordinal = i34.e(str).ordinal();
        int i = 0;
        if (ordinal == 3) {
            i34.h(cw3.ASSIGN.name(), 2, list);
            rt3 b = v14Var.b((rt3) list.get(0));
            if (!(b instanceof au3)) {
                throw new IllegalArgumentException(String.format("Expected string for assign var. got %s", b.getClass().getCanonicalName()));
            }
            if (!v14Var.h(b.f())) {
                throw new IllegalArgumentException(String.format("Attempting to assign undefined value %s", b.f()));
            }
            rt3 b2 = v14Var.b((rt3) list.get(1));
            v14Var.g(b.f(), b2);
            return b2;
        }
        if (ordinal == 14) {
            i34.i(cw3.CONST.name(), 2, list);
            if (list.size() % 2 != 0) {
                throw new IllegalArgumentException(String.format("CONST requires an even number of arguments, found %s", Integer.valueOf(list.size())));
            }
            for (int i2 = 0; i2 < list.size() - 1; i2 += 2) {
                rt3 b3 = v14Var.b((rt3) list.get(i2));
                if (!(b3 instanceof au3)) {
                    throw new IllegalArgumentException(String.format("Expected string for const name. got %s", b3.getClass().getCanonicalName()));
                }
                v14Var.f(b3.f(), v14Var.b((rt3) list.get(i2 + 1)));
            }
            return rt3.e;
        }
        if (ordinal == 24) {
            i34.i(cw3.EXPRESSION_LIST.name(), 1, list);
            rt3 rt3Var = rt3.e;
            while (i < list.size()) {
                rt3Var = v14Var.b((rt3) list.get(i));
                if (rt3Var instanceof ns3) {
                    throw new IllegalStateException("ControlValue cannot be in an expression list");
                }
                i++;
            }
            return rt3Var;
        }
        if (ordinal == 33) {
            i34.h(cw3.GET.name(), 1, list);
            rt3 b4 = v14Var.b((rt3) list.get(0));
            if (b4 instanceof au3) {
                return v14Var.d(b4.f());
            }
            throw new IllegalArgumentException(String.format("Expected string for get var. got %s", b4.getClass().getCanonicalName()));
        }
        if (ordinal == 49) {
            i34.h(cw3.NULL.name(), 0, list);
            return rt3.f;
        }
        if (ordinal == 58) {
            i34.h(cw3.SET_PROPERTY.name(), 3, list);
            rt3 b5 = v14Var.b((rt3) list.get(0));
            rt3 b6 = v14Var.b((rt3) list.get(1));
            rt3 b7 = v14Var.b((rt3) list.get(2));
            if (b5 == rt3.e || b5 == rt3.f) {
                throw new IllegalStateException(String.format("Can't set property %s of %s", b6.f(), b5.f()));
            }
            if ((b5 instanceof fs3) && (b6 instanceof ss3)) {
                ((fs3) b5).B(b6.e().intValue(), b7);
                return b7;
            }
            if (b5 instanceof gt3) {
                ((gt3) b5).m(b6.f(), b7);
            }
            return b7;
        }
        if (ordinal == 17) {
            if (list.isEmpty()) {
                return new fs3();
            }
            fs3 fs3Var = new fs3();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                rt3 b8 = v14Var.b((rt3) it.next());
                if (b8 instanceof ns3) {
                    throw new IllegalStateException("Failed to evaluate array element");
                }
                fs3Var.B(i, b8);
                i++;
            }
            return fs3Var;
        }
        if (ordinal == 18) {
            if (list.isEmpty()) {
                return new jt3();
            }
            if (list.size() % 2 != 0) {
                throw new IllegalArgumentException(String.format("CREATE_OBJECT requires an even number of arguments, found %s", Integer.valueOf(list.size())));
            }
            jt3 jt3Var = new jt3();
            while (i < list.size() - 1) {
                rt3 b9 = v14Var.b((rt3) list.get(i));
                rt3 b10 = v14Var.b((rt3) list.get(i + 1));
                if ((b9 instanceof ns3) || (b10 instanceof ns3)) {
                    throw new IllegalStateException("Failed to evaluate map entry");
                }
                jt3Var.m(b9.f(), b10);
                i += 2;
            }
            return jt3Var;
        }
        if (ordinal == 35 || ordinal == 36) {
            i34.h(cw3.GET_PROPERTY.name(), 2, list);
            rt3 b11 = v14Var.b((rt3) list.get(0));
            rt3 b12 = v14Var.b((rt3) list.get(1));
            if ((b11 instanceof fs3) && i34.k(b12)) {
                return ((fs3) b11).r(b12.e().intValue());
            }
            if (b11 instanceof gt3) {
                return ((gt3) b11).n(b12.f());
            }
            if (b11 instanceof au3) {
                if ("length".equals(b12.f())) {
                    return new ss3(Double.valueOf(b11.f().length()));
                }
                if (i34.k(b12) && b12.e().doubleValue() < b11.f().length()) {
                    return new au3(String.valueOf(b11.f().charAt(b12.e().intValue())));
                }
            }
            return rt3.e;
        }
        switch (ordinal) {
            case 62:
                i34.h(cw3.TYPEOF.name(), 1, list);
                rt3 b13 = v14Var.b((rt3) list.get(0));
                if (b13 instanceof cu3) {
                    str2 = "undefined";
                } else if (b13 instanceof ks3) {
                    str2 = "boolean";
                } else if (b13 instanceof ss3) {
                    str2 = "number";
                } else if (b13 instanceof au3) {
                    str2 = "string";
                } else if (b13 instanceof ot3) {
                    str2 = "function";
                } else {
                    if ((b13 instanceof tt3) || (b13 instanceof ns3)) {
                        throw new IllegalArgumentException(String.format("Unsupported value type %s in typeof", b13));
                    }
                    str2 = "object";
                }
                return new au3(str2);
            case 63:
                i34.h(cw3.UNDEFINED.name(), 0, list);
                return rt3.e;
            case 64:
                i34.i(cw3.VAR.name(), 1, list);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    rt3 b14 = v14Var.b((rt3) it2.next());
                    if (!(b14 instanceof au3)) {
                        throw new IllegalArgumentException(String.format("Expected string for var name. got %s", b14.getClass().getCanonicalName()));
                    }
                    v14Var.e(b14.f(), rt3.e);
                }
                return rt3.e;
            default:
                return super.b(str);
        }
    }
}
