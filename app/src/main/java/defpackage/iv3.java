package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class iv3 extends hu3 {
    protected iv3() {
        this.a.add(cw3.AND);
        this.a.add(cw3.NOT);
        this.a.add(cw3.OR);
    }

    @Override // defpackage.hu3
    public final rt3 a(String str, v14 v14Var, List list) {
        cw3 cw3Var = cw3.ADD;
        int ordinal = i34.e(str).ordinal();
        if (ordinal == 1) {
            i34.h(cw3.AND.name(), 2, list);
            rt3 b = v14Var.b((rt3) list.get(0));
            return !b.h().booleanValue() ? b : v14Var.b((rt3) list.get(1));
        }
        if (ordinal == 47) {
            i34.h(cw3.NOT.name(), 1, list);
            return new ks3(Boolean.valueOf(!v14Var.b((rt3) list.get(0)).h().booleanValue()));
        }
        if (ordinal != 50) {
            return super.b(str);
        }
        i34.h(cw3.OR.name(), 2, list);
        rt3 b2 = v14Var.b((rt3) list.get(0));
        return b2.h().booleanValue() ? b2 : v14Var.b((rt3) list.get(1));
    }
}
