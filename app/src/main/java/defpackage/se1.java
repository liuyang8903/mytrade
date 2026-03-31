package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class se1 extends f20 {
    public se1() {
        super(true);
    }

    @Override // defpackage.ur1
    public String b() {
        return "long[]";
    }

    @Override // defpackage.f20
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public long[] k() {
        return new long[0];
    }

    @Override // defpackage.ur1
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public long[] a(Bundle bundle, String str) {
        k61.e(bundle, "bundle");
        k61.e(str, "key");
        Bundle a = bj2.a(bundle);
        if (!bj2.b(a, str) || bj2.w(a, str)) {
            return null;
        }
        return bj2.m(a, str);
    }

    @Override // defpackage.ur1
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public long[] l(String str) {
        k61.e(str, "value");
        return new long[]{((Number) ur1.h.l(str)).longValue()};
    }

    @Override // defpackage.ur1
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public long[] g(String str, long[] jArr) {
        long[] y;
        k61.e(str, "value");
        return (jArr == null || (y = f8.y(jArr, l(str))) == null) ? l(str) : y;
    }

    @Override // defpackage.ur1
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public void h(Bundle bundle, String str, long[] jArr) {
        k61.e(bundle, "bundle");
        k61.e(str, "key");
        Bundle a = mj2.a(bundle);
        if (jArr != null) {
            mj2.j(a, str, jArr);
        } else {
            mj2.k(a, str);
        }
    }

    @Override // defpackage.f20
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public List l(long[] jArr) {
        List h0;
        if (jArr == null || (h0 = f8.h0(jArr)) == null) {
            return j20.j();
        }
        ArrayList arrayList = new ArrayList(j20.t(h0, 10));
        Iterator it = h0.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).longValue()));
        }
        return arrayList;
    }

    @Override // defpackage.ur1
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public boolean j(long[] jArr, long[] jArr2) {
        return f8.d(jArr != null ? f8.G(jArr) : null, jArr2 != null ? f8.G(jArr2) : null);
    }
}
