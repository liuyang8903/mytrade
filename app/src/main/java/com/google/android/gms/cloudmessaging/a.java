package com.google.android.gms.cloudmessaging;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.cloudmessaging.CloudMessage;
import defpackage.bn2;
import defpackage.dn2;
import defpackage.hb3;
import defpackage.iq1;
import defpackage.mn2;
import defpackage.nx3;
import defpackage.o70;
import defpackage.qx3;
import defpackage.sg3;
import defpackage.tj2;
import defpackage.uf2;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class a {
    private static int h;
    private static PendingIntent i;
    private static final Executor j = new Executor() { // from class: vx3
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            runnable.run();
        }
    };
    private static final Pattern k = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)");
    private final Context b;
    private final qx3 c;
    private final ScheduledExecutorService d;
    private Messenger f;
    private zzd g;
    private final uf2 a = new uf2();
    private final Messenger e = new Messenger(new c(this, Looper.getMainLooper()));

    public a(Context context) {
        this.b = context;
        this.c = new qx3(context);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.d = scheduledThreadPoolExecutor;
    }

    static /* synthetic */ bn2 e(Bundle bundle) {
        return m(bundle) ? mn2.e(null) : mn2.e(bundle);
    }

    static /* bridge */ /* synthetic */ void g(a aVar, Message message) {
        if (message != null) {
            Object obj = message.obj;
            if (obj instanceof Intent) {
                Intent intent = (Intent) obj;
                intent.setExtrasClassLoader(new sg3());
                if (intent.hasExtra("google.messenger")) {
                    Parcelable parcelableExtra = intent.getParcelableExtra("google.messenger");
                    if (parcelableExtra instanceof zzd) {
                        aVar.g = (zzd) parcelableExtra;
                    }
                    if (parcelableExtra instanceof Messenger) {
                        aVar.f = (Messenger) parcelableExtra;
                    }
                }
                Intent intent2 = (Intent) message.obj;
                String action = intent2.getAction();
                if (!Objects.equals(action, "com.google.android.c2dm.intent.REGISTRATION")) {
                    if (Log.isLoggable("Rpc", 3)) {
                        Log.d("Rpc", "Unexpected response action: ".concat(String.valueOf(action)));
                        return;
                    }
                    return;
                }
                String stringExtra = intent2.getStringExtra("registration_id");
                if (stringExtra == null) {
                    stringExtra = intent2.getStringExtra("unregistered");
                }
                if (stringExtra != null) {
                    Matcher matcher = k.matcher(stringExtra);
                    if (!matcher.matches()) {
                        if (Log.isLoggable("Rpc", 3)) {
                            Log.d("Rpc", "Unexpected response string: ".concat(stringExtra));
                            return;
                        }
                        return;
                    }
                    String group = matcher.group(1);
                    String group2 = matcher.group(2);
                    if (group != null) {
                        Bundle extras = intent2.getExtras();
                        extras.putString("registration_id", group2);
                        aVar.l(group, extras);
                        return;
                    }
                    return;
                }
                String stringExtra2 = intent2.getStringExtra("error");
                if (stringExtra2 == null) {
                    Log.w("Rpc", "Unexpected response, no error or registration id ".concat(String.valueOf(intent2.getExtras())));
                    return;
                }
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Received InstanceID error ".concat(stringExtra2));
                }
                if (!stringExtra2.startsWith("|")) {
                    synchronized (aVar.a) {
                        for (int i2 = 0; i2 < aVar.a.size(); i2++) {
                            try {
                                aVar.l((String) aVar.a.i(i2), intent2.getExtras());
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    return;
                }
                String[] split = stringExtra2.split("\\|");
                if (split.length <= 2 || !Objects.equals(split[1], "ID")) {
                    Log.w("Rpc", "Unexpected structured response ".concat(stringExtra2));
                    return;
                }
                String str = split[2];
                String str2 = split[3];
                if (str2.startsWith(":")) {
                    str2 = str2.substring(1);
                }
                aVar.l(str, intent2.putExtra("error", str2).getExtras());
                return;
            }
        }
        Log.w("Rpc", "Dropping invalid message");
    }

    private final bn2 i(Bundle bundle) {
        final String j2 = j();
        final dn2 dn2Var = new dn2();
        synchronized (this.a) {
            this.a.put(j2, dn2Var);
        }
        Intent intent = new Intent();
        intent.setPackage("com.google.android.gms");
        if (this.c.b() == 2) {
            intent.setAction("com.google.iid.TOKEN_REQUEST");
        } else {
            intent.setAction("com.google.android.c2dm.intent.REGISTER");
        }
        intent.putExtras(bundle);
        k(this.b, intent);
        intent.putExtra("kid", "|ID|" + j2 + "|");
        if (Log.isLoggable("Rpc", 3)) {
            Log.d("Rpc", "Sending ".concat(String.valueOf(intent.getExtras())));
        }
        intent.putExtra("google.messenger", this.e);
        if (this.f != null || this.g != null) {
            Message obtain = Message.obtain();
            obtain.obj = intent;
            try {
                Messenger messenger = this.f;
                if (messenger != null) {
                    messenger.send(obtain);
                } else {
                    this.g.b(obtain);
                }
            } catch (RemoteException unused) {
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Messenger failed, fallback to startService");
                }
            }
            final ScheduledFuture<?> schedule = this.d.schedule(new Runnable() { // from class: vb3
                @Override // java.lang.Runnable
                public final void run() {
                    if (dn2.this.d(new IOException("TIMEOUT"))) {
                        Log.w("Rpc", "No response");
                    }
                }
            }, 30L, TimeUnit.SECONDS);
            dn2Var.a().c(j, new iq1() { // from class: com.google.android.gms.cloudmessaging.b
                @Override // defpackage.iq1
                public final void a(bn2 bn2Var) {
                    a.this.h(j2, schedule, bn2Var);
                }
            });
            return dn2Var.a();
        }
        if (this.c.b() == 2) {
            this.b.sendBroadcast(intent);
        } else {
            this.b.startService(intent);
        }
        final ScheduledFuture schedule2 = this.d.schedule(new Runnable() { // from class: vb3
            @Override // java.lang.Runnable
            public final void run() {
                if (dn2.this.d(new IOException("TIMEOUT"))) {
                    Log.w("Rpc", "No response");
                }
            }
        }, 30L, TimeUnit.SECONDS);
        dn2Var.a().c(j, new iq1() { // from class: com.google.android.gms.cloudmessaging.b
            @Override // defpackage.iq1
            public final void a(bn2 bn2Var) {
                a.this.h(j2, schedule2, bn2Var);
            }
        });
        return dn2Var.a();
    }

    private static synchronized String j() {
        String num;
        synchronized (a.class) {
            int i2 = h;
            h = i2 + 1;
            num = Integer.toString(i2);
        }
        return num;
    }

    private static synchronized void k(Context context, Intent intent) {
        synchronized (a.class) {
            try {
                if (i == null) {
                    Intent intent2 = new Intent();
                    intent2.setPackage("com.google.example.invalidpackage");
                    i = PendingIntent.getBroadcast(context, 0, intent2, hb3.a);
                }
                intent.putExtra("app", i);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void l(String str, Bundle bundle) {
        synchronized (this.a) {
            try {
                dn2 dn2Var = (dn2) this.a.remove(str);
                if (dn2Var != null) {
                    dn2Var.c(bundle);
                    return;
                }
                Log.w("Rpc", "Missing callback for " + str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static boolean m(Bundle bundle) {
        return bundle != null && bundle.containsKey("google.messenger");
    }

    public bn2 a() {
        return this.c.a() >= 241100000 ? nx3.b(this.b).d(5, Bundle.EMPTY).f(j, new o70() { // from class: pb3
            @Override // defpackage.o70
            public final Object a(bn2 bn2Var) {
                Intent intent = (Intent) ((Bundle) bn2Var.i()).getParcelable("notification_data");
                if (intent != null) {
                    return new CloudMessage(intent);
                }
                return null;
            }
        }) : mn2.d(new IOException("SERVICE_NOT_AVAILABLE"));
    }

    public bn2 b(CloudMessage cloudMessage) {
        if (this.c.a() < 233700000) {
            return mn2.d(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        Bundle bundle = new Bundle();
        bundle.putString("google.message_id", cloudMessage.d0());
        Integer g0 = cloudMessage.g0();
        if (g0 != null) {
            bundle.putInt("google.product_id", g0.intValue());
        }
        return nx3.b(this.b).c(3, bundle);
    }

    public bn2 c(final Bundle bundle) {
        return this.c.a() < 12000000 ? this.c.b() != 0 ? i(bundle).g(j, new o70() { // from class: com.google.android.gms.cloudmessaging.h
            @Override // defpackage.o70
            public final Object a(bn2 bn2Var) {
                return a.this.f(bundle, bn2Var);
            }
        }) : mn2.d(new IOException("MISSING_INSTANCEID_SERVICE")) : nx3.b(this.b).d(1, bundle).f(j, new o70() { // from class: mb3
            @Override // defpackage.o70
            public final Object a(bn2 bn2Var) {
                if (bn2Var.m()) {
                    return (Bundle) bn2Var.i();
                }
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Error making request: ".concat(String.valueOf(bn2Var.h())));
                }
                throw new IOException("SERVICE_NOT_AVAILABLE", bn2Var.h());
            }
        });
    }

    public bn2 d(boolean z) {
        if (this.c.a() < 241100000) {
            return mn2.d(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("proxy_retention", z);
        return nx3.b(this.b).c(4, bundle);
    }

    final /* synthetic */ bn2 f(Bundle bundle, bn2 bn2Var) {
        return (bn2Var.m() && m((Bundle) bn2Var.i())) ? i(bundle).n(j, new tj2() { // from class: com.google.android.gms.cloudmessaging.g
            @Override // defpackage.tj2
            public final bn2 a(Object obj) {
                return a.e((Bundle) obj);
            }
        }) : bn2Var;
    }

    final /* synthetic */ void h(String str, ScheduledFuture scheduledFuture, bn2 bn2Var) {
        synchronized (this.a) {
            this.a.remove(str);
        }
        scheduledFuture.cancel(false);
    }
}
