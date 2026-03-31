package defpackage;

import android.os.Bundle;
import defpackage.fj2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class vi2 {
    private final Map a;
    private final Map b;
    private final Map c;
    private final Map d;
    private final fj2.b e;

    public vi2(Map map) {
        k61.e(map, "initialState");
        this.a = lh1.r(map);
        this.b = new LinkedHashMap();
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
        this.e = new fj2.b() { // from class: ui2
            @Override // fj2.b
            public final Bundle a() {
                Bundle g;
                g = vi2.g(vi2.this);
                return g;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle g(vi2 vi2Var) {
        i12[] i12VarArr;
        for (Map.Entry entry : lh1.q(vi2Var.d).entrySet()) {
            vi2Var.h((String) entry.getKey(), ((mo1) entry.getValue()).getValue());
        }
        for (Map.Entry entry2 : lh1.q(vi2Var.b).entrySet()) {
            vi2Var.h((String) entry2.getKey(), ((fj2.b) entry2.getValue()).a());
        }
        Map map = vi2Var.a;
        if (map.isEmpty()) {
            i12VarArr = new i12[0];
        } else {
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry entry3 : map.entrySet()) {
                arrayList.add(f53.a((String) entry3.getKey(), entry3.getValue()));
            }
            i12VarArr = (i12[]) arrayList.toArray(new i12[0]);
        }
        Bundle a = hi.a((i12[]) Arrays.copyOf(i12VarArr, i12VarArr.length));
        mj2.a(a);
        return a;
    }

    public final Object b(String str) {
        Object value;
        k61.e(str, "key");
        try {
            mo1 mo1Var = (mo1) this.d.get(str);
            if (mo1Var != null && (value = mo1Var.getValue()) != null) {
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

    public final fj2.b e() {
        return this.e;
    }

    public final Object f(String str) {
        k61.e(str, "key");
        Object remove = this.a.remove(str);
        this.c.remove(str);
        return remove;
    }

    public final void h(String str, Object obj) {
        k61.e(str, "key");
        this.a.put(str, obj);
        mo1 mo1Var = (mo1) this.c.get(str);
        if (mo1Var != null) {
            mo1Var.setValue(obj);
        }
        mo1 mo1Var2 = (mo1) this.d.get(str);
        if (mo1Var2 != null) {
            mo1Var2.setValue(obj);
        }
    }

    public /* synthetic */ vi2(Map map, int i, qc0 qc0Var) {
        this((i & 1) != 0 ? lh1.h() : map);
    }
}
