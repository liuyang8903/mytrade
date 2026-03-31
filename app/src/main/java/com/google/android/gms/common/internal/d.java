package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import com.google.android.gms.common.ConnectionResult;
import defpackage.xa4;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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

    protected abstract ConnectionResult c(xa4 xa4Var, ServiceConnection serviceConnection, String str, Executor executor);

    protected abstract void d(xa4 xa4Var, ServiceConnection serviceConnection, String str);

    public final void e(String str, String str2, int i, ServiceConnection serviceConnection, String str3, boolean z) {
        d(new xa4(str, str2, 4225, z), serviceConnection, str3);
    }
}
