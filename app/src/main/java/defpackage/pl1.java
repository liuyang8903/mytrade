package defpackage;

import android.net.Uri;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class pl1 {
    public static final pl1 a = new pl1();

    private pl1() {
    }

    public static /* synthetic */ String c(pl1 pl1Var, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return pl1Var.b(str, str2);
    }

    public final String a(String str) {
        v11.e(str, "s");
        String decode = Uri.decode(str);
        v11.d(decode, "decode(...)");
        return decode;
    }

    public final String b(String str, String str2) {
        v11.e(str, "s");
        String encode = Uri.encode(str, str2);
        v11.d(encode, "encode(...)");
        return encode;
    }

    public final Uri d(String str) {
        v11.e(str, "uriString");
        Uri parse = Uri.parse(str);
        v11.d(parse, "parse(...)");
        return parse;
    }
}
