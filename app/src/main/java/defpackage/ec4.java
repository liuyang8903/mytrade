package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class ec4 implements ServiceConnection {
    vc4 c;
    final /* synthetic */ qd4 f;
    int a = 0;
    final Messenger b = new Messenger(new j04(Looper.getMainLooper(), new Handler.Callback() { // from class: g94
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i = message.arg1;
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Received response to request: " + i);
            }
            ec4 ec4Var = ec4.this;
            synchronized (ec4Var) {
                try {
                    bd4 bd4Var = (bd4) ec4Var.e.get(i);
                    if (bd4Var == null) {
                        Log.w("MessengerIpcClient", "Received response for unknown request: " + i);
                        return true;
                    }
                    ec4Var.e.remove(i);
                    ec4Var.f();
                    Bundle data = message.getData();
                    if (data.getBoolean("unsupported", false)) {
                        bd4Var.c(new hd4(4, "Not supported by GmsCore", null));
                        return true;
                    }
                    bd4Var.a(data);
                    return true;
                } finally {
                }
            }
        }
    }));
    final Queue d = new ArrayDeque();
    final SparseArray e = new SparseArray();

    /* synthetic */ ec4(qd4 qd4Var, bb4 bb4Var) {
        this.f = qd4Var;
    }

    final synchronized void a(int i, String str) {
        b(i, str, null);
    }

    final synchronized void b(int i, String str, Throwable th) {
        Context context;
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Disconnected: ".concat(String.valueOf(str)));
            }
            int i2 = this.a;
            if (i2 == 0) {
                throw new IllegalStateException();
            }
            if (i2 != 1 && i2 != 2) {
                if (i2 != 3) {
                    return;
                }
                this.a = 4;
                return;
            }
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Unbinding service");
            }
            this.a = 4;
            qd4 qd4Var = this.f;
            k60 b = k60.b();
            context = qd4Var.a;
            b.c(context, this);
            hd4 hd4Var = new hd4(i, str, th);
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((bd4) it.next()).c(hd4Var);
            }
            this.d.clear();
            for (int i3 = 0; i3 < this.e.size(); i3++) {
                ((bd4) this.e.valueAt(i3)).c(hd4Var);
            }
            this.e.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    final void c() {
        ScheduledExecutorService scheduledExecutorService;
        scheduledExecutorService = this.f.b;
        scheduledExecutorService.execute(new Runnable() { // from class: a64
            @Override // java.lang.Runnable
            public final void run() {
                final bd4 bd4Var;
                ScheduledExecutorService scheduledExecutorService2;
                Context context;
                while (true) {
                    final ec4 ec4Var = ec4.this;
                    synchronized (ec4Var) {
                        try {
                            if (ec4Var.a != 2) {
                                return;
                            }
                            if (ec4Var.d.isEmpty()) {
                                ec4Var.f();
                                return;
                            }
                            bd4Var = (bd4) ec4Var.d.poll();
                            ec4Var.e.put(bd4Var.a, bd4Var);
                            scheduledExecutorService2 = ec4Var.f.b;
                            scheduledExecutorService2.schedule(new Runnable() { // from class: y94
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ec4.this.e(bd4Var.a);
                                }
                            }, 30L, TimeUnit.SECONDS);
                        } finally {
                        }
                    }
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(bd4Var)));
                    }
                    qd4 qd4Var = ec4Var.f;
                    Messenger messenger = ec4Var.b;
                    int i = bd4Var.c;
                    context = qd4Var.a;
                    Message obtain = Message.obtain();
                    obtain.what = i;
                    obtain.arg1 = bd4Var.a;
                    obtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", bd4Var.b());
                    bundle.putString("pkg", context.getPackageName());
                    bundle.putBundle("data", bd4Var.d);
                    obtain.setData(bundle);
                    try {
                        ec4Var.c.a(obtain);
                    } catch (RemoteException e) {
                        ec4Var.a(2, e.getMessage());
                    }
                }
            }
        });
    }

    final synchronized void d() {
        if (this.a == 1) {
            a(1, "Timed out while binding");
        }
    }

    final synchronized void e(int i) {
        bd4 bd4Var = (bd4) this.e.get(i);
        if (bd4Var != null) {
            Log.w("MessengerIpcClient", "Timing out request: " + i);
            this.e.remove(i);
            bd4Var.c(new hd4(3, "Timed out waiting for response", null));
            f();
        }
    }

    final synchronized void f() {
        Context context;
        try {
            if (this.a == 2 && this.d.isEmpty() && this.e.size() == 0) {
                if (Log.isLoggable("MessengerIpcClient", 2)) {
                    Log.v("MessengerIpcClient", "Finished handling requests, unbinding");
                }
                this.a = 3;
                qd4 qd4Var = this.f;
                k60 b = k60.b();
                context = qd4Var.a;
                b.c(context, this);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    final synchronized boolean g(bd4 bd4Var) {
        Context context;
        ScheduledExecutorService scheduledExecutorService;
        int i = this.a;
        if (i != 0) {
            if (i == 1) {
                this.d.add(bd4Var);
                return true;
            }
            if (i != 2) {
                return false;
            }
            this.d.add(bd4Var);
            c();
            return true;
        }
        this.d.add(bd4Var);
        x42.p(this.a == 0);
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Starting bind to GmsCore");
        }
        this.a = 1;
        Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
        intent.setPackage("com.google.android.gms");
        try {
            k60 b = k60.b();
            context = this.f.a;
            if (b.a(context, intent, this, 1)) {
                scheduledExecutorService = this.f.b;
                scheduledExecutorService.schedule(new Runnable() { // from class: b74
                    @Override // java.lang.Runnable
                    public final void run() {
                        ec4.this.d();
                    }
                }, 30L, TimeUnit.SECONDS);
            } else {
                a(0, "Unable to bind to service");
            }
        } catch (SecurityException e) {
            b(0, "Unable to bind to service", e);
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        ScheduledExecutorService scheduledExecutorService;
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        scheduledExecutorService = this.f.b;
        scheduledExecutorService.execute(new Runnable() { // from class: s44
            @Override // java.lang.Runnable
            public final void run() {
                ec4 ec4Var = ec4.this;
                IBinder iBinder2 = iBinder;
                synchronized (ec4Var) {
                    if (iBinder2 == null) {
                        ec4Var.a(0, "Null service connection");
                        return;
                    }
                    try {
                        ec4Var.c = new vc4(iBinder2);
                        ec4Var.a = 2;
                        ec4Var.c();
                    } catch (RemoteException e) {
                        ec4Var.a(0, e.getMessage());
                    }
                }
            }
        });
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        ScheduledExecutorService scheduledExecutorService;
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        scheduledExecutorService = this.f.b;
        scheduledExecutorService.execute(new Runnable() { // from class: d84
            @Override // java.lang.Runnable
            public final void run() {
                ec4.this.a(2, "Service disconnected");
            }
        });
    }
}
