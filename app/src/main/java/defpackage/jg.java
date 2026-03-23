package defpackage;

import android.content.ComponentCallbacks2;
import android.content.Context;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class jg {
    public static Object a(Context context) {
        ComponentCallbacks2 a = m70.a(context.getApplicationContext());
        mw1.a(a instanceof ws0, "Hilt BroadcastReceiver must be attached to an @HiltAndroidApp Application. Found: %s", a.getClass());
        return ((ws0) a).e();
    }
}
