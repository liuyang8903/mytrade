package com.google.firebase.messaging;

import android.util.Log;
import defpackage.bn2;
import defpackage.c8;
import defpackage.o70;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class w {
    private final Executor a;
    private final Map b = new c8();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    interface a {
        bn2 start();
    }

    w(Executor executor) {
        this.a = executor;
    }

    public static /* synthetic */ bn2 a(w wVar, String str, bn2 bn2Var) {
        synchronized (wVar) {
            wVar.b.remove(str);
        }
        return bn2Var;
    }

    synchronized bn2 b(final String str, a aVar) {
        bn2 bn2Var = (bn2) this.b.get(str);
        if (bn2Var != null) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Joining ongoing request for: " + str);
            }
            return bn2Var;
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Making new request for: " + str);
        }
        bn2 g = aVar.start().g(this.a, new o70() { // from class: com.google.firebase.messaging.v
            @Override // defpackage.o70
            public final Object a(bn2 bn2Var2) {
                return w.a(w.this, str, bn2Var2);
            }
        });
        this.b.put(str, g);
        return g;
    }
}
