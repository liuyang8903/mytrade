package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class wf extends ur1 {
    public wf() {
        super(false);
    }

    @Override // defpackage.ur1
    public String b() {
        return "boolean";
    }

    @Override // defpackage.ur1
    public /* bridge */ /* synthetic */ void h(Bundle bundle, String str, Object obj) {
        m(bundle, str, ((Boolean) obj).booleanValue());
    }

    @Override // defpackage.ur1
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public Boolean a(Bundle bundle, String str) {
        k61.e(bundle, "bundle");
        k61.e(str, "key");
        Bundle a = bj2.a(bundle);
        if (!bj2.b(a, str) || bj2.w(a, str)) {
            return null;
        }
        return Boolean.valueOf(bj2.e(a, str));
    }

    @Override // defpackage.ur1
    public Boolean l(String str) {
        boolean z;
        k61.e(str, "value");
        if (k61.a(str, "true")) {
            z = true;
        } else {
            if (!k61.a(str, "false")) {
                throw new IllegalArgumentException("A boolean NavType only accepts \"true\" or \"false\" values.");
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public void m(Bundle bundle, String str, boolean z) {
        k61.e(bundle, "bundle");
        k61.e(str, "key");
        mj2.c(mj2.a(bundle), str, z);
    }
}
