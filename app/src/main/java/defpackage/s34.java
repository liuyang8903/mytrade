package defpackage;

import android.net.Uri;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class s34 {
    private final br2 a;

    s34(br2 br2Var) {
        this.a = br2Var;
    }

    public final String a(Uri uri, String str, String str2, String str3) {
        if (uri == null) {
            return null;
        }
        br2 br2Var = (br2) this.a.get(uri.toString());
        if (br2Var == null) {
            return null;
        }
        return (String) br2Var.get("".concat(String.valueOf(str3)));
    }
}
