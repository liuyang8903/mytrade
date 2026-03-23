package defpackage;

import android.net.Uri;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class yn3 {
    private static final c8 a = new c8();

    public static synchronized Uri a(String str) {
        synchronized (yn3.class) {
            c8 c8Var = a;
            Uri uri = (Uri) c8Var.get("com.google.android.gms.measurement");
            if (uri != null) {
                return uri;
            }
            Uri parse = Uri.parse("content://com.google.android.gms.phenotype/".concat(String.valueOf(Uri.encode("com.google.android.gms.measurement"))));
            c8Var.put("com.google.android.gms.measurement", parse);
            return parse;
        }
    }
}
