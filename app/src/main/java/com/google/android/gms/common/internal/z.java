package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import defpackage.wc4;
import defpackage.x42;
import defpackage.xa4;
import java.util.HashMap;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class z implements Handler.Callback {
    final /* synthetic */ a0 a;

    /* synthetic */ z(a0 a0Var, wc4 wc4Var) {
        this.a = a0Var;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        HashMap hashMap;
        HashMap hashMap2;
        HashMap hashMap3;
        HashMap hashMap4;
        HashMap hashMap5;
        int i = message.what;
        if (i == 0) {
            hashMap = this.a.g;
            synchronized (hashMap) {
                try {
                    xa4 xa4Var = (xa4) message.obj;
                    hashMap2 = this.a.g;
                    y yVar = (y) hashMap2.get(xa4Var);
                    if (yVar != null && yVar.i()) {
                        if (yVar.j()) {
                            yVar.g("GmsClientSupervisor");
                        }
                        hashMap3 = this.a.g;
                        hashMap3.remove(xa4Var);
                    }
                } finally {
                }
            }
            return true;
        }
        if (i != 1) {
            return false;
        }
        hashMap4 = this.a.g;
        synchronized (hashMap4) {
            try {
                xa4 xa4Var2 = (xa4) message.obj;
                hashMap5 = this.a.g;
                y yVar2 = (y) hashMap5.get(xa4Var2);
                if (yVar2 != null && yVar2.a() == 3) {
                    Log.e("GmsClientSupervisor", "Timeout waiting for ServiceConnection callback " + String.valueOf(xa4Var2), new Exception());
                    ComponentName b = yVar2.b();
                    if (b == null) {
                        b = xa4Var2.a();
                    }
                    if (b == null) {
                        String c = xa4Var2.c();
                        x42.l(c);
                        b = new ComponentName(c, "unknown");
                    }
                    yVar2.onServiceDisconnected(b);
                }
            } finally {
            }
        }
        return true;
    }
}
