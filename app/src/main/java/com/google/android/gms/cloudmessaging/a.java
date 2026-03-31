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
import defpackage.br2;
import defpackage.gz2;
import defpackage.iz2;
import defpackage.jy1;
import defpackage.lr3;
import defpackage.pz2;
import defpackage.qd4;
import defpackage.sv2;
import defpackage.t80;
import defpackage.td4;
import defpackage.ww3;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class a {
    private static int h;
    private static PendingIntent i;
    private static final Executor j = new Executor() { // from class: yd4
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            runnable.run();
        }
    };
    private static final Pattern k = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)");
    private final Context b;
    private final td4 c;
    private final ScheduledExecutorService d;
    private Messenger f;
    private zzd g;
    private final br2 a = new br2();
    private final Messenger e = new Messenger(new c(this, Looper.getMainLooper()));

    public a(Context context) {
        this.b = context;
        this.c = new td4(context);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.d = scheduledThreadPoolExecutor;
    }

    static /* synthetic */ gz2 e(Bundle bundle) {
        return m(bundle) ? pz2.e(null) : pz2.e(bundle);
    }

    static /* bridge */ /* synthetic */ void g(a aVar, Message message) {
        if (message != null) {
            Object obj = message.obj;
            if (obj instanceof Intent) {
                Intent intent = (Intent) obj;
                intent.setExtrasClassLoader(new ww3());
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

    private final gz2 i(Bundle bundle) {
        final String j2 = j();
        final iz2 iz2Var = new iz2();
        synchronized (this.a) {
            this.a.put(j2, iz2Var);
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
            final ScheduledFuture<?> schedule = this.d.schedule(new Runnable() { // from class: zr3
                @Override // java.lang.Runnable
                public final void run() {
                    if (iz2.this.d(new IOException("TIMEOUT"))) {
                        Log.w("Rpc", "No response");
                    }
                }
            }, 30L, TimeUnit.SECONDS);
            iz2Var.a().c(j, new jy1() { // from class: com.google.android.gms.cloudmessaging.b
                @Override // defpackage.jy1
                public final void a(gz2 gz2Var) {
                    a.this.h(j2, schedule, gz2Var);
                }
            });
            return iz2Var.a();
        }
        if (this.c.b() == 2) {
            this.b.sendBroadcast(intent);
        } else {
            this.b.startService(intent);
        }
        final ScheduledFuture schedule2 = this.d.schedule(new Runnable() { // from class: zr3
            @Override // java.lang.Runnable
            public final void run() {
                if (iz2.this.d(new IOException("TIMEOUT"))) {
                    Log.w("Rpc", "No response");
                }
            }
        }, 30L, TimeUnit.SECONDS);
        iz2Var.a().c(j, new jy1() { // from class: com.google.android.gms.cloudmessaging.b
            @Override // defpackage.jy1
            public final void a(gz2 gz2Var) {
                a.this.h(j2, schedule2, gz2Var);
            }
        });
        return iz2Var.a();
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
                    i = PendingIntent.getBroadcast(context, 0, intent2, lr3.a);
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
                iz2 iz2Var = (iz2) this.a.remove(str);
                if (iz2Var != null) {
                    iz2Var.c(bundle);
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

    public gz2 a() {
        return this.c.a() >= 241100000 ? qd4.b(this.b).d(5, Bundle.EMPTY).f(j, new t80() { // from class: tr3
            @Override // defpackage.t80
            public final Object a(gz2 gz2Var) {
                Intent intent = (Intent) ((Bundle) gz2Var.i()).getParcelable("notification_data");
                if (intent != null) {
                    return new CloudMessage(intent);
                }
                return null;
            }
        }) : pz2.d(new IOException("SERVICE_NOT_AVAILABLE"));
    }

    public gz2 b(CloudMessage cloudMessage) {
        if (this.c.a() < 233700000) {
            return pz2.d(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        Bundle bundle = new Bundle();
        bundle.putString("google.message_id", cloudMessage.n0());
        Integer o0 = cloudMessage.o0();
        if (o0 != null) {
            bundle.putInt("google.product_id", o0.intValue());
        }
        return qd4.b(this.b).c(3, bundle);
    }

    public gz2 c(final Bundle bundle) {
        return this.c.a() < 12000000 ? this.c.b() != 0 ? i(bundle).g(j, new t80() { // from class: com.google.android.gms.cloudmessaging.h
            @Override // defpackage.t80
            public final Object a(gz2 gz2Var) {
                return a.this.f(bundle, gz2Var);
            }
        }) : pz2.d(new IOException("MISSING_INSTANCEID_SERVICE")) : qd4.b(this.b).d(1, bundle).f(j, new t80() { // from class: qr3
            @Override // defpackage.t80
            public final Object a(gz2 gz2Var) {
                if (gz2Var.m()) {
                    return (Bundle) gz2Var.i();
                }
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Error making request: ".concat(String.valueOf(gz2Var.h())));
                }
                throw new IOException("SERVICE_NOT_AVAILABLE", gz2Var.h());
            }
        });
    }

    public gz2 d(boolean z) {
        if (this.c.a() < 241100000) {
            return pz2.d(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("proxy_retention", z);
        return qd4.b(this.b).c(4, bundle);
    }

    final /* synthetic */ gz2 f(Bundle bundle, gz2 gz2Var) {
        return (gz2Var.m() && m((Bundle) gz2Var.i())) ? i(bundle).n(j, new sv2() { // from class: com.google.android.gms.cloudmessaging.g
            @Override // defpackage.sv2
            public final gz2 a(Object obj) {
                return a.e((Bundle) obj);
            }
        }) : gz2Var;
    }

    final /* synthetic */ void h(String str, ScheduledFuture scheduledFuture, gz2 gz2Var) {
        synchronized (this.a) {
            this.a.remove(str);
        }
        scheduledFuture.cancel(false);
    }
}
