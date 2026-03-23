package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class kd3 extends sc3 implements cd3 {
    protected final List o;
    protected final List p;
    protected rl3 q;

    private kd3(kd3 kd3Var) {
        super(kd3Var.m);
        ArrayList arrayList = new ArrayList(kd3Var.o.size());
        this.o = arrayList;
        arrayList.addAll(kd3Var.o);
        ArrayList arrayList2 = new ArrayList(kd3Var.p.size());
        this.p = arrayList2;
        arrayList2.addAll(kd3Var.p);
        this.q = kd3Var.q;
    }

    @Override // defpackage.sc3
    public final nd3 a(rl3 rl3Var, List list) {
        rl3 a = this.q.a();
        for (int i = 0; i < this.o.size(); i++) {
            if (i < list.size()) {
                a.e((String) this.o.get(i), rl3Var.b((nd3) list.get(i)));
            } else {
                a.e((String) this.o.get(i), nd3.e);
            }
        }
        for (nd3 nd3Var : this.p) {
            nd3 b = a.b(nd3Var);
            if (b instanceof pd3) {
                b = a.b(nd3Var);
            }
            if (b instanceof jc3) {
                return ((jc3) b).a();
            }
        }
        return nd3.e;
    }

    @Override // defpackage.sc3, defpackage.nd3
    public final nd3 d() {
        return new kd3(this);
    }

    public kd3(String str, List list, List list2, rl3 rl3Var) {
        super(str);
        this.o = new ArrayList();
        this.q = rl3Var;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.o.add(((nd3) it.next()).f());
            }
        }
        this.p = new ArrayList(list2);
    }
}
