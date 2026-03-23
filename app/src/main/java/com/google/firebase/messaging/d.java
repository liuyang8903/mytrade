package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import android.util.Log;
import com.google.firebase.messaging.d;
import com.google.firebase.messaging.y;
import defpackage.bn2;
import defpackage.lu1;
import defpackage.mn2;
import defpackage.o70;
import defpackage.rx1;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class d {
    private static final Object c = new Object();
    private static o0 d;
    private final Context a;
    private final Executor b = new rx1();

    public d(Context context) {
        this.a = context;
    }

    public static /* synthetic */ bn2 a(Context context, Intent intent, boolean z, bn2 bn2Var) {
        return (lu1.e() && ((Integer) bn2Var.i()).intValue() == 402) ? e(context, intent, z).f(new rx1(), new o70() { // from class: wl0
            @Override // defpackage.o70
            public final Object a(bn2 bn2Var2) {
                return d.d(bn2Var2);
            }
        }) : bn2Var;
    }

    public static /* synthetic */ Integer c(bn2 bn2Var) {
        return -1;
    }

    public static /* synthetic */ Integer d(bn2 bn2Var) {
        return 403;
    }

    private static bn2 e(Context context, Intent intent, boolean z) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        o0 f = f(context, "com.google.firebase.MESSAGING_EVENT");
        if (!z) {
            return f.d(intent).f(new rx1(), new o70() { // from class: xl0
                @Override // defpackage.o70
                public final Object a(bn2 bn2Var) {
                    return d.c(bn2Var);
                }
            });
        }
        if (y.b().e(context)) {
            j0.e(context, f, intent);
        } else {
            f.d(intent);
        }
        return mn2.e(-1);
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

    public bn2 g(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        return h(this.a, intent);
    }

    public bn2 h(final Context context, final Intent intent) {
        boolean z = lu1.e() && context.getApplicationInfo().targetSdkVersion >= 26;
        final boolean z2 = (intent.getFlags() & 268435456) != 0;
        return (!z || z2) ? mn2.c(this.b, new Callable() { // from class: ul0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Integer valueOf;
                valueOf = Integer.valueOf(y.b().g(context, intent));
                return valueOf;
            }
        }).g(this.b, new o70() { // from class: vl0
            @Override // defpackage.o70
            public final Object a(bn2 bn2Var) {
                return d.a(context, intent, z2, bn2Var);
            }
        }) : e(context, intent, z2);
    }
}
