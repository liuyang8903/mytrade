package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class xw3 extends sc3 {
    final boolean o;
    final boolean p;
    final /* synthetic */ bx3 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xw3(bx3 bx3Var, boolean z, boolean z2) {
        super("log");
        this.q = bx3Var;
        this.o = z;
        this.p = z2;
    }

    @Override // defpackage.sc3
    public final nd3 a(rl3 rl3Var, List list) {
        uw3 uw3Var;
        uw3 uw3Var2;
        uw3 uw3Var3;
        en3.i("log", 1, list);
        if (list.size() == 1) {
            uw3Var3 = this.q.o;
            uw3Var3.a(3, rl3Var.b((nd3) list.get(0)).f(), Collections.EMPTY_LIST, this.o, this.p);
            return nd3.e;
        }
        int b = en3.b(rl3Var.b((nd3) list.get(0)).e().doubleValue());
        int i = b != 2 ? b != 3 ? b != 5 ? b != 6 ? 3 : 2 : 5 : 1 : 4;
        String f = rl3Var.b((nd3) list.get(1)).f();
        if (list.size() == 2) {
            uw3Var2 = this.q.o;
            uw3Var2.a(i, f, Collections.EMPTY_LIST, this.o, this.p);
            return nd3.e;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 2; i2 < Math.min(list.size(), 5); i2++) {
            arrayList.add(rl3Var.b((nd3) list.get(i2)).f());
        }
        uw3Var = this.q.o;
        uw3Var.a(i, f, arrayList, this.o, this.p);
        return nd3.e;
    }
}
