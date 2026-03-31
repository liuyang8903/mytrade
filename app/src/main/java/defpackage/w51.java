package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class w51 extends f20 {
    public w51() {
        super(true);
    }

    @Override // defpackage.ur1
    public String b() {
        return "integer[]";
    }

    @Override // defpackage.f20
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public int[] k() {
        return new int[0];
    }

    @Override // defpackage.ur1
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public int[] a(Bundle bundle, String str) {
        k61.e(bundle, "bundle");
        k61.e(str, "key");
        Bundle a = bj2.a(bundle);
        if (!bj2.b(a, str) || bj2.w(a, str)) {
            return null;
        }
        return bj2.k(a, str);
    }

    @Override // defpackage.ur1
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public int[] l(String str) {
        k61.e(str, "value");
        return new int[]{((Number) ur1.d.l(str)).intValue()};
    }

    @Override // defpackage.ur1
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public int[] g(String str, int[] iArr) {
        int[] x;
        k61.e(str, "value");
        return (iArr == null || (x = f8.x(iArr, l(str))) == null) ? l(str) : x;
    }

    @Override // defpackage.ur1
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public void h(Bundle bundle, String str, int[] iArr) {
        k61.e(bundle, "bundle");
        k61.e(str, "key");
        Bundle a = mj2.a(bundle);
        if (iArr != null) {
            mj2.h(a, str, iArr);
        } else {
            mj2.k(a, str);
        }
    }

    @Override // defpackage.f20
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public List l(int[] iArr) {
        List g0;
        if (iArr == null || (g0 = f8.g0(iArr)) == null) {
            return j20.j();
        }
        ArrayList arrayList = new ArrayList(j20.t(g0, 10));
        Iterator it = g0.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).intValue()));
        }
        return arrayList;
    }

    @Override // defpackage.ur1
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public boolean j(int[] iArr, int[] iArr2) {
        return f8.d(iArr != null ? f8.F(iArr) : null, iArr2 != null ? f8.F(iArr2) : null);
    }
}
