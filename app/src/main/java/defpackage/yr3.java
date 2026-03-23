package defpackage;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class yr3 extends fd3 {
    private final ob3 n;

    public yr3(ob3 ob3Var) {
        this.n = ob3Var;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.fd3, defpackage.nd3
    public final nd3 k(String str, rl3 rl3Var, List list) {
        switch (str.hashCode()) {
            case 21624207:
                if (str.equals("getEventName")) {
                    en3.h("getEventName", 0, list);
                    return new wd3(this.n.b().d());
                }
                break;
            case 45521504:
                if (str.equals("getTimestamp")) {
                    en3.h("getTimestamp", 0, list);
                    return new oc3(Double.valueOf(this.n.b().a()));
                }
                break;
            case 146575578:
                if (str.equals("getParamValue")) {
                    en3.h("getParamValue", 1, list);
                    return mo3.b(this.n.b().c(rl3Var.b((nd3) list.get(0)).f()));
                }
                break;
            case 700587132:
                if (str.equals("getParams")) {
                    en3.h("getParams", 0, list);
                    Map e = this.n.b().e();
                    fd3 fd3Var = new fd3();
                    for (String str2 : e.keySet()) {
                        fd3Var.m(str2, mo3.b(e.get(str2)));
                    }
                    return fd3Var;
                }
                break;
            case 920706790:
                if (str.equals("setParamValue")) {
                    en3.h("setParamValue", 2, list);
                    String f = rl3Var.b((nd3) list.get(0)).f();
                    nd3 b = rl3Var.b((nd3) list.get(1));
                    this.n.b().g(f, en3.f(b));
                    return b;
                }
                break;
            case 1570616835:
                if (str.equals("setEventName")) {
                    en3.h("setEventName", 1, list);
                    nd3 b2 = rl3Var.b((nd3) list.get(0));
                    if (nd3.e.equals(b2) || nd3.f.equals(b2)) {
                        throw new IllegalArgumentException("Illegal event name");
                    }
                    this.n.b().f(b2.f());
                    return new wd3(b2.f());
                }
                break;
        }
        return super.k(str, rl3Var, list);
    }
}
