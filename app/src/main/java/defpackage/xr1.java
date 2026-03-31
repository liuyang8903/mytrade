package defpackage;

import android.net.Uri;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class xr1 {
    public static final xr1 a = new xr1();

    private xr1() {
    }

    public static /* synthetic */ String c(xr1 xr1Var, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return xr1Var.b(str, str2);
    }

    public final String a(String str) {
        k61.e(str, "s");
        String decode = Uri.decode(str);
        k61.d(decode, "decode(...)");
        return decode;
    }

    public final String b(String str, String str2) {
        k61.e(str, "s");
        String encode = Uri.encode(str, str2);
        k61.d(encode, "encode(...)");
        return encode;
    }

    public final Uri d(String str) {
        k61.e(str, "uriString");
        Uri parse = Uri.parse(str);
        k61.d(parse, "parse(...)");
        return parse;
    }
}
