package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class wf3 extends de3 {
    protected wf3() {
        this.a.add(yf3.ASSIGN);
        this.a.add(yf3.CONST);
        this.a.add(yf3.CREATE_ARRAY);
        this.a.add(yf3.CREATE_OBJECT);
        this.a.add(yf3.EXPRESSION_LIST);
        this.a.add(yf3.GET);
        this.a.add(yf3.GET_INDEX);
        this.a.add(yf3.GET_PROPERTY);
        this.a.add(yf3.NULL);
        this.a.add(yf3.SET_PROPERTY);
        this.a.add(yf3.TYPEOF);
        this.a.add(yf3.UNDEFINED);
        this.a.add(yf3.VAR);
    }

    @Override // defpackage.de3
    public final nd3 a(String str, rl3 rl3Var, List list) {
        String str2;
        yf3 yf3Var = yf3.ADD;
        int ordinal = en3.e(str).ordinal();
        int i = 0;
        if (ordinal == 3) {
            en3.h(yf3.ASSIGN.name(), 2, list);
            nd3 b = rl3Var.b((nd3) list.get(0));
            if (!(b instanceof wd3)) {
                throw new IllegalArgumentException(String.format("Expected string for assign var. got %s", b.getClass().getCanonicalName()));
            }
            if (!rl3Var.h(b.f())) {
                throw new IllegalArgumentException(String.format("Attempting to assign undefined value %s", b.f()));
            }
            nd3 b2 = rl3Var.b((nd3) list.get(1));
            rl3Var.g(b.f(), b2);
            return b2;
        }
        if (ordinal == 14) {
            en3.i(yf3.CONST.name(), 2, list);
            if (list.size() % 2 != 0) {
                throw new IllegalArgumentException(String.format("CONST requires an even number of arguments, found %s", Integer.valueOf(list.size())));
            }
            for (int i2 = 0; i2 < list.size() - 1; i2 += 2) {
                nd3 b3 = rl3Var.b((nd3) list.get(i2));
                if (!(b3 instanceof wd3)) {
                    throw new IllegalArgumentException(String.format("Expected string for const name. got %s", b3.getClass().getCanonicalName()));
                }
                rl3Var.f(b3.f(), rl3Var.b((nd3) list.get(i2 + 1)));
            }
            return nd3.e;
        }
        if (ordinal == 24) {
            en3.i(yf3.EXPRESSION_LIST.name(), 1, list);
            nd3 nd3Var = nd3.e;
            while (i < list.size()) {
                nd3Var = rl3Var.b((nd3) list.get(i));
                if (nd3Var instanceof jc3) {
                    throw new IllegalStateException("ControlValue cannot be in an expression list");
                }
                i++;
            }
            return nd3Var;
        }
        if (ordinal == 33) {
            en3.h(yf3.GET.name(), 1, list);
            nd3 b4 = rl3Var.b((nd3) list.get(0));
            if (b4 instanceof wd3) {
                return rl3Var.d(b4.f());
            }
            throw new IllegalArgumentException(String.format("Expected string for get var. got %s", b4.getClass().getCanonicalName()));
        }
        if (ordinal == 49) {
            en3.h(yf3.NULL.name(), 0, list);
            return nd3.f;
        }
        if (ordinal == 58) {
            en3.h(yf3.SET_PROPERTY.name(), 3, list);
            nd3 b5 = rl3Var.b((nd3) list.get(0));
            nd3 b6 = rl3Var.b((nd3) list.get(1));
            nd3 b7 = rl3Var.b((nd3) list.get(2));
            if (b5 == nd3.e || b5 == nd3.f) {
                throw new IllegalStateException(String.format("Can't set property %s of %s", b6.f(), b5.f()));
            }
            if ((b5 instanceof bc3) && (b6 instanceof oc3)) {
                ((bc3) b5).A(b6.e().intValue(), b7);
                return b7;
            }
            if (b5 instanceof cd3) {
                ((cd3) b5).m(b6.f(), b7);
            }
            return b7;
        }
        if (ordinal == 17) {
            if (list.isEmpty()) {
                return new bc3();
            }
            bc3 bc3Var = new bc3();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                nd3 b8 = rl3Var.b((nd3) it.next());
                if (b8 instanceof jc3) {
                    throw new IllegalStateException("Failed to evaluate array element");
                }
                bc3Var.A(i, b8);
                i++;
            }
            return bc3Var;
        }
        if (ordinal == 18) {
            if (list.isEmpty()) {
                return new fd3();
            }
            if (list.size() % 2 != 0) {
                throw new IllegalArgumentException(String.format("CREATE_OBJECT requires an even number of arguments, found %s", Integer.valueOf(list.size())));
            }
            fd3 fd3Var = new fd3();
            while (i < list.size() - 1) {
                nd3 b9 = rl3Var.b((nd3) list.get(i));
                nd3 b10 = rl3Var.b((nd3) list.get(i + 1));
                if ((b9 instanceof jc3) || (b10 instanceof jc3)) {
                    throw new IllegalStateException("Failed to evaluate map entry");
                }
                fd3Var.m(b9.f(), b10);
                i += 2;
            }
            return fd3Var;
        }
        if (ordinal == 35 || ordinal == 36) {
            en3.h(yf3.GET_PROPERTY.name(), 2, list);
            nd3 b11 = rl3Var.b((nd3) list.get(0));
            nd3 b12 = rl3Var.b((nd3) list.get(1));
            if ((b11 instanceof bc3) && en3.k(b12)) {
                return ((bc3) b11).s(b12.e().intValue());
            }
            if (b11 instanceof cd3) {
                return ((cd3) b11).o(b12.f());
            }
            if (b11 instanceof wd3) {
                if ("length".equals(b12.f())) {
                    return new oc3(Double.valueOf(b11.f().length()));
                }
                if (en3.k(b12) && b12.e().doubleValue() < b11.f().length()) {
                    return new wd3(String.valueOf(b11.f().charAt(b12.e().intValue())));
                }
            }
            return nd3.e;
        }
        switch (ordinal) {
            case 62:
                en3.h(yf3.TYPEOF.name(), 1, list);
                nd3 b13 = rl3Var.b((nd3) list.get(0));
                if (b13 instanceof yd3) {
                    str2 = "undefined";
                } else if (b13 instanceof gc3) {
                    str2 = "boolean";
                } else if (b13 instanceof oc3) {
                    str2 = "number";
                } else if (b13 instanceof wd3) {
                    str2 = "string";
                } else if (b13 instanceof kd3) {
                    str2 = "function";
                } else {
                    if ((b13 instanceof pd3) || (b13 instanceof jc3)) {
                        throw new IllegalArgumentException(String.format("Unsupported value type %s in typeof", b13));
                    }
                    str2 = "object";
                }
                return new wd3(str2);
            case 63:
                en3.h(yf3.UNDEFINED.name(), 0, list);
                return nd3.e;
            case 64:
                en3.i(yf3.VAR.name(), 1, list);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    nd3 b14 = rl3Var.b((nd3) it2.next());
                    if (!(b14 instanceof wd3)) {
                        throw new IllegalArgumentException(String.format("Expected string for var name. got %s", b14.getClass().getCanonicalName()));
                    }
                    rl3Var.e(b14.f(), nd3.e);
                }
                return nd3.e;
            default:
                return super.b(str);
        }
    }
}
