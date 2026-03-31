package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class b61 extends ur1 {
    public b61() {
        super(false);
    }

    @Override // defpackage.ur1
    public String b() {
        return "integer";
    }

    @Override // defpackage.ur1
    public /* bridge */ /* synthetic */ void h(Bundle bundle, String str, Object obj) {
        m(bundle, str, ((Number) obj).intValue());
    }

    @Override // defpackage.ur1
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public Integer a(Bundle bundle, String str) {
        k61.e(bundle, "bundle");
        k61.e(str, "key");
        return Integer.valueOf(bj2.j(bj2.a(bundle), str));
    }

    @Override // defpackage.ur1
    public Integer l(String str) {
        int parseInt;
        k61.e(str, "value");
        if (vu2.H(str, "0x", false, 2, null)) {
            String substring = str.substring(2);
            k61.d(substring, "substring(...)");
            parseInt = Integer.parseInt(substring, pl.a(16));
        } else {
            parseInt = Integer.parseInt(str);
        }
        return Integer.valueOf(parseInt);
    }

    public void m(Bundle bundle, String str, int i) {
        k61.e(bundle, "bundle");
        k61.e(str, "key");
        mj2.g(mj2.a(bundle), str, i);
    }
}
