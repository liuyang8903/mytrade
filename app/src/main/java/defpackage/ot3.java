package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ot3 extends ws3 implements gt3 {
    protected final List o;
    protected final List p;
    protected v14 q;

    private ot3(ot3 ot3Var) {
        super(ot3Var.m);
        ArrayList arrayList = new ArrayList(ot3Var.o.size());
        this.o = arrayList;
        arrayList.addAll(ot3Var.o);
        ArrayList arrayList2 = new ArrayList(ot3Var.p.size());
        this.p = arrayList2;
        arrayList2.addAll(ot3Var.p);
        this.q = ot3Var.q;
    }

    @Override // defpackage.ws3
    public final rt3 b(v14 v14Var, List list) {
        v14 a = this.q.a();
        for (int i = 0; i < this.o.size(); i++) {
            if (i < list.size()) {
                a.e((String) this.o.get(i), v14Var.b((rt3) list.get(i)));
            } else {
                a.e((String) this.o.get(i), rt3.e);
            }
        }
        for (rt3 rt3Var : this.p) {
            rt3 b = a.b(rt3Var);
            if (b instanceof tt3) {
                b = a.b(rt3Var);
            }
            if (b instanceof ns3) {
                return ((ns3) b).a();
            }
        }
        return rt3.e;
    }

    @Override // defpackage.ws3, defpackage.rt3
    public final rt3 d() {
        return new ot3(this);
    }

    public ot3(String str, List list, List list2, v14 v14Var) {
        super(str);
        this.o = new ArrayList();
        this.q = v14Var;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.o.add(((rt3) it.next()).f());
            }
        }
        this.p = new ArrayList(list2);
    }
}
