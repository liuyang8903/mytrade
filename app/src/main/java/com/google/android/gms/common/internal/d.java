package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import com.google.android.gms.common.ConnectionResult;
import defpackage.uu3;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class d {
    private static final Object a = new Object();
    private static int b = 9;
    private static a0 c = null;
    static HandlerThread d = null;
    private static Executor e = null;
    private static boolean f = false;

    public static d a(Context context) {
        synchronized (a) {
            try {
                if (c == null) {
                    c = new a0(context.getApplicationContext(), f ? b().getLooper() : context.getMainLooper(), e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c;
    }

    public static HandlerThread b() {
        synchronized (a) {
            try {
                HandlerThread handlerThread = d;
                if (handlerThread != null) {
                    return handlerThread;
                }
                HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", b);
                d = handlerThread2;
                handlerThread2.start();
                return d;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected abstract ConnectionResult c(uu3 uu3Var, ServiceConnection serviceConnection, String str, Executor executor);

    protected abstract void d(uu3 uu3Var, ServiceConnection serviceConnection, String str);

    public final void e(String str, String str2, int i, ServiceConnection serviceConnection, String str3, boolean z) {
        d(new uu3(str, str2, 4225, z), serviceConnection, str3);
    }
}
