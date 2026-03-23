package com.google.android.gms.common;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import defpackage.c5;
import defpackage.hc3;
import defpackage.kc3;
import defpackage.kw1;
import defpackage.mv0;
import defpackage.rp1;
import java.security.MessageDigest;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract class r {
    private static volatile kc3 e;
    private static Context g;
    static final p a = new j(n.h("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"));
    static final p b = new k(n.h("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"));
    static final p c = new l(n.h("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"));
    static final p d = new m(n.h("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"));
    private static final Object f = new Object();

    static w a(String str, n nVar, boolean z, boolean z2) {
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            return f(str, nVar, z, z2);
        } finally {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
        }
    }

    static w b(String str, boolean z, boolean z2, boolean z3) {
        return g(str, z, false, false, true);
    }

    static /* synthetic */ String c(boolean z, String str, n nVar) {
        String str2 = (z || !f(str, nVar, true, false).a) ? "not allowed" : "debug cert rejected";
        MessageDigest b2 = c5.b("SHA-256");
        kw1.l(b2);
        return String.format("%s: pkg=%s, sha256=%s, atk=%s, ver=%s", str2, str, mv0.a(b2.digest(nVar.V())), Boolean.valueOf(z), "12451000.false");
    }

    static synchronized void d(Context context) {
        synchronized (r.class) {
            if (g != null) {
                Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
            } else if (context != null) {
                g = context.getApplicationContext();
            }
        }
    }

    static boolean e() {
        boolean z;
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            try {
                h();
                z = e.f();
            } catch (RemoteException | DynamiteModule.a e2) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
                z = false;
            }
            return z;
        } finally {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
        }
    }

    private static w f(final String str, final n nVar, final boolean z, boolean z2) {
        try {
            h();
            kw1.l(g);
            try {
                return e.u(new zzs(str, nVar, z, z2), rp1.V(g.getPackageManager())) ? w.b() : new v(new Callable() { // from class: com.google.android.gms.common.i
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return r.c(z, str, nVar);
                    }
                }, null);
            } catch (RemoteException e2) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
                return w.d("module call", e2);
            }
        } catch (DynamiteModule.a e3) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e3);
            return w.d("module init: ".concat(String.valueOf(e3.getMessage())), e3);
        }
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [android.os.IBinder, ix0] */
    private static w g(String str, boolean z, boolean z2, boolean z3, boolean z4) {
        w d2;
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            kw1.l(g);
            try {
                h();
                zzo zzoVar = new zzo(str, z, false, rp1.V(g), false, true);
                try {
                    zzq D = z4 ? e.D(zzoVar) : e.J(zzoVar);
                    if (D.d0()) {
                        d2 = w.f(D.g0());
                    } else {
                        String c0 = D.c0();
                        PackageManager.NameNotFoundException nameNotFoundException = D.h0() == 4 ? new PackageManager.NameNotFoundException() : null;
                        if (c0 == null) {
                            c0 = "error checking package certificate";
                        }
                        d2 = w.g(D.g0(), D.h0(), c0, nameNotFoundException);
                    }
                } catch (RemoteException e2) {
                    Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
                    d2 = w.d("module call", e2);
                }
            } catch (DynamiteModule.a e3) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e3);
                d2 = w.d("module init: ".concat(String.valueOf(e3.getMessage())), e3);
            }
            StrictMode.setThreadPolicy(allowThreadDiskReads);
            return d2;
        } catch (Throwable th) {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
            throw th;
        }
    }

    private static void h() {
        if (e != null) {
            return;
        }
        kw1.l(g);
        synchronized (f) {
            try {
                if (e == null) {
                    e = hc3.g(DynamiteModule.d(g, DynamiteModule.f, "com.google.android.gms.googlecertificates").c("com.google.android.gms.common.GoogleCertificatesImpl"));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
