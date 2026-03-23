package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class gj3 {
    private static volatile gj3 j;
    private final String a;
    protected final q00 b;
    protected final ExecutorService c;
    private final k7 d;
    private final List e;
    private int f;
    private boolean g;
    private final String h;
    private volatile eh3 i;

    protected gj3(Context context, String str, String str2, String str3, Bundle bundle) {
        if (str == null || !k(str2, str3)) {
            this.a = "FA";
        } else {
            this.a = str;
        }
        this.b = ra0.d();
        lg3.a();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ji3(this));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.c = Executors.unconfigurableExecutorService(threadPoolExecutor);
        this.d = new k7(this);
        this.e = new ArrayList();
        try {
            if (bp3.b(context, "google_app_id", el3.a(context)) != null && !g()) {
                this.h = null;
                this.g = true;
                Log.w(this.a, "Disabling data collection. Found google_app_id in strings.xml but Google Analytics for Firebase is missing. Remove this value or add Google Analytics for Firebase to resume data collection.");
                return;
            }
        } catch (IllegalStateException unused) {
        }
        if (k(str2, str3)) {
            this.h = str2;
        } else {
            this.h = "fa";
            if (str2 == null || str3 == null) {
                if ((str3 == null) ^ (str2 == null)) {
                    Log.w(this.a, "Specified origin or custom app id is null. Both parameters will be ignored.");
                }
            } else {
                Log.v(this.a, "Deferring to Google Analytics for Firebase for event data collection. https://goo.gl/J1sWQy");
            }
        }
        j(new rh3(this, str2, str3, context, bundle));
        Application application = (Application) context.getApplicationContext();
        if (application == null) {
            Log.w(this.a, "Unable to register lifecycle notifications. Application null.");
        } else {
            application.registerActivityLifecycleCallbacks(new ej3(this));
        }
    }

    protected static final boolean g() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h(Exception exc, boolean z, boolean z2) {
        gj3 gj3Var;
        Exception exc2;
        this.g |= z;
        if (z) {
            Log.w(this.a, "Data collection startup failed. No data will be collected.", exc);
            return;
        }
        if (z2) {
            gj3Var = this;
            exc2 = exc;
            gj3Var.a(5, "Error with data collection. Data lost.", exc2, null, null);
        } else {
            gj3Var = this;
            exc2 = exc;
        }
        Log.w(gj3Var.a, "Error with data collection. Data lost.", exc2);
    }

    private final void i(String str, String str2, Bundle bundle, boolean z, boolean z2, Long l) {
        j(new li3(this, l, str, str2, bundle, z, z2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(ni3 ni3Var) {
        this.c.execute(ni3Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean k(String str, String str2) {
        return (str2 == null || str == null || g()) ? false : true;
    }

    public static gj3 q(Context context, String str, String str2, String str3, Bundle bundle) {
        kw1.l(context);
        if (j == null) {
            synchronized (gj3.class) {
                try {
                    if (j == null) {
                        j = new gj3(context, str, str2, str3, bundle);
                    }
                } finally {
                }
            }
        }
        return j;
    }

    public final void B(String str) {
        j(new sh3(this, str));
    }

    public final void C(String str, String str2, Bundle bundle) {
        j(new oh3(this, str, str2, bundle));
    }

    public final void D(String str) {
        j(new th3(this, str));
    }

    public final void E(String str, String str2, Bundle bundle) {
        i(str, str2, bundle, true, true, null);
    }

    public final void a(int i, String str, Object obj, Object obj2, Object obj3) {
        j(new ii3(this, false, 5, str, obj, null, null));
    }

    public final void b(Bundle bundle) {
        j(new nh3(this, bundle));
    }

    public final void c(Activity activity, String str, String str2) {
        j(new qh3(this, activity, str, str2));
    }

    public final void d(String str, String str2, Object obj, boolean z) {
        j(new mi3(this, str, str2, obj, z));
    }

    public final int l(String str) {
        ng3 ng3Var = new ng3();
        j(new ki3(this, str, ng3Var));
        Integer num = (Integer) ng3.V(ng3Var.g(10000L), Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    public final long m() {
        ng3 ng3Var = new ng3();
        j(new ei3(this, ng3Var));
        Long l = (Long) ng3.V(ng3Var.g(500L), Long.class);
        if (l != null) {
            return l.longValue();
        }
        long nextLong = new Random(System.nanoTime() ^ this.b.a()).nextLong();
        int i = this.f + 1;
        this.f = i;
        return nextLong + i;
    }

    public final k7 n() {
        return this.d;
    }

    protected final eh3 p(Context context, boolean z) {
        try {
            return dh3.asInterface(DynamiteModule.d(context, DynamiteModule.e, ModuleDescriptor.MODULE_ID).c("com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"));
        } catch (DynamiteModule.a e) {
            h(e, true, false);
            return null;
        }
    }

    public final String s() {
        ng3 ng3Var = new ng3();
        j(new di3(this, ng3Var));
        return ng3Var.h(50L);
    }

    public final String t() {
        ng3 ng3Var = new ng3();
        j(new gi3(this, ng3Var));
        return ng3Var.h(500L);
    }

    public final String u() {
        ng3 ng3Var = new ng3();
        j(new fi3(this, ng3Var));
        return ng3Var.h(500L);
    }

    public final String v() {
        ng3 ng3Var = new ng3();
        j(new ci3(this, ng3Var));
        return ng3Var.h(500L);
    }

    public final List w(String str, String str2) {
        ng3 ng3Var = new ng3();
        j(new ph3(this, str, str2, ng3Var));
        List list = (List) ng3.V(ng3Var.g(5000L), List.class);
        return list == null ? Collections.EMPTY_LIST : list;
    }

    public final Map x(String str, String str2, boolean z) {
        ng3 ng3Var = new ng3();
        j(new hi3(this, str, str2, z, ng3Var));
        Bundle g = ng3Var.g(5000L);
        if (g == null || g.size() == 0) {
            return Collections.EMPTY_MAP;
        }
        HashMap hashMap = new HashMap(g.size());
        for (String str3 : g.keySet()) {
            Object obj = g.get(str3);
            if ((obj instanceof Double) || (obj instanceof Long) || (obj instanceof String)) {
                hashMap.put(str3, obj);
            }
        }
        return hashMap;
    }
}
