package defpackage;

import defpackage.sf2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ql1 {
    public static final boolean a(sf2.e eVar, int i, int i2) {
        k61.e(eVar, "<this>");
        Map d = eVar.d();
        if (!d.containsKey(Integer.valueOf(i))) {
            return false;
        }
        Map map = (Map) d.get(Integer.valueOf(i));
        if (map == null) {
            map = lh1.h();
        }
        return map.containsKey(Integer.valueOf(i2));
    }

    public static final List b(sf2.e eVar, int i, int i2) {
        k61.e(eVar, "<this>");
        if (i == i2) {
            return j20.j();
        }
        return c(eVar, new ArrayList(), i2 > i, i, i2);
    }

    private static final List c(sf2.e eVar, List list, boolean z, int i, int i2) {
        int i3;
        boolean z2;
        while (true) {
            if (z) {
                if (i >= i2) {
                    return list;
                }
            } else if (i <= i2) {
                return list;
            }
            i12 e = z ? eVar.e(i) : eVar.f(i);
            if (e == null) {
                return null;
            }
            Map map = (Map) e.a();
            Iterator it = ((Iterable) e.b()).iterator();
            while (it.hasNext()) {
                i3 = ((Number) it.next()).intValue();
                if (!z) {
                    if (i2 <= i3 && i3 < i) {
                        Object obj = map.get(Integer.valueOf(i3));
                        k61.b(obj);
                        list.add(obj);
                        z2 = true;
                        break;
                    }
                } else if (i + 1 <= i3 && i3 <= i2) {
                    Object obj2 = map.get(Integer.valueOf(i3));
                    k61.b(obj2);
                    list.add(obj2);
                    z2 = true;
                    break;
                }
            }
            i3 = i;
            z2 = false;
            if (!z2) {
                return null;
            }
            i = i3;
        }
    }

    public static final boolean d(zb0 zb0Var, int i, int i2) {
        k61.e(zb0Var, "<this>");
        if (i > i2 && zb0Var.l) {
            return false;
        }
        Set c = zb0Var.c();
        return zb0Var.k && (c == null || !c.contains(Integer.valueOf(i)));
    }
}
