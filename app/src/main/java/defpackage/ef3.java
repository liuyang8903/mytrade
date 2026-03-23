package defpackage;

import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ef3 extends de3 {
    protected ef3() {
        this.a.add(yf3.AND);
        this.a.add(yf3.NOT);
        this.a.add(yf3.OR);
    }

    @Override // defpackage.de3
    public final nd3 a(String str, rl3 rl3Var, List list) {
        yf3 yf3Var = yf3.ADD;
        int ordinal = en3.e(str).ordinal();
        if (ordinal == 1) {
            en3.h(yf3.AND.name(), 2, list);
            nd3 b = rl3Var.b((nd3) list.get(0));
            return !b.h().booleanValue() ? b : rl3Var.b((nd3) list.get(1));
        }
        if (ordinal == 47) {
            en3.h(yf3.NOT.name(), 1, list);
            return new gc3(Boolean.valueOf(!rl3Var.b((nd3) list.get(0)).h().booleanValue()));
        }
        if (ordinal != 50) {
            return super.b(str);
        }
        en3.h(yf3.OR.name(), 2, list);
        nd3 b2 = rl3Var.b((nd3) list.get(0));
        return b2.h().booleanValue() ? b2 : rl3Var.b((nd3) list.get(1));
    }
}
