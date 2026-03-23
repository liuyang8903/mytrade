package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class qf3 extends de3 {
    protected qf3() {
        this.a.add(yf3.FOR_IN);
        this.a.add(yf3.FOR_IN_CONST);
        this.a.add(yf3.FOR_IN_LET);
        this.a.add(yf3.FOR_LET);
        this.a.add(yf3.FOR_OF);
        this.a.add(yf3.FOR_OF_CONST);
        this.a.add(yf3.FOR_OF_LET);
        this.a.add(yf3.WHILE);
    }

    private static nd3 c(lf3 lf3Var, Iterator it, nd3 nd3Var) {
        if (it != null) {
            while (it.hasNext()) {
                nd3 c = lf3Var.a((nd3) it.next()).c((bc3) nd3Var);
                if (c instanceof jc3) {
                    jc3 jc3Var = (jc3) c;
                    if ("break".equals(jc3Var.b())) {
                        return nd3.e;
                    }
                    if ("return".equals(jc3Var.b())) {
                        return jc3Var;
                    }
                }
            }
        }
        return nd3.e;
    }

    private static nd3 d(lf3 lf3Var, nd3 nd3Var, nd3 nd3Var2) {
        return c(lf3Var, nd3Var.i(), nd3Var2);
    }

    private static nd3 e(lf3 lf3Var, nd3 nd3Var, nd3 nd3Var2) {
        if (nd3Var instanceof Iterable) {
            return c(lf3Var, ((Iterable) nd3Var).iterator(), nd3Var2);
        }
        throw new IllegalArgumentException("Non-iterable type in for...of loop.");
    }

    @Override // defpackage.de3
    public final nd3 a(String str, rl3 rl3Var, List list) {
        yf3 yf3Var = yf3.ADD;
        int ordinal = en3.e(str).ordinal();
        if (ordinal == 65) {
            en3.h(yf3.WHILE.name(), 4, list);
            nd3 nd3Var = (nd3) list.get(0);
            nd3 nd3Var2 = (nd3) list.get(1);
            nd3 nd3Var3 = (nd3) list.get(2);
            nd3 b = rl3Var.b((nd3) list.get(3));
            if (rl3Var.b(nd3Var3).h().booleanValue()) {
                nd3 c = rl3Var.c((bc3) b);
                if (c instanceof jc3) {
                    jc3 jc3Var = (jc3) c;
                    if ("break".equals(jc3Var.b())) {
                        return nd3.e;
                    }
                    if ("return".equals(jc3Var.b())) {
                        return jc3Var;
                    }
                }
            }
            while (rl3Var.b(nd3Var).h().booleanValue()) {
                nd3 c2 = rl3Var.c((bc3) b);
                if (c2 instanceof jc3) {
                    jc3 jc3Var2 = (jc3) c2;
                    if ("break".equals(jc3Var2.b())) {
                        return nd3.e;
                    }
                    if ("return".equals(jc3Var2.b())) {
                        return jc3Var2;
                    }
                }
                rl3Var.b(nd3Var2);
            }
            return nd3.e;
        }
        switch (ordinal) {
            case 26:
                en3.h(yf3.FOR_IN.name(), 3, list);
                if (!(list.get(0) instanceof wd3)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN must be a string");
                }
                String f = ((nd3) list.get(0)).f();
                return d(new nf3(rl3Var, f), rl3Var.b((nd3) list.get(1)), rl3Var.b((nd3) list.get(2)));
            case 27:
                en3.h(yf3.FOR_IN_CONST.name(), 3, list);
                if (!(list.get(0) instanceof wd3)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_CONST must be a string");
                }
                String f2 = ((nd3) list.get(0)).f();
                return d(new gf3(rl3Var, f2), rl3Var.b((nd3) list.get(1)), rl3Var.b((nd3) list.get(2)));
            case 28:
                en3.h(yf3.FOR_IN_LET.name(), 3, list);
                if (!(list.get(0) instanceof wd3)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_LET must be a string");
                }
                String f3 = ((nd3) list.get(0)).f();
                return d(new jf3(rl3Var, f3), rl3Var.b((nd3) list.get(1)), rl3Var.b((nd3) list.get(2)));
            case 29:
                en3.h(yf3.FOR_LET.name(), 4, list);
                nd3 b2 = rl3Var.b((nd3) list.get(0));
                if (!(b2 instanceof bc3)) {
                    throw new IllegalArgumentException("Initializer variables in FOR_LET must be an ArrayList");
                }
                bc3 bc3Var = (bc3) b2;
                nd3 nd3Var4 = (nd3) list.get(1);
                nd3 nd3Var5 = (nd3) list.get(2);
                nd3 b3 = rl3Var.b((nd3) list.get(3));
                rl3 a = rl3Var.a();
                for (int i = 0; i < bc3Var.r(); i++) {
                    String f4 = bc3Var.s(i).f();
                    a.g(f4, rl3Var.d(f4));
                }
                while (rl3Var.b(nd3Var4).h().booleanValue()) {
                    nd3 c3 = rl3Var.c((bc3) b3);
                    if (c3 instanceof jc3) {
                        jc3 jc3Var3 = (jc3) c3;
                        if ("break".equals(jc3Var3.b())) {
                            return nd3.e;
                        }
                        if ("return".equals(jc3Var3.b())) {
                            return jc3Var3;
                        }
                    }
                    rl3 a2 = rl3Var.a();
                    for (int i2 = 0; i2 < bc3Var.r(); i2++) {
                        String f5 = bc3Var.s(i2).f();
                        a2.g(f5, a.d(f5));
                    }
                    a2.b(nd3Var5);
                    a = a2;
                }
                return nd3.e;
            case 30:
                en3.h(yf3.FOR_OF.name(), 3, list);
                if (!(list.get(0) instanceof wd3)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF must be a string");
                }
                String f6 = ((nd3) list.get(0)).f();
                return e(new nf3(rl3Var, f6), rl3Var.b((nd3) list.get(1)), rl3Var.b((nd3) list.get(2)));
            case 31:
                en3.h(yf3.FOR_OF_CONST.name(), 3, list);
                if (!(list.get(0) instanceof wd3)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_CONST must be a string");
                }
                String f7 = ((nd3) list.get(0)).f();
                return e(new gf3(rl3Var, f7), rl3Var.b((nd3) list.get(1)), rl3Var.b((nd3) list.get(2)));
            case 32:
                en3.h(yf3.FOR_OF_LET.name(), 3, list);
                if (!(list.get(0) instanceof wd3)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_LET must be a string");
                }
                String f8 = ((nd3) list.get(0)).f();
                return e(new jf3(rl3Var, f8), rl3Var.b((nd3) list.get(1)), rl3Var.b((nd3) list.get(2)));
            default:
                return super.b(str);
        }
    }
}
