package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class q11 extends ml1 {
    public q11() {
        super(false);
    }

    @Override // defpackage.ml1
    public String b() {
        return "integer";
    }

    @Override // defpackage.ml1
    public /* bridge */ /* synthetic */ void h(Bundle bundle, String str, Object obj) {
        m(bundle, str, ((Number) obj).intValue());
    }

    @Override // defpackage.ml1
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public Integer a(Bundle bundle, String str) {
        v11.e(bundle, "bundle");
        v11.e(str, "key");
        return Integer.valueOf(l82.j(l82.a(bundle), str));
    }

    @Override // defpackage.ml1
    public Integer l(String str) {
        int parseInt;
        v11.e(str, "value");
        if (yi2.B(str, "0x", false, 2, null)) {
            String substring = str.substring(2);
            v11.d(substring, "substring(...)");
            parseInt = Integer.parseInt(substring, xk.a(16));
        } else {
            parseInt = Integer.parseInt(str);
        }
        return Integer.valueOf(parseInt);
    }

    public void m(Bundle bundle, String str, int i) {
        v11.e(bundle, "bundle");
        v11.e(str, "key");
        w82.g(w82.a(bundle), str, i);
    }
}
