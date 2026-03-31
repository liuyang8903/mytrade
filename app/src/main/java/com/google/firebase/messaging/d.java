package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import android.util.Log;
import com.google.firebase.messaging.d;
import com.google.firebase.messaging.y;
import defpackage.gz2;
import defpackage.pz2;
import defpackage.q22;
import defpackage.t80;
import defpackage.v62;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class d {
    private static final Object c = new Object();
    private static o0 d;
    private final Context a;
    private final Executor b = new v62();

    public d(Context context) {
        this.a = context;
    }

    public static /* synthetic */ gz2 a(Context context, Intent intent, boolean z, gz2 gz2Var) {
        return (q22.e() && ((Integer) gz2Var.i()).intValue() == 402) ? e(context, intent, z).f(new v62(), new t80() { // from class: qo0
            @Override // defpackage.t80
            public final Object a(gz2 gz2Var2) {
                return d.d(gz2Var2);
            }
        }) : gz2Var;
    }

    public static /* synthetic */ Integer c(gz2 gz2Var) {
        return -1;
    }

    public static /* synthetic */ Integer d(gz2 gz2Var) {
        return 403;
    }

    private static gz2 e(Context context, Intent intent, boolean z) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        o0 f = f(context, "com.google.firebase.MESSAGING_EVENT");
        if (!z) {
            return f.d(intent).f(new v62(), new t80() { // from class: ro0
                @Override // defpackage.t80
                public final Object a(gz2 gz2Var) {
                    return d.c(gz2Var);
                }
            });
        }
        if (y.b().e(context)) {
            j0.e(context, f, intent);
        } else {
            f.d(intent);
        }
        return pz2.e(-1);
    }

    private static o0 f(Context context, String str) {
        o0 o0Var;
        synchronized (c) {
            try {
                if (d == null) {
                    d = new o0(context, str);
                }
                o0Var = d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return o0Var;
    }

    public gz2 g(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        return h(this.a, intent);
    }

    public gz2 h(final Context context, final Intent intent) {
        boolean z = q22.e() && context.getApplicationInfo().targetSdkVersion >= 26;
        final boolean z2 = (intent.getFlags() & 268435456) != 0;
        return (!z || z2) ? pz2.c(this.b, new Callable() { // from class: oo0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Integer valueOf;
                valueOf = Integer.valueOf(y.b().g(context, intent));
                return valueOf;
            }
        }).g(this.b, new t80() { // from class: po0
            @Override // defpackage.t80
            public final Object a(gz2 gz2Var) {
                return d.a(context, intent, z2, gz2Var);
            }
        }) : e(context, intent, z2);
    }
}
