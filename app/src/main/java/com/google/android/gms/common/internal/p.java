package com.google.android.gms.common.internal;

import android.app.PendingIntent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.b;
import defpackage.g34;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class p extends g34 {
    final /* synthetic */ b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(b bVar, Looper looper) {
        super(looper);
        this.b = bVar;
    }

    private static final void a(Message message) {
        q qVar = (q) message.obj;
        qVar.b();
        qVar.e();
    }

    private static final boolean b(Message message) {
        int i = message.what;
        return i == 2 || i == 1 || i == 7;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        b.a aVar;
        b.a aVar2;
        ConnectionResult connectionResult;
        ConnectionResult connectionResult2;
        boolean z;
        if (this.b.C.get() != message.arg1) {
            if (b(message)) {
                a(message);
                return;
            }
            return;
        }
        int i = message.what;
        if ((i == 1 || i == 7 || ((i == 4 && !this.b.s()) || message.what == 5)) && !this.b.e()) {
            a(message);
            return;
        }
        int i2 = message.what;
        if (i2 == 4) {
            this.b.z = new ConnectionResult(message.arg2);
            if (b.g0(this.b)) {
                b bVar = this.b;
                z = bVar.A;
                if (!z) {
                    bVar.h0(3, null);
                    return;
                }
            }
            b bVar2 = this.b;
            connectionResult2 = bVar2.z;
            ConnectionResult connectionResult3 = connectionResult2 != null ? bVar2.z : new ConnectionResult(8);
            this.b.p.a(connectionResult3);
            this.b.K(connectionResult3);
            return;
        }
        if (i2 == 5) {
            b bVar3 = this.b;
            connectionResult = bVar3.z;
            ConnectionResult connectionResult4 = connectionResult != null ? bVar3.z : new ConnectionResult(8);
            this.b.p.a(connectionResult4);
            this.b.K(connectionResult4);
            return;
        }
        if (i2 == 3) {
            Object obj = message.obj;
            ConnectionResult connectionResult5 = new ConnectionResult(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null);
            this.b.p.a(connectionResult5);
            this.b.K(connectionResult5);
            return;
        }
        if (i2 == 6) {
            this.b.h0(5, null);
            b bVar4 = this.b;
            aVar = bVar4.u;
            if (aVar != null) {
                aVar2 = bVar4.u;
                aVar2.e(message.arg2);
            }
            this.b.L(message.arg2);
            b.f0(this.b, 5, 1, null);
            return;
        }
        if (i2 == 2 && !this.b.i()) {
            a(message);
            return;
        }
        if (b(message)) {
            ((q) message.obj).c();
            return;
        }
        Log.wtf("GmsClient", "Don't know how to handle message: " + message.what, new Exception());
    }
}
