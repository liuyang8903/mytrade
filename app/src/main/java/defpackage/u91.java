package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class u91 extends ml1 {
    public u91() {
        super(false);
    }

    @Override // defpackage.ml1
    public String b() {
        return "long";
    }

    @Override // defpackage.ml1
    public /* bridge */ /* synthetic */ void h(Bundle bundle, String str, Object obj) {
        m(bundle, str, ((Number) obj).longValue());
    }

    @Override // defpackage.ml1
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public Long a(Bundle bundle, String str) {
        v11.e(bundle, "bundle");
        v11.e(str, "key");
        return Long.valueOf(l82.l(l82.a(bundle), str));
    }

    @Override // defpackage.ml1
    public Long l(String str) {
        String str2;
        long parseLong;
        v11.e(str, "value");
        if (yi2.q(str, "L", false, 2, null)) {
            str2 = str.substring(0, str.length() - 1);
            v11.d(str2, "substring(...)");
        } else {
            str2 = str;
        }
        if (yi2.B(str, "0x", false, 2, null)) {
            String substring = str2.substring(2);
            v11.d(substring, "substring(...)");
            parseLong = Long.parseLong(substring, xk.a(16));
        } else {
            parseLong = Long.parseLong(str2);
        }
        return Long.valueOf(parseLong);
    }

    public void m(Bundle bundle, String str, long j) {
        v11.e(bundle, "bundle");
        v11.e(str, "key");
        w82.i(w82.a(bundle), str, j);
    }
}
