package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.UrlQuerySanitizer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.metaquotes.metatrader4.ReferralDetails;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class r32 {
    public static final a a = new a(null);

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        public final Map a(String str) {
            HashMap hashMap = new HashMap();
            if (str != null) {
                UrlQuerySanitizer urlQuerySanitizer = new UrlQuerySanitizer();
                urlQuerySanitizer.setAllowUnregisteredParamaters(true);
                urlQuerySanitizer.parseQuery(str);
                List<UrlQuerySanitizer.ParameterValuePair> parameterList = urlQuerySanitizer.getParameterList();
                int size = parameterList.size();
                for (int i = 0; i < size; i++) {
                    UrlQuerySanitizer.ParameterValuePair parameterValuePair = parameterList.get(i);
                    hashMap.put(parameterValuePair.mParameter, parameterValuePair.mValue);
                }
            }
            return hashMap;
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ReferralDetails d(Context context) {
        String e = e(context);
        ReferralDetails referralDetails = new ReferralDetails();
        referralDetails.m = "utm_source=" + e + "&utm_campaign=external&utm_medium=organic";
        referralDetails.q = 4;
        return referralDetails;
    }

    private final String e(Context context) {
        String installerPackageName;
        if (context == null) {
            return null;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || (installerPackageName = packageManager.getInstallerPackageName(context.getPackageName())) == null) ? "external-apk" : v11.a("com.android.vending", installerPackageName) ? "google-play" : installerPackageName;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ReferralDetails f(q32 q32Var) {
        ReferralDetails referralDetails = new ReferralDetails();
        referralDetails.m = q32Var.b();
        referralDetails.n = q32Var.c();
        referralDetails.o = q32Var.a();
        String b2 = q32Var.b();
        v11.d(b2, "getInstallReferrer(...)");
        referralDetails.p = h(b2);
        referralDetails.q = 0;
        return referralDetails;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean g(Context context) {
        if (context == null) {
            return false;
        }
        try {
            if (context.getPackageManager() == null) {
                return false;
            }
            return !v11.a("com.android.vending", r1.getInstallerPackageName(context.getPackageName()));
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    private final long h(String str) {
        Long m;
        if (str.length() == 0) {
            return Long.MIN_VALUE;
        }
        UrlQuerySanitizer urlQuerySanitizer = new UrlQuerySanitizer();
        urlQuerySanitizer.setAllowUnregisteredParamaters(true);
        urlQuerySanitizer.parseQuery(str);
        String value = urlQuerySanitizer.getValue("campaignid");
        if (value == null || (m = yi2.m(value)) == null) {
            return Long.MIN_VALUE;
        }
        return m.longValue();
    }

    public final Object i(Context context, n70 n70Var) {
        z20 b2 = b30.b(null, 1, null);
        d11 a2 = d11.c(context).a();
        try {
            a2.d(new b(context, b2, a2));
        } catch (SecurityException unused) {
            b2.P(d(context));
        }
        return b2.W(n70Var);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b implements g11 {
        final /* synthetic */ Context b;
        final /* synthetic */ z20 c;
        final /* synthetic */ d11 d;

        b(Context context, z20 z20Var, d11 d11Var) {
            this.b = context;
            this.c = z20Var;
            this.d = d11Var;
        }

        @Override // defpackage.g11
        public void a(int i) {
            if (i != 0) {
                this.c.P(r32.this.d(this.b));
            } else if (r32.this.g(this.b)) {
                this.c.P(r32.this.d(this.b));
            } else {
                r32 r32Var = r32.this;
                q32 b = this.d.b();
                v11.d(b, "getInstallReferrer(...)");
                this.c.P(r32Var.f(b));
            }
            try {
                this.d.a();
            } catch (IllegalArgumentException unused) {
            }
        }

        @Override // defpackage.g11
        public void b() {
        }
    }
}
