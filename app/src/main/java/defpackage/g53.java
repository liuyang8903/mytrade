package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class g53 {
    private static final g53 b = new g53();
    private ns1 a = null;

    public static ns1 a(Context context) {
        return b.b(context);
    }

    public final synchronized ns1 b(Context context) {
        try {
            if (this.a == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                this.a = new ns1(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.a;
    }
}
