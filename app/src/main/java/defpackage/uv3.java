package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class uv3 extends hu3 {
    protected uv3() {
        this.a.add(cw3.FOR_IN);
        this.a.add(cw3.FOR_IN_CONST);
        this.a.add(cw3.FOR_IN_LET);
        this.a.add(cw3.FOR_LET);
        this.a.add(cw3.FOR_OF);
        this.a.add(cw3.FOR_OF_CONST);
        this.a.add(cw3.FOR_OF_LET);
        this.a.add(cw3.WHILE);
    }

    private static rt3 c(pv3 pv3Var, Iterator it, rt3 rt3Var) {
        if (it != null) {
            while (it.hasNext()) {
                rt3 c = pv3Var.a((rt3) it.next()).c((fs3) rt3Var);
                if (c instanceof ns3) {
                    ns3 ns3Var = (ns3) c;
                    if ("break".equals(ns3Var.b())) {
                        return rt3.e;
                    }
                    if ("return".equals(ns3Var.b())) {
                        return ns3Var;
                    }
                }
            }
        }
        return rt3.e;
    }

    private static rt3 d(pv3 pv3Var, rt3 rt3Var, rt3 rt3Var2) {
        return c(pv3Var, rt3Var.i(), rt3Var2);
    }

    private static rt3 e(pv3 pv3Var, rt3 rt3Var, rt3 rt3Var2) {
        if (rt3Var instanceof Iterable) {
            return c(pv3Var, ((Iterable) rt3Var).iterator(), rt3Var2);
        }
        throw new IllegalArgumentException("Non-iterable type in for...of loop.");
    }

    @Override // defpackage.hu3
    public final rt3 a(String str, v14 v14Var, List list) {
        cw3 cw3Var = cw3.ADD;
        int ordinal = i34.e(str).ordinal();
        if (ordinal == 65) {
            i34.h(cw3.WHILE.name(), 4, list);
            rt3 rt3Var = (rt3) list.get(0);
            rt3 rt3Var2 = (rt3) list.get(1);
            rt3 rt3Var3 = (rt3) list.get(2);
            rt3 b = v14Var.b((rt3) list.get(3));
            if (v14Var.b(rt3Var3).h().booleanValue()) {
                rt3 c = v14Var.c((fs3) b);
                if (c instanceof ns3) {
                    ns3 ns3Var = (ns3) c;
                    if ("break".equals(ns3Var.b())) {
                        return rt3.e;
                    }
                    if ("return".equals(ns3Var.b())) {
                        return ns3Var;
                    }
                }
            }
            while (v14Var.b(rt3Var).h().booleanValue()) {
                rt3 c2 = v14Var.c((fs3) b);
                if (c2 instanceof ns3) {
                    ns3 ns3Var2 = (ns3) c2;
                    if ("break".equals(ns3Var2.b())) {
                        return rt3.e;
                    }
                    if ("return".equals(ns3Var2.b())) {
                        return ns3Var2;
                    }
                }
                v14Var.b(rt3Var2);
            }
            return rt3.e;
        }
        switch (ordinal) {
            case 26:
                i34.h(cw3.FOR_IN.name(), 3, list);
                if (!(list.get(0) instanceof au3)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN must be a string");
                }
                return d(new rv3(v14Var, ((rt3) list.get(0)).f()), v14Var.b((rt3) list.get(1)), v14Var.b((rt3) list.get(2)));
            case 27:
                i34.h(cw3.FOR_IN_CONST.name(), 3, list);
                if (!(list.get(0) instanceof au3)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_CONST must be a string");
                }
                return d(new kv3(v14Var, ((rt3) list.get(0)).f()), v14Var.b((rt3) list.get(1)), v14Var.b((rt3) list.get(2)));
            case 28:
                i34.h(cw3.FOR_IN_LET.name(), 3, list);
                if (!(list.get(0) instanceof au3)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_LET must be a string");
                }
                return d(new nv3(v14Var, ((rt3) list.get(0)).f()), v14Var.b((rt3) list.get(1)), v14Var.b((rt3) list.get(2)));
            case 29:
                i34.h(cw3.FOR_LET.name(), 4, list);
                rt3 b2 = v14Var.b((rt3) list.get(0));
                if (!(b2 instanceof fs3)) {
                    throw new IllegalArgumentException("Initializer variables in FOR_LET must be an ArrayList");
                }
                fs3 fs3Var = (fs3) b2;
                rt3 rt3Var4 = (rt3) list.get(1);
                rt3 rt3Var5 = (rt3) list.get(2);
                rt3 b3 = v14Var.b((rt3) list.get(3));
                v14 a = v14Var.a();
                for (int i = 0; i < fs3Var.p(); i++) {
                    String f = fs3Var.r(i).f();
                    a.g(f, v14Var.d(f));
                }
                while (v14Var.b(rt3Var4).h().booleanValue()) {
                    rt3 c3 = v14Var.c((fs3) b3);
                    if (c3 instanceof ns3) {
                        ns3 ns3Var3 = (ns3) c3;
                        if ("break".equals(ns3Var3.b())) {
                            return rt3.e;
                        }
                        if ("return".equals(ns3Var3.b())) {
                            return ns3Var3;
                        }
                    }
                    v14 a2 = v14Var.a();
                    for (int i2 = 0; i2 < fs3Var.p(); i2++) {
                        String f2 = fs3Var.r(i2).f();
                        a2.g(f2, a.d(f2));
                    }
                    a2.b(rt3Var5);
                    a = a2;
                }
                return rt3.e;
            case 30:
                i34.h(cw3.FOR_OF.name(), 3, list);
                if (!(list.get(0) instanceof au3)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF must be a string");
                }
                return e(new rv3(v14Var, ((rt3) list.get(0)).f()), v14Var.b((rt3) list.get(1)), v14Var.b((rt3) list.get(2)));
            case 31:
                i34.h(cw3.FOR_OF_CONST.name(), 3, list);
                if (!(list.get(0) instanceof au3)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_CONST must be a string");
                }
                return e(new kv3(v14Var, ((rt3) list.get(0)).f()), v14Var.b((rt3) list.get(1)), v14Var.b((rt3) list.get(2)));
            case 32:
                i34.h(cw3.FOR_OF_LET.name(), 3, list);
                if (!(list.get(0) instanceof au3)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_LET must be a string");
                }
                return e(new nv3(v14Var, ((rt3) list.get(0)).f()), v14Var.b((rt3) list.get(1)), v14Var.b((rt3) list.get(2)));
            default:
                return super.b(str);
        }
    }
}
