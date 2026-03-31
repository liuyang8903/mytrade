package com.google.firebase.messaging;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import com.google.firebase.messaging.o0;
import defpackage.gz2;
import defpackage.jy1;
import defpackage.v62;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class l0 extends Binder {
    private final a e;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    interface a {
        gz2 a(Intent intent);
    }

    l0(a aVar) {
        this.e = aVar;
    }

    void b(final o0.a aVar) {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "service received new intent via bind strategy");
        }
        this.e.a(aVar.a).c(new v62(), new jy1() { // from class: com.google.firebase.messaging.k0
            @Override // defpackage.jy1
            public final void a(gz2 gz2Var) {
                o0.a.this.d();
            }
        });
    }
}
