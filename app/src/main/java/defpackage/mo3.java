package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class mo3 {
    public static nd3 a(xm3 xm3Var) {
        if (xm3Var == null) {
            return nd3.e;
        }
        int I = xm3Var.I() - 1;
        if (I == 1) {
            return xm3Var.H() ? new wd3(xm3Var.C()) : nd3.l;
        }
        if (I == 2) {
            return xm3Var.G() ? new oc3(Double.valueOf(xm3Var.z())) : new oc3(null);
        }
        if (I == 3) {
            return xm3Var.F() ? new gc3(Boolean.valueOf(xm3Var.E())) : new gc3(null);
        }
        if (I != 4) {
            throw new IllegalArgumentException("Unknown type found. Cannot convert entity");
        }
        List D = xm3Var.D();
        ArrayList arrayList = new ArrayList();
        Iterator it = D.iterator();
        while (it.hasNext()) {
            arrayList.add(a((xm3) it.next()));
        }
        return new pd3(xm3Var.B(), arrayList);
    }

    public static nd3 b(Object obj) {
        if (obj == null) {
            return nd3.f;
        }
        if (obj instanceof String) {
            return new wd3((String) obj);
        }
        if (obj instanceof Double) {
            return new oc3((Double) obj);
        }
        if (obj instanceof Long) {
            return new oc3(Double.valueOf(((Long) obj).doubleValue()));
        }
        if (obj instanceof Integer) {
            return new oc3(Double.valueOf(((Integer) obj).doubleValue()));
        }
        if (obj instanceof Boolean) {
            return new gc3((Boolean) obj);
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            bc3 bc3Var = new bc3();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                bc3Var.A(bc3Var.r(), b(it.next()));
            }
            return bc3Var;
        }
        fd3 fd3Var = new fd3();
        Map map = (Map) obj;
        for (Object obj2 : map.keySet()) {
            nd3 b = b(map.get(obj2));
            if (obj2 != null) {
                if (!(obj2 instanceof String)) {
                    obj2 = obj2.toString();
                }
                fd3Var.m((String) obj2, b);
            }
        }
        return fd3Var;
    }
}
