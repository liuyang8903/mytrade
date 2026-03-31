package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class uf extends f20 {
    public uf() {
        super(true);
    }

    @Override // defpackage.ur1
    public String b() {
        return "boolean[]";
    }

    @Override // defpackage.f20
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public boolean[] k() {
        return new boolean[0];
    }

    @Override // defpackage.ur1
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public boolean[] a(Bundle bundle, String str) {
        k61.e(bundle, "bundle");
        k61.e(str, "key");
        Bundle a = bj2.a(bundle);
        if (!bj2.b(a, str) || bj2.w(a, str)) {
            return null;
        }
        return bj2.f(a, str);
    }

    @Override // defpackage.ur1
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public boolean[] l(String str) {
        k61.e(str, "value");
        return new boolean[]{((Boolean) ur1.n.l(str)).booleanValue()};
    }

    @Override // defpackage.ur1
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public boolean[] g(String str, boolean[] zArr) {
        boolean[] A;
        k61.e(str, "value");
        return (zArr == null || (A = f8.A(zArr, l(str))) == null) ? l(str) : A;
    }

    @Override // defpackage.ur1
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public void h(Bundle bundle, String str, boolean[] zArr) {
        k61.e(bundle, "bundle");
        k61.e(str, "key");
        Bundle a = mj2.a(bundle);
        if (zArr != null) {
            mj2.d(a, str, zArr);
        } else {
            mj2.k(a, str);
        }
    }

    @Override // defpackage.f20
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public List l(boolean[] zArr) {
        List j0;
        if (zArr == null || (j0 = f8.j0(zArr)) == null) {
            return j20.j();
        }
        ArrayList arrayList = new ArrayList(j20.t(j0, 10));
        Iterator it = j0.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Boolean) it.next()).booleanValue()));
        }
        return arrayList;
    }

    @Override // defpackage.ur1
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public boolean j(boolean[] zArr, boolean[] zArr2) {
        return f8.d(zArr != null ? f8.D(zArr) : null, zArr2 != null ? f8.D(zArr2) : null);
    }
}
