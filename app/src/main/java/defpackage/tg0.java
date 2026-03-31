package defpackage;

import android.content.Context;
import android.net.Uri;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class tg0 {
    private final tg0 a;

    tg0(tg0 tg0Var) {
        this.a = tg0Var;
    }

    public static tg0 a(Context context, Uri uri) {
        return new gr2(null, context, uri);
    }

    public abstract String b();

    public abstract String c();
}
