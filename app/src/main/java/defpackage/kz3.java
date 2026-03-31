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

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class kz3 {
    private static volatile kz3 j;
    private final String a;
    protected final j10 b;
    protected final ExecutorService c;
    private final h7 d;
    private final List e;
    private int f;
    private boolean g;
    private final String h;
    private volatile ix3 i;

    protected kz3(Context context, String str, String str2, String str3, Bundle bundle) {
        if (str == null || !k(str2, str3)) {
            this.a = "FA";
        } else {
            this.a = str;
        }
        this.b = pc0.d();
        pw3.a();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ny3(this));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.c = Executors.unconfigurableExecutorService(threadPoolExecutor);
        this.d = new h7(this);
        this.e = new ArrayList();
        try {
            if (e54.b(context, "google_app_id", i14.a(context)) != null && !g()) {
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
        j(new vx3(this, str2, str3, context, bundle));
        Application application = (Application) context.getApplicationContext();
        if (application == null) {
            Log.w(this.a, "Unable to register lifecycle notifications. Application null.");
        } else {
            application.registerActivityLifecycleCallbacks(new iz3(this));
        }
    }

    protected static final boolean g() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h(Exception exc, boolean z, boolean z2) {
        kz3 kz3Var;
        Exception exc2;
        this.g |= z;
        if (z) {
            Log.w(this.a, "Data collection startup failed. No data will be collected.", exc);
            return;
        }
        if (z2) {
            kz3Var = this;
            exc2 = exc;
            kz3Var.a(5, "Error with data collection. Data lost.", exc2, null, null);
        } else {
            kz3Var = this;
            exc2 = exc;
        }
        Log.w(kz3Var.a, "Error with data collection. Data lost.", exc2);
    }

    private final void i(String str, String str2, Bundle bundle, boolean z, boolean z2, Long l) {
        j(new py3(this, l, str, str2, bundle, z, z2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(ry3 ry3Var) {
        this.c.execute(ry3Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean k(String str, String str2) {
        return (str2 == null || str == null || g()) ? false : true;
    }

    public static kz3 q(Context context, String str, String str2, String str3, Bundle bundle) {
        x42.l(context);
        if (j == null) {
            synchronized (kz3.class) {
                try {
                    if (j == null) {
                        j = new kz3(context, str, str2, str3, bundle);
                    }
                } finally {
                }
            }
        }
        return j;
    }

    public final void B(String str) {
        j(new wx3(this, str));
    }

    public final void C(String str, String str2, Bundle bundle) {
        j(new sx3(this, str, str2, bundle));
    }

    public final void D(String str) {
        j(new xx3(this, str));
    }

    public final void E(String str, String str2, Bundle bundle) {
        i(str, str2, bundle, true, true, null);
    }

    public final void a(int i, String str, Object obj, Object obj2, Object obj3) {
        j(new my3(this, false, 5, str, obj, null, null));
    }

    public final void b(Bundle bundle) {
        j(new rx3(this, bundle));
    }

    public final void c(Activity activity, String str, String str2) {
        j(new ux3(this, activity, str, str2));
    }

    public final void d(String str, String str2, Object obj, boolean z) {
        j(new qy3(this, str, str2, obj, z));
    }

    public final int l(String str) {
        rw3 rw3Var = new rw3();
        j(new oy3(this, str, rw3Var));
        Integer num = (Integer) rw3.V(rw3Var.g(10000L), Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    public final long m() {
        rw3 rw3Var = new rw3();
        j(new iy3(this, rw3Var));
        Long l = (Long) rw3.V(rw3Var.g(500L), Long.class);
        if (l != null) {
            return l.longValue();
        }
        long nextLong = new Random(System.nanoTime() ^ this.b.a()).nextLong();
        int i = this.f + 1;
        this.f = i;
        return nextLong + i;
    }

    public final h7 n() {
        return this.d;
    }

    protected final ix3 p(Context context, boolean z) {
        try {
            return hx3.asInterface(DynamiteModule.d(context, DynamiteModule.e, ModuleDescriptor.MODULE_ID).c("com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"));
        } catch (DynamiteModule.a e) {
            h(e, true, false);
            return null;
        }
    }

    public final String s() {
        rw3 rw3Var = new rw3();
        j(new hy3(this, rw3Var));
        return rw3Var.h(50L);
    }

    public final String t() {
        rw3 rw3Var = new rw3();
        j(new ky3(this, rw3Var));
        return rw3Var.h(500L);
    }

    public final String u() {
        rw3 rw3Var = new rw3();
        j(new jy3(this, rw3Var));
        return rw3Var.h(500L);
    }

    public final String v() {
        rw3 rw3Var = new rw3();
        j(new gy3(this, rw3Var));
        return rw3Var.h(500L);
    }

    public final List w(String str, String str2) {
        rw3 rw3Var = new rw3();
        j(new tx3(this, str, str2, rw3Var));
        List list = (List) rw3.V(rw3Var.g(5000L), List.class);
        return list == null ? Collections.EMPTY_LIST : list;
    }

    public final Map x(String str, String str2, boolean z) {
        rw3 rw3Var = new rw3();
        j(new ly3(this, str, str2, z, rw3Var));
        Bundle g = rw3Var.g(5000L);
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
