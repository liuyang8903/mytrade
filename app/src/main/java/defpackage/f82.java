package defpackage;

import android.os.Bundle;
import defpackage.p82;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class f82 {
    private final Map a;
    private final Map b;
    private final Map c;
    private final Map d;
    private final p82.b e;

    public f82(Map map) {
        v11.e(map, "initialState");
        this.a = dc1.p(map);
        this.b = new LinkedHashMap();
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
        this.e = new p82.b() { // from class: e82
            @Override // p82.b
            public final Bundle a() {
                Bundle g;
                g = f82.g(f82.this);
                return g;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle g(f82 f82Var) {
        it1[] it1VarArr;
        for (Map.Entry entry : dc1.o(f82Var.d).entrySet()) {
            f82Var.h((String) entry.getKey(), ((ji1) entry.getValue()).getValue());
        }
        for (Map.Entry entry2 : dc1.o(f82Var.b).entrySet()) {
            f82Var.h((String) entry2.getKey(), ((p82.b) entry2.getValue()).a());
        }
        Map map = f82Var.a;
        if (map.isEmpty()) {
            it1VarArr = new it1[0];
        } else {
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry entry3 : map.entrySet()) {
                arrayList.add(ms2.a((String) entry3.getKey(), entry3.getValue()));
            }
            it1VarArr = (it1[]) arrayList.toArray(new it1[0]);
        }
        Bundle a = th.a((it1[]) Arrays.copyOf(it1VarArr, it1VarArr.length));
        w82.a(a);
        return a;
    }

    public final Object b(String str) {
        Object value;
        v11.e(str, "key");
        try {
            ji1 ji1Var = (ji1) this.d.get(str);
            if (ji1Var != null && (value = ji1Var.getValue()) != null) {
                return value;
            }
            return this.a.get(str);
        } catch (ClassCastException unused) {
            f(str);
            return null;
        }
    }

    public final Map c() {
        return this.d;
    }

    public final Map d() {
        return this.a;
    }

    public final p82.b e() {
        return this.e;
    }

    public final Object f(String str) {
        v11.e(str, "key");
        Object remove = this.a.remove(str);
        this.c.remove(str);
        return remove;
    }

    public final void h(String str, Object obj) {
        v11.e(str, "key");
        this.a.put(str, obj);
        ji1 ji1Var = (ji1) this.c.get(str);
        if (ji1Var != null) {
            ji1Var.setValue(obj);
        }
        ji1 ji1Var2 = (ji1) this.d.get(str);
        if (ji1Var2 != null) {
            ji1Var2.setValue(obj);
        }
    }

    public /* synthetic */ f82(Map map, int i, sa0 sa0Var) {
        this((i & 1) != 0 ? dc1.h() : map);
    }
}
