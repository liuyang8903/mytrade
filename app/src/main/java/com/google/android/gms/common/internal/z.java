package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import defpackage.kw1;
import defpackage.tw3;
import defpackage.uu3;
import java.util.HashMap;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class z implements Handler.Callback {
    final /* synthetic */ a0 a;

    /* synthetic */ z(a0 a0Var, tw3 tw3Var) {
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
                    uu3 uu3Var = (uu3) message.obj;
                    hashMap2 = this.a.g;
                    y yVar = (y) hashMap2.get(uu3Var);
                    if (yVar != null && yVar.i()) {
                        if (yVar.j()) {
                            yVar.g("GmsClientSupervisor");
                        }
                        hashMap3 = this.a.g;
                        hashMap3.remove(uu3Var);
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
                uu3 uu3Var2 = (uu3) message.obj;
                hashMap5 = this.a.g;
                y yVar2 = (y) hashMap5.get(uu3Var2);
                if (yVar2 != null && yVar2.a() == 3) {
                    Log.e("GmsClientSupervisor", "Timeout waiting for ServiceConnection callback " + String.valueOf(uu3Var2), new Exception());
                    ComponentName b = yVar2.b();
                    if (b == null) {
                        b = uu3Var2.a();
                    }
                    if (b == null) {
                        String c = uu3Var2.c();
                        kw1.l(c);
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
