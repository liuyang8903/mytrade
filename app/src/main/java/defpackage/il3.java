package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class il3 {
    private static final il3 b = new il3();
    private n02 a = null;

    public static n02 a(Context context) {
        return b.b(context);
    }

    public final synchronized n02 b(Context context) {
        try {
            if (this.a == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                this.a = new n02(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.a;
    }
}
