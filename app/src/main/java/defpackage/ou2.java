package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ou2 extends f20 {
    public ou2() {
        super(true);
    }

    @Override // defpackage.ur1
    public String b() {
        return "List<String>";
    }

    @Override // defpackage.f20
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public List k() {
        return j20.j();
    }

    @Override // defpackage.ur1
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public List a(Bundle bundle, String str) {
        k61.e(bundle, "bundle");
        k61.e(str, "key");
        Bundle a = bj2.a(bundle);
        if (!bj2.b(a, str) || bj2.w(a, str)) {
            return null;
        }
        return f8.i0(bj2.s(a, str));
    }

    @Override // defpackage.ur1
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public List l(String str) {
        k61.e(str, "value");
        return j20.d(str);
    }

    @Override // defpackage.ur1
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public List g(String str, List list) {
        List i0;
        k61.e(str, "value");
        return (list == null || (i0 = j20.i0(list, l(str))) == null) ? l(str) : i0;
    }

    @Override // defpackage.ur1
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public void h(Bundle bundle, String str, List list) {
        k61.e(bundle, "bundle");
        k61.e(str, "key");
        Bundle a = mj2.a(bundle);
        if (list != null) {
            mj2.q(a, str, (String[]) list.toArray(new String[0]));
        } else {
            mj2.k(a, str);
        }
    }

    @Override // defpackage.f20
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public List l(List list) {
        if (list == null) {
            return j20.j();
        }
        ArrayList arrayList = new ArrayList(j20.t(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(xr1.c(xr1.a, (String) it.next(), null, 2, null));
        }
        return arrayList;
    }

    @Override // defpackage.ur1
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public boolean j(List list, List list2) {
        return f8.d(list != null ? (String[]) list.toArray(new String[0]) : null, list2 != null ? (String[]) list2.toArray(new String[0]) : null);
    }
}
