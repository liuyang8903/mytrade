package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class we1 extends ur1 {
    public we1() {
        super(false);
    }

    @Override // defpackage.ur1
    public String b() {
        return "long";
    }

    @Override // defpackage.ur1
    public /* bridge */ /* synthetic */ void h(Bundle bundle, String str, Object obj) {
        m(bundle, str, ((Number) obj).longValue());
    }

    @Override // defpackage.ur1
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public Long a(Bundle bundle, String str) {
        k61.e(bundle, "bundle");
        k61.e(str, "key");
        return Long.valueOf(bj2.l(bj2.a(bundle), str));
    }

    @Override // defpackage.ur1
    public Long l(String str) {
        String str2;
        long parseLong;
        k61.e(str, "value");
        if (vu2.w(str, "L", false, 2, null)) {
            str2 = str.substring(0, str.length() - 1);
            k61.d(str2, "substring(...)");
        } else {
            str2 = str;
        }
        if (vu2.H(str, "0x", false, 2, null)) {
            String substring = str2.substring(2);
            k61.d(substring, "substring(...)");
            parseLong = Long.parseLong(substring, pl.a(16));
        } else {
            parseLong = Long.parseLong(str2);
        }
        return Long.valueOf(parseLong);
    }

    public void m(Bundle bundle, String str, long j) {
        k61.e(bundle, "bundle");
        k61.e(str, "key");
        mj2.i(mj2.a(bundle), str, j);
    }
}
