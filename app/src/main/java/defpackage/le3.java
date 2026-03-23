package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class le3 extends de3 {
    protected le3() {
        this.a.add(yf3.APPLY);
        this.a.add(yf3.BLOCK);
        this.a.add(yf3.BREAK);
        this.a.add(yf3.CASE);
        this.a.add(yf3.DEFAULT);
        this.a.add(yf3.CONTINUE);
        this.a.add(yf3.DEFINE_FUNCTION);
        this.a.add(yf3.FN);
        this.a.add(yf3.IF);
        this.a.add(yf3.QUOTE);
        this.a.add(yf3.RETURN);
        this.a.add(yf3.SWITCH);
        this.a.add(yf3.TERNARY);
    }

    private static nd3 c(rl3 rl3Var, List list) {
        en3.i(yf3.FN.name(), 2, list);
        nd3 b = rl3Var.b((nd3) list.get(0));
        nd3 b2 = rl3Var.b((nd3) list.get(1));
        if (!(b2 instanceof bc3)) {
            throw new IllegalArgumentException(String.format("FN requires an ArrayValue of parameter names found %s", b2.getClass().getCanonicalName()));
        }
        List v = ((bc3) b2).v();
        List arrayList = new ArrayList();
        if (list.size() > 2) {
            arrayList = list.subList(2, list.size());
        }
        return new kd3(b.f(), v, arrayList, rl3Var);
    }

    @Override // defpackage.de3
    public final nd3 a(String str, rl3 rl3Var, List list) {
        yf3 yf3Var = yf3.ADD;
        int ordinal = en3.e(str).ordinal();
        if (ordinal == 2) {
            en3.h(yf3.APPLY.name(), 3, list);
            nd3 b = rl3Var.b((nd3) list.get(0));
            String f = rl3Var.b((nd3) list.get(1)).f();
            nd3 b2 = rl3Var.b((nd3) list.get(2));
            if (!(b2 instanceof bc3)) {
                throw new IllegalArgumentException(String.format("Function arguments for Apply are not a list found %s", b2.getClass().getCanonicalName()));
            }
            if (f.isEmpty()) {
                throw new IllegalArgumentException("Function name for apply is undefined");
            }
            return b.k(f, rl3Var, ((bc3) b2).v());
        }
        if (ordinal == 15) {
            en3.h(yf3.BREAK.name(), 0, list);
            return nd3.g;
        }
        if (ordinal == 25) {
            return c(rl3Var, list);
        }
        if (ordinal == 41) {
            en3.i(yf3.IF.name(), 2, list);
            nd3 b3 = rl3Var.b((nd3) list.get(0));
            nd3 b4 = rl3Var.b((nd3) list.get(1));
            nd3 b5 = list.size() > 2 ? rl3Var.b((nd3) list.get(2)) : null;
            nd3 nd3Var = nd3.e;
            nd3 c = b3.h().booleanValue() ? rl3Var.c((bc3) b4) : b5 != null ? rl3Var.c((bc3) b5) : nd3Var;
            return c instanceof jc3 ? c : nd3Var;
        }
        if (ordinal == 54) {
            return new bc3(list);
        }
        if (ordinal == 57) {
            if (list.isEmpty()) {
                return nd3.i;
            }
            en3.h(yf3.RETURN.name(), 1, list);
            return new jc3("return", rl3Var.b((nd3) list.get(0)));
        }
        if (ordinal != 19) {
            if (ordinal == 20) {
                en3.i(yf3.DEFINE_FUNCTION.name(), 2, list);
                nd3 c2 = c(rl3Var, list);
                sc3 sc3Var = (sc3) c2;
                if (sc3Var.b() == null) {
                    rl3Var.g("", c2);
                    return c2;
                }
                rl3Var.g(sc3Var.b(), c2);
                return c2;
            }
            if (ordinal == 60) {
                en3.h(yf3.SWITCH.name(), 3, list);
                nd3 b6 = rl3Var.b((nd3) list.get(0));
                nd3 b7 = rl3Var.b((nd3) list.get(1));
                nd3 b8 = rl3Var.b((nd3) list.get(2));
                if (!(b7 instanceof bc3)) {
                    throw new IllegalArgumentException("Malformed SWITCH statement, cases are not a list");
                }
                if (!(b8 instanceof bc3)) {
                    throw new IllegalArgumentException("Malformed SWITCH statement, case statements are not a list");
                }
                bc3 bc3Var = (bc3) b7;
                bc3 bc3Var2 = (bc3) b8;
                boolean z = false;
                for (int i = 0; i < bc3Var.r(); i++) {
                    if (z || b6.equals(rl3Var.b(bc3Var.s(i)))) {
                        nd3 b9 = rl3Var.b(bc3Var2.s(i));
                        if (b9 instanceof jc3) {
                            return ((jc3) b9).b().equals("break") ? nd3.e : b9;
                        }
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (bc3Var.r() + 1 == bc3Var2.r()) {
                    nd3 b10 = rl3Var.b(bc3Var2.s(bc3Var.r()));
                    if (b10 instanceof jc3) {
                        String b11 = ((jc3) b10).b();
                        if (b11.equals("return") || b11.equals("continue")) {
                            return b10;
                        }
                    }
                }
                return nd3.e;
            }
            if (ordinal == 61) {
                en3.h(yf3.TERNARY.name(), 3, list);
                return rl3Var.b((nd3) list.get(0)).h().booleanValue() ? rl3Var.b((nd3) list.get(1)) : rl3Var.b((nd3) list.get(2));
            }
            switch (ordinal) {
                case 11:
                    return rl3Var.a().c(new bc3(list));
                case 12:
                    en3.h(yf3.BREAK.name(), 0, list);
                    return nd3.h;
                case 13:
                    break;
                default:
                    return super.b(str);
            }
        }
        if (list.isEmpty()) {
            return nd3.e;
        }
        nd3 b12 = rl3Var.b((nd3) list.get(0));
        return b12 instanceof bc3 ? rl3Var.c((bc3) b12) : nd3.e;
    }
}
