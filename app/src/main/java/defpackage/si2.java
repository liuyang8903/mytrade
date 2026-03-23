package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class si2 extends ml1 {
    public si2() {
        super(true);
    }

    @Override // defpackage.ml1
    public String b() {
        return "string";
    }

    @Override // defpackage.ml1
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public String a(Bundle bundle, String str) {
        v11.e(bundle, "bundle");
        v11.e(str, "key");
        Bundle a = l82.a(bundle);
        if (!l82.b(a, str) || l82.w(a, str)) {
            return null;
        }
        return l82.r(a, str);
    }

    @Override // defpackage.ml1
    public String l(String str) {
        v11.e(str, "value");
        if (v11.a(str, "null")) {
            return null;
        }
        return str;
    }

    @Override // defpackage.ml1
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public void h(Bundle bundle, String str, String str2) {
        v11.e(bundle, "bundle");
        v11.e(str, "key");
        Bundle a = w82.a(bundle);
        if (str2 != null) {
            w82.p(a, str, str2);
        } else {
            w82.k(a, str);
        }
    }

    @Override // defpackage.ml1
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public String i(String str) {
        String c;
        return (str == null || (c = pl1.c(pl1.a, str, null, 2, null)) == null) ? "null" : c;
    }
}
