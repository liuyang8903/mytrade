package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class pu2 extends ur1 {
    public pu2() {
        super(true);
    }

    @Override // defpackage.ur1
    public String b() {
        return "string";
    }

    @Override // defpackage.ur1
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public String a(Bundle bundle, String str) {
        k61.e(bundle, "bundle");
        k61.e(str, "key");
        Bundle a = bj2.a(bundle);
        if (!bj2.b(a, str) || bj2.w(a, str)) {
            return null;
        }
        return bj2.r(a, str);
    }

    @Override // defpackage.ur1
    public String l(String str) {
        k61.e(str, "value");
        if (k61.a(str, "null")) {
            return null;
        }
        return str;
    }

    @Override // defpackage.ur1
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public void h(Bundle bundle, String str, String str2) {
        k61.e(bundle, "bundle");
        k61.e(str, "key");
        Bundle a = mj2.a(bundle);
        if (str2 != null) {
            mj2.p(a, str, str2);
        } else {
            mj2.k(a, str);
        }
    }

    @Override // defpackage.ur1
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public String i(String str) {
        String c;
        return (str == null || (c = xr1.c(xr1.a, str, null, 2, null)) == null) ? "null" : c;
    }
}
