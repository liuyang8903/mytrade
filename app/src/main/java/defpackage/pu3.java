package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class pu3 extends hu3 {
    protected pu3() {
        this.a.add(cw3.APPLY);
        this.a.add(cw3.BLOCK);
        this.a.add(cw3.BREAK);
        this.a.add(cw3.CASE);
        this.a.add(cw3.DEFAULT);
        this.a.add(cw3.CONTINUE);
        this.a.add(cw3.DEFINE_FUNCTION);
        this.a.add(cw3.FN);
        this.a.add(cw3.IF);
        this.a.add(cw3.QUOTE);
        this.a.add(cw3.RETURN);
        this.a.add(cw3.SWITCH);
        this.a.add(cw3.TERNARY);
    }

    private static rt3 c(v14 v14Var, List list) {
        i34.i(cw3.FN.name(), 2, list);
        rt3 b = v14Var.b((rt3) list.get(0));
        rt3 b2 = v14Var.b((rt3) list.get(1));
        if (!(b2 instanceof fs3)) {
            throw new IllegalArgumentException(String.format("FN requires an ArrayValue of parameter names found %s", b2.getClass().getCanonicalName()));
        }
        List w = ((fs3) b2).w();
        List arrayList = new ArrayList();
        if (list.size() > 2) {
            arrayList = list.subList(2, list.size());
        }
        return new ot3(b.f(), w, arrayList, v14Var);
    }

    @Override // defpackage.hu3
    public final rt3 a(String str, v14 v14Var, List list) {
        cw3 cw3Var = cw3.ADD;
        int ordinal = i34.e(str).ordinal();
        if (ordinal == 2) {
            i34.h(cw3.APPLY.name(), 3, list);
            rt3 b = v14Var.b((rt3) list.get(0));
            String f = v14Var.b((rt3) list.get(1)).f();
            rt3 b2 = v14Var.b((rt3) list.get(2));
            if (!(b2 instanceof fs3)) {
                throw new IllegalArgumentException(String.format("Function arguments for Apply are not a list found %s", b2.getClass().getCanonicalName()));
            }
            if (f.isEmpty()) {
                throw new IllegalArgumentException("Function name for apply is undefined");
            }
            return b.k(f, v14Var, ((fs3) b2).w());
        }
        if (ordinal == 15) {
            i34.h(cw3.BREAK.name(), 0, list);
            return rt3.g;
        }
        if (ordinal == 25) {
            return c(v14Var, list);
        }
        if (ordinal == 41) {
            i34.i(cw3.IF.name(), 2, list);
            rt3 b3 = v14Var.b((rt3) list.get(0));
            rt3 b4 = v14Var.b((rt3) list.get(1));
            rt3 b5 = list.size() > 2 ? v14Var.b((rt3) list.get(2)) : null;
            rt3 rt3Var = rt3.e;
            rt3 c = b3.h().booleanValue() ? v14Var.c((fs3) b4) : b5 != null ? v14Var.c((fs3) b5) : rt3Var;
            return c instanceof ns3 ? c : rt3Var;
        }
        if (ordinal == 54) {
            return new fs3(list);
        }
        if (ordinal == 57) {
            if (list.isEmpty()) {
                return rt3.i;
            }
            i34.h(cw3.RETURN.name(), 1, list);
            return new ns3("return", v14Var.b((rt3) list.get(0)));
        }
        if (ordinal != 19) {
            if (ordinal == 20) {
                i34.i(cw3.DEFINE_FUNCTION.name(), 2, list);
                rt3 c2 = c(v14Var, list);
                ws3 ws3Var = (ws3) c2;
                if (ws3Var.c() == null) {
                    v14Var.g("", c2);
                    return c2;
                }
                v14Var.g(ws3Var.c(), c2);
                return c2;
            }
            if (ordinal == 60) {
                i34.h(cw3.SWITCH.name(), 3, list);
                rt3 b6 = v14Var.b((rt3) list.get(0));
                rt3 b7 = v14Var.b((rt3) list.get(1));
                rt3 b8 = v14Var.b((rt3) list.get(2));
                if (!(b7 instanceof fs3)) {
                    throw new IllegalArgumentException("Malformed SWITCH statement, cases are not a list");
                }
                if (!(b8 instanceof fs3)) {
                    throw new IllegalArgumentException("Malformed SWITCH statement, case statements are not a list");
                }
                fs3 fs3Var = (fs3) b7;
                fs3 fs3Var2 = (fs3) b8;
                boolean z = false;
                for (int i = 0; i < fs3Var.p(); i++) {
                    if (z || b6.equals(v14Var.b(fs3Var.r(i)))) {
                        rt3 b9 = v14Var.b(fs3Var2.r(i));
                        if (b9 instanceof ns3) {
                            return ((ns3) b9).b().equals("break") ? rt3.e : b9;
                        }
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (fs3Var.p() + 1 == fs3Var2.p()) {
                    rt3 b10 = v14Var.b(fs3Var2.r(fs3Var.p()));
                    if (b10 instanceof ns3) {
                        String b11 = ((ns3) b10).b();
                        if (b11.equals("return") || b11.equals("continue")) {
                            return b10;
                        }
                    }
                }
                return rt3.e;
            }
            if (ordinal == 61) {
                i34.h(cw3.TERNARY.name(), 3, list);
                return v14Var.b((rt3) list.get(0)).h().booleanValue() ? v14Var.b((rt3) list.get(1)) : v14Var.b((rt3) list.get(2));
            }
            switch (ordinal) {
                case 11:
                    return v14Var.a().c(new fs3(list));
                case 12:
                    i34.h(cw3.BREAK.name(), 0, list);
                    return rt3.h;
                case 13:
                    break;
                default:
                    return super.b(str);
            }
        }
        if (list.isEmpty()) {
            return rt3.e;
        }
        rt3 b12 = v14Var.b((rt3) list.get(0));
        return b12 instanceof fs3 ? v14Var.c((fs3) b12) : rt3.e;
    }
}
