package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class xq0 extends f20 {
    public xq0() {
        super(true);
    }

    @Override // defpackage.ur1
    public String b() {
        return "float[]";
    }

    @Override // defpackage.f20
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public float[] k() {
        return new float[0];
    }

    @Override // defpackage.ur1
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public float[] a(Bundle bundle, String str) {
        k61.e(bundle, "bundle");
        k61.e(str, "key");
        Bundle a = bj2.a(bundle);
        if (!bj2.b(a, str) || bj2.w(a, str)) {
            return null;
        }
        return bj2.i(a, str);
    }

    @Override // defpackage.ur1
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public float[] l(String str) {
        k61.e(str, "value");
        return new float[]{((Number) ur1.k.l(str)).floatValue()};
    }

    @Override // defpackage.ur1
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public float[] g(String str, float[] fArr) {
        float[] w;
        k61.e(str, "value");
        return (fArr == null || (w = f8.w(fArr, l(str))) == null) ? l(str) : w;
    }

    @Override // defpackage.ur1
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public void h(Bundle bundle, String str, float[] fArr) {
        k61.e(bundle, "bundle");
        k61.e(str, "key");
        Bundle a = mj2.a(bundle);
        if (fArr != null) {
            mj2.f(a, str, fArr);
        } else {
            mj2.k(a, str);
        }
    }

    @Override // defpackage.f20
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public List l(float[] fArr) {
        List f0;
        if (fArr == null || (f0 = f8.f0(fArr)) == null) {
            return j20.j();
        }
        ArrayList arrayList = new ArrayList(j20.t(f0, 10));
        Iterator it = f0.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).floatValue()));
        }
        return arrayList;
    }

    @Override // defpackage.ur1
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public boolean j(float[] fArr, float[] fArr2) {
        return f8.d(fArr != null ? f8.E(fArr) : null, fArr2 != null ? f8.E(fArr2) : null);
    }
}
