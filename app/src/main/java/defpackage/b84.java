package defpackage;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class b84 extends jt3 {
    private final sr3 n;

    public b84(sr3 sr3Var) {
        this.n = sr3Var;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.jt3, defpackage.rt3
    public final rt3 k(String str, v14 v14Var, List list) {
        switch (str.hashCode()) {
            case 21624207:
                if (str.equals("getEventName")) {
                    i34.h("getEventName", 0, list);
                    return new au3(this.n.b().d());
                }
                break;
            case 45521504:
                if (str.equals("getTimestamp")) {
                    i34.h("getTimestamp", 0, list);
                    return new ss3(Double.valueOf(this.n.b().a()));
                }
                break;
            case 146575578:
                if (str.equals("getParamValue")) {
                    i34.h("getParamValue", 1, list);
                    return p44.b(this.n.b().c(v14Var.b((rt3) list.get(0)).f()));
                }
                break;
            case 700587132:
                if (str.equals("getParams")) {
                    i34.h("getParams", 0, list);
                    Map e = this.n.b().e();
                    jt3 jt3Var = new jt3();
                    for (String str2 : e.keySet()) {
                        jt3Var.m(str2, p44.b(e.get(str2)));
                    }
                    return jt3Var;
                }
                break;
            case 920706790:
                if (str.equals("setParamValue")) {
                    i34.h("setParamValue", 2, list);
                    String f = v14Var.b((rt3) list.get(0)).f();
                    rt3 b = v14Var.b((rt3) list.get(1));
                    this.n.b().g(f, i34.f(b));
                    return b;
                }
                break;
            case 1570616835:
                if (str.equals("setEventName")) {
                    i34.h("setEventName", 1, list);
                    rt3 b2 = v14Var.b((rt3) list.get(0));
                    if (rt3.e.equals(b2) || rt3.f.equals(b2)) {
                        throw new IllegalArgumentException("Illegal event name");
                    }
                    this.n.b().f(b2.f());
                    return new au3(b2.f());
                }
                break;
        }
        return super.k(str, v14Var, list);
    }
}
