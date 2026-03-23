package com.google.android.gms.measurement.internal;

import defpackage.bl3;
import defpackage.cl3;
import defpackage.cm3;
import defpackage.cx3;
import defpackage.dl3;
import defpackage.dm3;
import defpackage.em3;
import defpackage.fl3;
import defpackage.fm3;
import defpackage.su3;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class r9 {
    private String a;
    private boolean b;
    private dm3 c;
    private BitSet d;
    private BitSet e;
    private Map f;
    private Map g;
    final /* synthetic */ b h;

    /* synthetic */ r9(b bVar, String str, cx3 cx3Var) {
        this.h = bVar;
        this.a = str;
        this.b = true;
        this.d = new BitSet();
        this.e = new BitSet();
        this.f = new defpackage.c8();
        this.g = new defpackage.c8();
    }

    final cl3 a(int i) {
        ArrayList arrayList;
        List list;
        bl3 A = cl3.A();
        A.t(i);
        A.v(this.b);
        dm3 dm3Var = this.c;
        if (dm3Var != null) {
            A.w(dm3Var);
        }
        cm3 E = dm3.E();
        E.u(g9.H(this.d));
        E.w(g9.H(this.e));
        Map map = this.f;
        if (map == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(map.size());
            for (Integer num : this.f.keySet()) {
                int intValue = num.intValue();
                Long l = (Long) this.f.get(num);
                if (l != null) {
                    dl3 B = fl3.B();
                    B.u(intValue);
                    B.t(l.longValue());
                    arrayList2.add((fl3) B.q());
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList != null) {
            E.t(arrayList);
        }
        Map map2 = this.g;
        if (map2 == null) {
            list = Collections.EMPTY_LIST;
        } else {
            ArrayList arrayList3 = new ArrayList(map2.size());
            for (Integer num2 : this.g.keySet()) {
                em3 C = fm3.C();
                C.u(num2.intValue());
                List list2 = (List) this.g.get(num2);
                if (list2 != null) {
                    Collections.sort(list2);
                    C.t(list2);
                }
                arrayList3.add((fm3) C.q());
            }
            list = arrayList3;
        }
        E.v(list);
        A.u(E);
        return (cl3) A.q();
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
            su3.c();
            g z = this.h.a.z();
            String str = this.a;
            y2 y2Var = z2.Y;
            if (z.B(str, y2Var) && u9Var.b()) {
                list.clear();
            }
            su3.c();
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

    /* synthetic */ r9(b bVar, String str, dm3 dm3Var, BitSet bitSet, BitSet bitSet2, Map map, Map map2, cx3 cx3Var) {
        this.h = bVar;
        this.a = str;
        this.d = bitSet;
        this.e = bitSet2;
        this.f = map;
        this.g = new defpackage.c8();
        for (Integer num : map2.keySet()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((Long) map2.get(num));
            this.g.put(num, arrayList);
        }
        this.b = false;
        this.c = dm3Var;
    }
}
