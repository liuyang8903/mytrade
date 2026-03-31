package defpackage;

import android.net.Uri;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class b44 {
    private static final z7 a = new z7();

    public static synchronized Uri a(String str) {
        synchronized (b44.class) {
            z7 z7Var = a;
            Uri uri = (Uri) z7Var.get("com.google.android.gms.measurement");
            if (uri != null) {
                return uri;
            }
            Uri parse = Uri.parse("content://com.google.android.gms.phenotype/".concat(String.valueOf(Uri.encode("com.google.android.gms.measurement"))));
            z7Var.put("com.google.android.gms.measurement", parse);
            return parse;
        }
    }
}
