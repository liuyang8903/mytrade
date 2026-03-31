package defpackage;

import android.content.Context;
import okio.internal.Buffer;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class yo0 {
    public static int a(Context context) {
        int a = et1.a(context);
        if (a == 1 || a == 2 || a == 3 || a == 5) {
            return Buffer.SEGMENTING_THRESHOLD;
        }
        return 1047552;
    }
}
