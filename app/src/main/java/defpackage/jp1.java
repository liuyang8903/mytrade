package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class jp1 {
    private final Context a;

    public jp1(Context context) {
        this.a = context;
    }

    public final Object a() {
        Context context = this.a;
        Context applicationContext = context != null ? context.getApplicationContext() : null;
        if (applicationContext instanceof Application) {
            return (Application) applicationContext;
        }
        return null;
    }

    public final Context b() {
        return this.a;
    }

    public final String c(int i) {
        try {
            Context context = this.a;
            k61.b(context);
            String resourceName = context.getResources().getResourceName(i);
            k61.b(resourceName);
            return resourceName;
        } catch (Resources.NotFoundException unused) {
            return String.valueOf(i);
        }
    }
}
