package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.UrlQuerySanitizer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.metaquotes.metatrader4.ReferralDetails;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class jd2 {
    public static final a a = new a(null);

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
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
            return (packageManager == null || (installerPackageName = packageManager.getInstallerPackageName(context.getPackageName())) == null) ? "external-apk" : k61.a("com.android.vending", installerPackageName) ? "google-play" : installerPackageName;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ReferralDetails f(id2 id2Var) {
        ReferralDetails referralDetails = new ReferralDetails();
        referralDetails.m = id2Var.b();
        referralDetails.n = id2Var.c();
        referralDetails.o = id2Var.a();
        String b2 = id2Var.b();
        k61.d(b2, "getInstallReferrer(...)");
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
            return !k61.a("com.android.vending", r1.getInstallerPackageName(context.getPackageName()));
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    private final long h(String str) {
        Long q;
        if (str.length() == 0) {
            return Long.MIN_VALUE;
        }
        UrlQuerySanitizer urlQuerySanitizer = new UrlQuerySanitizer();
        urlQuerySanitizer.setAllowUnregisteredParamaters(true);
        urlQuerySanitizer.parseQuery(str);
        String value = urlQuerySanitizer.getValue("campaignid");
        if (value == null || (q = vu2.q(value)) == null) {
            return Long.MIN_VALUE;
        }
        return q.longValue();
    }

    public final Object i(Context context, s80 s80Var) {
        z30 b2 = b40.b(null, 1, null);
        o51 a2 = o51.c(context).a();
        try {
            a2.d(new b(context, b2, a2));
        } catch (SecurityException unused) {
            b2.V(d(context));
        }
        return b2.c0(s80Var);
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b implements r51 {
        final /* synthetic */ Context b;
        final /* synthetic */ z30 c;
        final /* synthetic */ o51 d;

        b(Context context, z30 z30Var, o51 o51Var) {
            this.b = context;
            this.c = z30Var;
            this.d = o51Var;
        }

        @Override // defpackage.r51
        public void a(int i) {
            if (i != 0) {
                this.c.V(jd2.this.d(this.b));
            } else if (jd2.this.g(this.b)) {
                this.c.V(jd2.this.d(this.b));
            } else {
                jd2 jd2Var = jd2.this;
                id2 b = this.d.b();
                k61.d(b, "getInstallReferrer(...)");
                this.c.V(jd2Var.f(b));
            }
            try {
                this.d.a();
            } catch (IllegalArgumentException unused) {
            }
        }

        @Override // defpackage.r51
        public void b() {
        }
    }
}
