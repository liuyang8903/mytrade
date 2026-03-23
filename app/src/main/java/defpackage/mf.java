package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class mf extends g10 {
    public mf() {
        super(true);
    }

    @Override // defpackage.ml1
    public String b() {
        return "List<Boolean>";
    }

    @Override // defpackage.g10
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public List k() {
        return j10.h();
    }

    @Override // defpackage.ml1
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public List a(Bundle bundle, String str) {
        v11.e(bundle, "bundle");
        v11.e(str, "key");
        Bundle a = l82.a(bundle);
        if (!l82.b(a, str) || l82.w(a, str)) {
            return null;
        }
        return i8.Z(l82.f(a, str));
    }

    @Override // defpackage.ml1
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public List l(String str) {
        v11.e(str, "value");
        return j10.d(ml1.n.l(str));
    }

    @Override // defpackage.ml1
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public List g(String str, List list) {
        List c0;
        v11.e(str, "value");
        return (list == null || (c0 = j10.c0(list, l(str))) == null) ? l(str) : c0;
    }

    @Override // defpackage.ml1
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public void h(Bundle bundle, String str, List list) {
        v11.e(bundle, "bundle");
        v11.e(str, "key");
        Bundle a = w82.a(bundle);
        if (list != null) {
            w82.d(a, str, j10.j0(list));
        } else {
            w82.k(a, str);
        }
    }

    @Override // defpackage.g10
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public List l(List list) {
        if (list == null) {
            return j10.h();
        }
        ArrayList arrayList = new ArrayList(j10.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Boolean) it.next()).booleanValue()));
        }
        return arrayList;
    }

    @Override // defpackage.ml1
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public boolean j(List list, List list2) {
        return i8.d(list != null ? (Boolean[]) list.toArray(new Boolean[0]) : null, list2 != null ? (Boolean[]) list2.toArray(new Boolean[0]) : null);
    }
}
