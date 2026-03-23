package defpackage;

import android.R;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.c;
import java.util.Locale;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class v63 {
    private static final uf2 a = new uf2();
    private static Locale b;

    public static String a(Context context) {
        String packageName = context.getPackageName();
        try {
            return g53.a(context).d(packageName).toString();
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            String str = context.getApplicationInfo().name;
            return TextUtils.isEmpty(str) ? packageName : str;
        }
    }

    public static String b(Context context, int i) {
        Resources resources = context.getResources();
        return i != 1 ? i != 2 ? i != 3 ? resources.getString(R.string.ok) : resources.getString(u12.a) : resources.getString(u12.j) : resources.getString(u12.d);
    }

    public static String c(Context context, int i) {
        Resources resources = context.getResources();
        String a2 = a(context);
        if (i == 1) {
            return resources.getString(u12.e, a2);
        }
        if (i == 2) {
            return ad0.d(context) ? resources.getString(u12.n) : resources.getString(u12.k, a2);
        }
        if (i == 3) {
            return resources.getString(u12.b, a2);
        }
        if (i == 5) {
            return g(context, "common_google_play_services_invalid_account_text", a2);
        }
        if (i == 7) {
            return g(context, "common_google_play_services_network_error_text", a2);
        }
        if (i == 9) {
            return resources.getString(u12.i, a2);
        }
        if (i == 20) {
            return g(context, "common_google_play_services_restricted_profile_text", a2);
        }
        switch (i) {
            case 16:
                return g(context, "common_google_play_services_api_unavailable_text", a2);
            case 17:
                return g(context, "common_google_play_services_sign_in_failed_text", a2);
            case 18:
                return resources.getString(u12.m, a2);
            default:
                return resources.getString(v12.a, a2);
        }
    }

    public static String d(Context context, int i) {
        return (i == 6 || i == 19) ? g(context, "common_google_play_services_resolution_required_text", a(context)) : c(context, i);
    }

    public static String e(Context context, int i) {
        String h = i == 6 ? h(context, "common_google_play_services_resolution_required_title") : f(context, i);
        return h == null ? context.getResources().getString(u12.h) : h;
    }

    public static String f(Context context, int i) {
        Resources resources = context.getResources();
        switch (i) {
            case 1:
                return resources.getString(u12.f);
            case 2:
                return resources.getString(u12.l);
            case 3:
                return resources.getString(u12.c);
            case 4:
            case 6:
            case 18:
                return null;
            case 5:
                Log.e("GoogleApiAvailability", "An invalid account was specified when connecting. Please provide a valid account.");
                return h(context, "common_google_play_services_invalid_account_title");
            case 7:
                Log.e("GoogleApiAvailability", "Network error occurred. Please retry request later.");
                return h(context, "common_google_play_services_network_error_title");
            case 8:
                Log.e("GoogleApiAvailability", "Internal error occurred. Please see logs for detailed information");
                return null;
            case 9:
                Log.e("GoogleApiAvailability", "Google Play services is invalid. Cannot recover.");
                return null;
            case 10:
                Log.e("GoogleApiAvailability", "Developer error occurred. Please see logs for detailed information");
                return null;
            case 11:
                Log.e("GoogleApiAvailability", "The application is not licensed to the user.");
                return null;
            case 12:
            case 13:
            case 14:
            case 15:
            case 19:
            default:
                Log.e("GoogleApiAvailability", "Unexpected error code " + i);
                return null;
            case 16:
                Log.e("GoogleApiAvailability", "One of the API components you attempted to connect to is not available.");
                return null;
            case 17:
                Log.e("GoogleApiAvailability", "The specified account could not be signed in.");
                return h(context, "common_google_play_services_sign_in_failed_title");
            case 20:
                Log.e("GoogleApiAvailability", "The current user profile is restricted and could not use authenticated features.");
                return h(context, "common_google_play_services_restricted_profile_title");
        }
    }

    private static String g(Context context, String str, String str2) {
        Resources resources = context.getResources();
        String h = h(context, str);
        if (h == null) {
            h = resources.getString(v12.a);
        }
        return String.format(resources.getConfiguration().locale, h, str2);
    }

    private static String h(Context context, String str) {
        uf2 uf2Var = a;
        synchronized (uf2Var) {
            try {
                Locale d = t40.a(context.getResources().getConfiguration()).d(0);
                if (!d.equals(b)) {
                    uf2Var.clear();
                    b = d;
                }
                String str2 = (String) uf2Var.get(str);
                if (str2 != null) {
                    return str2;
                }
                Resources d2 = c.d(context);
                if (d2 == null) {
                    return null;
                }
                int identifier = d2.getIdentifier(str, "string", "com.google.android.gms");
                if (identifier == 0) {
                    Log.w("GoogleApiAvailability", "Missing resource: " + str);
                    return null;
                }
                String string = d2.getString(identifier);
                if (!TextUtils.isEmpty(string)) {
                    uf2Var.put(str, string);
                    return string;
                }
                Log.w("GoogleApiAvailability", "Got empty resource: " + str);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
