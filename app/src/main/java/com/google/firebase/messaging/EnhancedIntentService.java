package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;
import com.google.firebase.messaging.EnhancedIntentService;
import com.google.firebase.messaging.l0;
import defpackage.bn2;
import defpackage.dn2;
import defpackage.iq1;
import defpackage.mn2;
import defpackage.rx1;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
@SuppressLint({"UnwrappedWakefulBroadcastReceiver"})
/* loaded from: classes.dex */
public abstract class EnhancedIntentService extends Service {
    private Binder n;
    private int p;
    final ExecutorService m = e.d();
    private final Object o = new Object();
    private int q = 0;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements l0.a {
        a() {
        }

        @Override // com.google.firebase.messaging.l0.a
        public bn2 a(Intent intent) {
            return EnhancedIntentService.this.i(intent);
        }
    }

    public static /* synthetic */ void a(EnhancedIntentService enhancedIntentService, Intent intent, dn2 dn2Var) {
        enhancedIntentService.getClass();
        try {
            enhancedIntentService.g(intent);
        } finally {
            dn2Var.c(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(Intent intent) {
        if (intent != null) {
            j0.c(intent);
        }
        synchronized (this.o) {
            try {
                int i = this.q - 1;
                this.q = i;
                if (i == 0) {
                    j(this.p);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public bn2 i(final Intent intent) {
        if (h(intent)) {
            return mn2.e(null);
        }
        final dn2 dn2Var = new dn2();
        this.m.execute(new Runnable() { // from class: ki0
            @Override // java.lang.Runnable
            public final void run() {
                EnhancedIntentService.a(EnhancedIntentService.this, intent, dn2Var);
            }
        });
        return dn2Var.a();
    }

    public abstract void g(Intent intent);

    public boolean h(Intent intent) {
        return false;
    }

    boolean j(int i) {
        return stopSelfResult(i);
    }

    @Override // android.app.Service
    public final synchronized IBinder onBind(Intent intent) {
        try {
            if (Log.isLoggable("EnhancedIntentService", 3)) {
                Log.d("EnhancedIntentService", "Service received bind request");
            }
            if (this.n == null) {
                this.n = new l0(new a());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.n;
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.m.shutdown();
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(final Intent intent, int i, int i2) {
        synchronized (this.o) {
            this.p = i2;
            this.q++;
        }
        Intent f = f(intent);
        if (f == null) {
            d(intent);
            return 2;
        }
        bn2 i3 = i(f);
        if (i3.l()) {
            d(intent);
            return 2;
        }
        i3.c(new rx1(), new iq1() { // from class: ji0
            @Override // defpackage.iq1
            public final void a(bn2 bn2Var) {
                EnhancedIntentService.this.d(intent);
            }
        });
        return 3;
    }

    protected Intent f(Intent intent) {
        return intent;
    }
}
