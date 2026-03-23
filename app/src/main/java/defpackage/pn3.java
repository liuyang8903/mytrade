package defpackage;

import android.net.Uri;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class pn3 {
    private final uf2 a;

    pn3(uf2 uf2Var) {
        this.a = uf2Var;
    }

    public final String a(Uri uri, String str, String str2, String str3) {
        if (uri == null) {
            return null;
        }
        uf2 uf2Var = (uf2) this.a.get(uri.toString());
        if (uf2Var == null) {
            return null;
        }
        return (String) uf2Var.get("".concat(String.valueOf(str3)));
    }
}
