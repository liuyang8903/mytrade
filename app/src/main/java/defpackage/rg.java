package defpackage;

import android.content.ComponentCallbacks2;
import android.content.Context;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class rg {
    public static Object a(Context context) {
        ComponentCallbacks2 a = r80.a(context.getApplicationContext());
        z42.a(a instanceof yw0, "Hilt BroadcastReceiver must be attached to an @HiltAndroidApp Application. Found: %s", a.getClass());
        return ((yw0) a).e();
    }
}
