package com.google.firebase.messaging;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import com.google.firebase.messaging.o0;
import defpackage.bn2;
import defpackage.iq1;
import defpackage.rx1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class l0 extends Binder {
    private final a e;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    interface a {
        bn2 a(Intent intent);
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
        this.e.a(aVar.a).c(new rx1(), new iq1() { // from class: com.google.firebase.messaging.k0
            @Override // defpackage.iq1
            public final void a(bn2 bn2Var) {
                o0.a.this.d();
            }
        });
    }
}
