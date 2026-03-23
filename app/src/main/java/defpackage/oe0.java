package defpackage;

import android.content.Context;
import android.net.Uri;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class oe0 {
    private final oe0 a;

    oe0(oe0 oe0Var) {
        this.a = oe0Var;
    }

    public static oe0 a(Context context, Uri uri) {
        return new zf2(null, context, uri);
    }

    public abstract String b();

    public abstract String c();
}
