package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class p44 {
    public static rt3 a(b34 b34Var) {
        if (b34Var == null) {
            return rt3.e;
        }
        int I = b34Var.I() - 1;
        if (I == 1) {
            return b34Var.H() ? new au3(b34Var.C()) : rt3.l;
        }
        if (I == 2) {
            return b34Var.G() ? new ss3(Double.valueOf(b34Var.z())) : new ss3(null);
        }
        if (I == 3) {
            return b34Var.F() ? new ks3(Boolean.valueOf(b34Var.E())) : new ks3(null);
        }
        if (I != 4) {
            throw new IllegalArgumentException("Unknown type found. Cannot convert entity");
        }
        List D = b34Var.D();
        ArrayList arrayList = new ArrayList();
        Iterator it = D.iterator();
        while (it.hasNext()) {
            arrayList.add(a((b34) it.next()));
        }
        return new tt3(b34Var.B(), arrayList);
    }

    public static rt3 b(Object obj) {
        if (obj == null) {
            return rt3.f;
        }
        if (obj instanceof String) {
            return new au3((String) obj);
        }
        if (obj instanceof Double) {
            return new ss3((Double) obj);
        }
        if (obj instanceof Long) {
            return new ss3(Double.valueOf(((Long) obj).doubleValue()));
        }
        if (obj instanceof Integer) {
            return new ss3(Double.valueOf(((Integer) obj).doubleValue()));
        }
        if (obj instanceof Boolean) {
            return new ks3((Boolean) obj);
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            fs3 fs3Var = new fs3();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                fs3Var.B(fs3Var.p(), b(it.next()));
            }
            return fs3Var;
        }
        jt3 jt3Var = new jt3();
        Map map = (Map) obj;
        for (Object obj2 : map.keySet()) {
            rt3 b = b(map.get(obj2));
            if (obj2 != null) {
                if (!(obj2 instanceof String)) {
                    obj2 = obj2.toString();
                }
                jt3Var.m((String) obj2, b);
            }
        }
        return jt3Var;
    }
}
