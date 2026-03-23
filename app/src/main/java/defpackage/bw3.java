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

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class bw3 implements ServiceConnection {
    sw3 c;
    final /* synthetic */ nx3 f;
    int a = 0;
    final Messenger b = new Messenger(new fk3(Looper.getMainLooper(), new Handler.Callback() { // from class: dt3
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i = message.arg1;
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Received response to request: " + i);
            }
            bw3 bw3Var = bw3.this;
            synchronized (bw3Var) {
                try {
                    yw3 yw3Var = (yw3) bw3Var.e.get(i);
                    if (yw3Var == null) {
                        Log.w("MessengerIpcClient", "Received response for unknown request: " + i);
                        return true;
                    }
                    bw3Var.e.remove(i);
                    bw3Var.f();
                    Bundle data = message.getData();
                    if (data.getBoolean("unsupported", false)) {
                        yw3Var.c(new ex3(4, "Not supported by GmsCore", null));
                        return true;
                    }
                    yw3Var.a(data);
                    return true;
                } finally {
                }
            }
        }
    }));
    final Queue d = new ArrayDeque();
    final SparseArray e = new SparseArray();

    /* synthetic */ bw3(nx3 nx3Var, yu3 yu3Var) {
        this.f = nx3Var;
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
            nx3 nx3Var = this.f;
            e50 b = e50.b();
            context = nx3Var.a;
            b.c(context, this);
            ex3 ex3Var = new ex3(i, str, th);
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((yw3) it.next()).c(ex3Var);
            }
            this.d.clear();
            for (int i3 = 0; i3 < this.e.size(); i3++) {
                ((yw3) this.e.valueAt(i3)).c(ex3Var);
            }
            this.e.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    final void c() {
        ScheduledExecutorService scheduledExecutorService;
        scheduledExecutorService = this.f.b;
        scheduledExecutorService.execute(new Runnable() { // from class: xp3
            @Override // java.lang.Runnable
            public final void run() {
                final yw3 yw3Var;
                ScheduledExecutorService scheduledExecutorService2;
                Context context;
                while (true) {
                    final bw3 bw3Var = bw3.this;
                    synchronized (bw3Var) {
                        try {
                            if (bw3Var.a != 2) {
                                return;
                            }
                            if (bw3Var.d.isEmpty()) {
                                bw3Var.f();
                                return;
                            }
                            yw3Var = (yw3) bw3Var.d.poll();
                            bw3Var.e.put(yw3Var.a, yw3Var);
                            scheduledExecutorService2 = bw3Var.f.b;
                            scheduledExecutorService2.schedule(new Runnable() { // from class: vt3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    bw3.this.e(yw3Var.a);
                                }
                            }, 30L, TimeUnit.SECONDS);
                        } finally {
                        }
                    }
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(yw3Var)));
                    }
                    nx3 nx3Var = bw3Var.f;
                    Messenger messenger = bw3Var.b;
                    int i = yw3Var.c;
                    context = nx3Var.a;
                    Message obtain = Message.obtain();
                    obtain.what = i;
                    obtain.arg1 = yw3Var.a;
                    obtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", yw3Var.b());
                    bundle.putString("pkg", context.getPackageName());
                    bundle.putBundle("data", yw3Var.d);
                    obtain.setData(bundle);
                    try {
                        bw3Var.c.a(obtain);
                    } catch (RemoteException e) {
                        bw3Var.a(2, e.getMessage());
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
        yw3 yw3Var = (yw3) this.e.get(i);
        if (yw3Var != null) {
            Log.w("MessengerIpcClient", "Timing out request: " + i);
            this.e.remove(i);
            yw3Var.c(new ex3(3, "Timed out waiting for response", null));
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
                nx3 nx3Var = this.f;
                e50 b = e50.b();
                context = nx3Var.a;
                b.c(context, this);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    final synchronized boolean g(yw3 yw3Var) {
        Context context;
        ScheduledExecutorService scheduledExecutorService;
        int i = this.a;
        if (i != 0) {
            if (i == 1) {
                this.d.add(yw3Var);
                return true;
            }
            if (i != 2) {
                return false;
            }
            this.d.add(yw3Var);
            c();
            return true;
        }
        this.d.add(yw3Var);
        kw1.p(this.a == 0);
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Starting bind to GmsCore");
        }
        this.a = 1;
        Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
        intent.setPackage("com.google.android.gms");
        try {
            e50 b = e50.b();
            context = this.f.a;
            if (b.a(context, intent, this, 1)) {
                scheduledExecutorService = this.f.b;
                scheduledExecutorService.schedule(new Runnable() { // from class: yq3
                    @Override // java.lang.Runnable
                    public final void run() {
                        bw3.this.d();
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
        scheduledExecutorService.execute(new Runnable() { // from class: po3
            @Override // java.lang.Runnable
            public final void run() {
                bw3 bw3Var = bw3.this;
                IBinder iBinder2 = iBinder;
                synchronized (bw3Var) {
                    if (iBinder2 == null) {
                        bw3Var.a(0, "Null service connection");
                        return;
                    }
                    try {
                        bw3Var.c = new sw3(iBinder2);
                        bw3Var.a = 2;
                        bw3Var.c();
                    } catch (RemoteException e) {
                        bw3Var.a(0, e.getMessage());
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
        scheduledExecutorService.execute(new Runnable() { // from class: as3
            @Override // java.lang.Runnable
            public final void run() {
                bw3.this.a(2, "Service disconnected");
            }
        });
    }
}
