package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class nf extends ml1 {
    public nf() {
        super(false);
    }

    @Override // defpackage.ml1
    public String b() {
        return "boolean";
    }

    @Override // defpackage.ml1
    public /* bridge */ /* synthetic */ void h(Bundle bundle, String str, Object obj) {
        m(bundle, str, ((Boolean) obj).booleanValue());
    }

    @Override // defpackage.ml1
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public Boolean a(Bundle bundle, String str) {
        v11.e(bundle, "bundle");
        v11.e(str, "key");
        Bundle a = l82.a(bundle);
        if (!l82.b(a, str) || l82.w(a, str)) {
            return null;
        }
        return Boolean.valueOf(l82.e(a, str));
    }

    @Override // defpackage.ml1
    public Boolean l(String str) {
        boolean z;
        v11.e(str, "value");
        if (v11.a(str, "true")) {
            z = true;
        } else {
            if (!v11.a(str, "false")) {
                throw new IllegalArgumentException("A boolean NavType only accepts \"true\" or \"false\" values.");
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public void m(Bundle bundle, String str, boolean z) {
        v11.e(bundle, "bundle");
        v11.e(str, "key");
        w82.c(w82.a(bundle), str, z);
    }
}
