package com.google.firebase.messaging;

import android.util.Log;
import defpackage.gz2;
import defpackage.t80;
import defpackage.z7;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class w {
    private final Executor a;
    private final Map b = new z7();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    interface a {
        gz2 start();
    }

    w(Executor executor) {
        this.a = executor;
    }

    public static /* synthetic */ gz2 a(w wVar, String str, gz2 gz2Var) {
        synchronized (wVar) {
            wVar.b.remove(str);
        }
        return gz2Var;
    }

    synchronized gz2 b(final String str, a aVar) {
        gz2 gz2Var = (gz2) this.b.get(str);
        if (gz2Var != null) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Joining ongoing request for: " + str);
            }
            return gz2Var;
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Making new request for: " + str);
        }
        gz2 g = aVar.start().g(this.a, new t80() { // from class: com.google.firebase.messaging.v
            @Override // defpackage.t80
            public final Object a(gz2 gz2Var2) {
                return w.a(w.this, str, gz2Var2);
            }
        });
        this.b.put(str, g);
        return g;
    }
}
