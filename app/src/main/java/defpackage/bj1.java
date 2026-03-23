package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class bj1 {
    private final Context a;

    public bj1(Context context) {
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
            v11.b(context);
            String resourceName = context.getResources().getResourceName(i);
            v11.b(resourceName);
            return resourceName;
        } catch (Resources.NotFoundException unused) {
            return String.valueOf(i);
        }
    }
}
