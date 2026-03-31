package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class gr0 extends ur1 {
    public gr0() {
        super(false);
    }

    @Override // defpackage.ur1
    public String b() {
        return "float";
    }

    @Override // defpackage.ur1
    public /* bridge */ /* synthetic */ void h(Bundle bundle, String str, Object obj) {
        m(bundle, str, ((Number) obj).floatValue());
    }

    @Override // defpackage.ur1
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public Float a(Bundle bundle, String str) {
        k61.e(bundle, "bundle");
        k61.e(str, "key");
        return Float.valueOf(bj2.h(bj2.a(bundle), str));
    }

    @Override // defpackage.ur1
    public Float l(String str) {
        k61.e(str, "value");
        return Float.valueOf(Float.parseFloat(str));
    }

    public void m(Bundle bundle, String str, float f) {
        k61.e(bundle, "bundle");
        k61.e(str, "key");
        mj2.e(mj2.a(bundle), str, f);
    }
}
