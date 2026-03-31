package com.google.android.gms.measurement.internal;

import defpackage.f14;
import defpackage.fd4;
import defpackage.g14;
import defpackage.g24;
import defpackage.h14;
import defpackage.h24;
import defpackage.i24;
import defpackage.j14;
import defpackage.j24;
import defpackage.va4;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class r9 {
    private String a;
    private boolean b;
    private h24 c;
    private BitSet d;
    private BitSet e;
    private Map f;
    private Map g;
    final /* synthetic */ b h;

    /* synthetic */ r9(b bVar, String str, fd4 fd4Var) {
        this.h = bVar;
        this.a = str;
        this.b = true;
        this.d = new BitSet();
        this.e = new BitSet();
        this.f = new defpackage.z7();
        this.g = new defpackage.z7();
    }

    final g14 a(int i) {
        ArrayList arrayList;
        List list;
        f14 A = g14.A();
        A.u(i);
        A.w(this.b);
        h24 h24Var = this.c;
        if (h24Var != null) {
            A.x(h24Var);
        }
        g24 E = h24.E();
        E.v(g9.H(this.d));
        E.x(g9.H(this.e));
        Map map = this.f;
        if (map == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(map.size());
            for (Integer num : this.f.keySet()) {
                int intValue = num.intValue();
                Long l = (Long) this.f.get(num);
                if (l != null) {
                    h14 B = j14.B();
                    B.v(intValue);
                    B.u(l.longValue());
                    arrayList2.add((j14) B.r());
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList != null) {
            E.u(arrayList);
        }
        Map map2 = this.g;
        if (map2 == null) {
            list = Collections.EMPTY_LIST;
        } else {
            ArrayList arrayList3 = new ArrayList(map2.size());
            for (Integer num2 : this.g.keySet()) {
                i24 C = j24.C();
                C.v(num2.intValue());
                List list2 = (List) this.g.get(num2);
                if (list2 != null) {
                    Collections.sort(list2);
                    C.u(list2);
                }
                arrayList3.add((j24) C.r());
            }
            list = arrayList3;
        }
        E.w(list);
        A.v(E);
        return (g14) A.r();
    }

    final void c(u9 u9Var) {
        int a = u9Var.a();
        Boolean bool = u9Var.c;
        if (bool != null) {
            this.e.set(a, bool.booleanValue());
        }
        Boolean bool2 = u9Var.d;
        if (bool2 != null) {
            this.d.set(a, bool2.booleanValue());
        }
        if (u9Var.e != null) {
            Map map = this.f;
            Integer valueOf = Integer.valueOf(a);
            Long l = (Long) map.get(valueOf);
            long longValue = u9Var.e.longValue() / 1000;
            if (l == null || longValue > l.longValue()) {
                this.f.put(valueOf, Long.valueOf(longValue));
            }
        }
        if (u9Var.f != null) {
            Map map2 = this.g;
            Integer valueOf2 = Integer.valueOf(a);
            List list = (List) map2.get(valueOf2);
            if (list == null) {
                list = new ArrayList();
                this.g.put(valueOf2, list);
            }
            if (u9Var.c()) {
                list.clear();
            }
            va4.c();
            g z = this.h.a.z();
            String str = this.a;
            y2 y2Var = z2.Y;
            if (z.B(str, y2Var) && u9Var.b()) {
                list.clear();
            }
            va4.c();
            if (!this.h.a.z().B(this.a, y2Var)) {
                list.add(Long.valueOf(u9Var.f.longValue() / 1000));
                return;
            }
            Long valueOf3 = Long.valueOf(u9Var.f.longValue() / 1000);
            if (list.contains(valueOf3)) {
                return;
            }
            list.add(valueOf3);
        }
    }

    /* synthetic */ r9(b bVar, String str, h24 h24Var, BitSet bitSet, BitSet bitSet2, Map map, Map map2, fd4 fd4Var) {
        this.h = bVar;
        this.a = str;
        this.d = bitSet;
        this.e = bitSet2;
        this.f = map;
        this.g = new defpackage.z7();
        for (Integer num : map2.keySet()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((Long) map2.get(num));
            this.g.put(num, arrayList);
        }
        this.b = false;
        this.c = h24Var;
    }
}
