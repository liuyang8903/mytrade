package net.metaquotes.channels;

import android.net.Uri;
import android.text.TextUtils;
import defpackage.cq2;
import defpackage.cw2;
import defpackage.dw2;
import defpackage.ii0;
import defpackage.kt2;
import defpackage.n31;
import defpackage.o32;
import defpackage.o9;
import defpackage.oo2;
import defpackage.p9;
import defpackage.q9;
import defpackage.s80;
import defpackage.sa0;
import defpackage.sw0;
import defpackage.v00;
import defpackage.v11;
import defpackage.xg1;
import defpackage.xv2;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.metaquotes.channels.d;
import net.metaquotes.channels.h;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class f {
    public static final a k = new a(null);
    private final sw0 a;
    private final n31 b;
    private final xv2 c;
    private final xg1 d;
    private final dw2 e;
    private final kt2 f;
    private final s80 g;
    private final q9 h;
    private final cq2 i;
    private final Set j;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String c(InputStreamReader inputStreamReader) {
            StringBuilder sb = new StringBuilder();
            char[] cArr = new char[1024];
            while (true) {
                int read = inputStreamReader.read(cArr);
                if (read <= 0) {
                    String sb2 = sb.toString();
                    v11.d(sb2, "toString(...)");
                    return sb2;
                }
                sb.append(new String(cArr, 0, read));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String d() {
            return String.valueOf(System.currentTimeMillis() / 1000);
        }

        private a() {
        }
    }

    public f(sw0 sw0Var, n31 n31Var, xv2 xv2Var, xg1 xg1Var, dw2 dw2Var, kt2 kt2Var, s80 s80Var, q9 q9Var, cq2 cq2Var, Set set) {
        v11.e(sw0Var, "httpApi");
        v11.e(n31Var, "journal");
        v11.e(xv2Var, "userApi");
        v11.e(xg1Var, "mqID");
        v11.e(dw2Var, "userInfoStorage");
        v11.e(kt2Var, "uiLocale");
        v11.e(s80Var, "countryCode");
        v11.e(q9Var, "authTokenStorage");
        v11.e(cq2Var, "pushTokenStorage");
        v11.e(set, "authQueryInterceptors");
        this.a = sw0Var;
        this.b = n31Var;
        this.c = xv2Var;
        this.d = xg1Var;
        this.e = dw2Var;
        this.f = kt2Var;
        this.g = s80Var;
        this.h = q9Var;
        this.i = cq2Var;
        this.j = set;
    }

    private final String c(String str) {
        String b = CryptUtil.b(CryptUtil.a(str, 1));
        v11.d(b, "hex(...)");
        return b;
    }

    private final String d(String str) {
        String str2;
        String a2;
        String d = k.d();
        String b = CryptUtil.b(CryptUtil.a(str, 1));
        if (b == null || b.length() == 0 || (str2 = this.d.get()) == null || str2.length() == 0 || (a2 = p9.a.a(str2, b, d)) == null) {
            return null;
        }
        Uri.Builder builder = new Uri.Builder();
        builder.appendQueryParameter("mid", str2);
        builder.appendQueryParameter("ggtok", b);
        builder.appendQueryParameter("tok", ii0.a(str2, this.i.b()));
        builder.appendQueryParameter("sign", a2);
        builder.appendQueryParameter("rnd", d);
        return builder.build().getEncodedQuery();
    }

    private final g e() {
        g gVar = new g();
        Iterator it = this.j.iterator();
        while (it.hasNext()) {
            ((o9) it.next()).a(gVar);
        }
        return gVar;
    }

    private final String f() {
        Locale locale = this.f.getDefault();
        StringBuilder sb = new StringBuilder();
        String c = this.f.c();
        if (TextUtils.isEmpty(c)) {
            c = locale.getLanguage();
        }
        String country = locale.getCountry();
        sb.append(c);
        sb.append("-");
        sb.append(country);
        String sb2 = sb.toString();
        v11.d(sb2, "toString(...)");
        return sb2;
    }

    private final String g(String str, String str2) {
        String a2;
        if (str.length() == 0) {
            return null;
        }
        String d = k.d();
        String c = c(str2);
        if (c.length() == 0 || (a2 = p9.a.a(str, c)) == null) {
            return null;
        }
        Uri.Builder builder = new Uri.Builder();
        builder.appendQueryParameter("mid", this.d.get());
        builder.appendQueryParameter("username", str);
        builder.appendQueryParameter("ggtok", c);
        builder.appendQueryParameter("tok", ii0.a(this.d.get(), this.i.b()));
        builder.appendQueryParameter("sign", a2);
        builder.appendQueryParameter("rnd", d);
        return builder.build().getEncodedQuery();
    }

    private final String h(String str, String str2) {
        String a2;
        Uri.Builder builder = new Uri.Builder();
        String str3 = this.d.get();
        if (str3 != null && str3.length() != 0) {
            builder.appendQueryParameter("mid", str3);
        }
        String a3 = p9.a.a(str, str2);
        if (a3 == null) {
            return null;
        }
        builder.appendQueryParameter("userName", str);
        builder.appendQueryParameter("email", str2);
        builder.appendQueryParameter("sign", a3);
        String b = this.i.b();
        if (b != null && b.length() != 0 && (a2 = ii0.a(str3, b)) != null && a2.length() != 0) {
            builder.appendQueryParameter("tok", a2);
        }
        return builder.build().getEncodedQuery();
    }

    private final Map i() {
        HashMap hashMap = new HashMap();
        hashMap.put("Accept-Language", f());
        return hashMap;
    }

    private final InputStreamReader j(HttpURLConnection httpURLConnection, int i) {
        return new InputStreamReader(i != 200 ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream(), "UTF-8");
    }

    private final h k(String str) {
        if (v11.a(str, "[EmailExists]")) {
            return new d.b("Email", "Email exists.");
        }
        cw2 b = this.c.b(str);
        if (b == null) {
            throw new IOException("Can't parse UserInfo.");
        }
        String str2 = b.x;
        if (TextUtils.isEmpty(str2)) {
            throw new IOException("Can't get user token.");
        }
        this.h.b(str2);
        v11.b(str2);
        if (str2.length() > 0) {
            this.e.b(b);
            return TextUtils.isEmpty(this.d.get()) ? h.b.a : h.a.a;
        }
        String c = this.c.c(str, "Email");
        if (TextUtils.isEmpty(c)) {
            return d.C0127d.a;
        }
        v11.b(c);
        return new d.b("Email", c);
    }

    private final h l(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONArray optJSONArray = jSONObject.optJSONArray("UserName");
            if (optJSONArray != null) {
                String optString = optJSONArray.optString(0);
                v11.b(optString);
                return new d.b("UserName", optString);
            }
            JSONArray optJSONArray2 = jSONObject.optJSONArray("Email");
            if (optJSONArray2 == null) {
                return d.C0127d.a;
            }
            String optString2 = optJSONArray2.optString(0);
            v11.b(optString2);
            return new d.b("Email", optString2);
        } catch (Exception unused) {
            return d.C0127d.a;
        }
    }

    private final h m(String str) {
        cw2 b = this.c.b(str);
        if (b == null) {
            return new e().a(str);
        }
        this.h.b(b.x);
        String str2 = b.x;
        v11.d(str2, "token");
        if (str2.length() > 0) {
            this.e.b(b);
            return TextUtils.isEmpty(this.d.get()) ? h.b.a : h.a.a;
        }
        String c = this.c.c(str, "UserName");
        if (c != null && c.length() != 0) {
            return new d.b("UserName", c);
        }
        String c2 = this.c.c(str, "Email");
        return (c2 == null || c2.length() == 0) ? d.C0127d.a : new d.b("Email", c2);
    }

    public final h a(String str) {
        v11.e(str, "accessToken");
        String d = d(str);
        if (d == null) {
            throw new IOException("Can't prepare data for Google auth request.");
        }
        HttpURLConnection d2 = this.a.d("https://www.mql5.com/api/users/auth", d, i());
        if (d2 == null) {
            throw new IOException("Can't send Google auth request.");
        }
        try {
            return k(k.c(j(d2, d2.getResponseCode())));
        } finally {
            d2.disconnect();
        }
    }

    public final h b(String str, String str2, String str3) {
        v11.e(str3, "cdn");
        String d = e().d(str, str2, this.d.get());
        if (d == null) {
            throw new IOException("Can't prepare data for authorize request.");
        }
        HttpURLConnection d2 = this.a.d("https://" + str3 + "/api/users/status", d, i());
        if (d2 == null) {
            throw new IOException("Can't send authorize request.");
        }
        try {
            int responseCode = d2.getResponseCode();
            if (responseCode == 500) {
                return d.C0127d.a;
            }
            switch (responseCode) {
                case 401:
                    return d.a.a;
                case 402:
                case 403:
                    return d.c.a;
                default:
                    if (responseCode != 200) {
                        return d.C0127d.a;
                    }
                    InputStreamReader inputStreamReader = new InputStreamReader(d2.getInputStream(), StandardCharsets.UTF_8);
                    char[] cArr = new char[1024];
                    o32 o32Var = new o32();
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        int read = inputStreamReader.read(cArr);
                        o32Var.m = read;
                        if (read <= 0) {
                            String a2 = this.c.a(sb.toString());
                            if (!TextUtils.isEmpty(a2)) {
                                this.g.a(a2);
                            }
                            cw2 b = this.c.b(sb.toString());
                            if (b == null) {
                                this.b.a("Chart", "auth protocol error");
                                return d.C0127d.a;
                            }
                            this.e.b(b);
                            if (TextUtils.isEmpty(b.x)) {
                                return d.C0127d.a;
                            }
                            this.h.b(b.x);
                            return !TextUtils.isEmpty(this.d.get()) ? h.a.a : h.b.a;
                        }
                        sb.append(new String(cArr, 0, read));
                    }
            }
        } finally {
            d2.disconnect();
        }
    }

    public final h n(String str, String str2) {
        BufferedReader bufferedReader;
        String h;
        v11.e(str, "login");
        v11.e(str2, "email");
        String h2 = h(str, str2);
        if (h2 == null) {
            throw new IOException("Can't prepare data for register request");
        }
        HttpURLConnection d = this.a.d("https://www.mql5.com/api/users/register", h2, i());
        if (d == null) {
            throw new IOException("Can't send register request.");
        }
        try {
            if (d.getResponseCode() == 200) {
                return h.a.a;
            }
            InputStream errorStream = d.getErrorStream();
            if (errorStream != null) {
                Charset charset = StandardCharsets.UTF_8;
                v11.d(charset, "UTF_8");
                bufferedReader = new BufferedReader(new InputStreamReader(errorStream, charset), 8192);
            } else {
                bufferedReader = null;
            }
            if (bufferedReader != null) {
                try {
                    h = oo2.h(bufferedReader);
                } finally {
                }
            } else {
                h = null;
            }
            v00.a(bufferedReader, null);
            if (h != null && h.length() != 0) {
                return l(h);
            }
            d.disconnect();
            return h.a.a;
        } finally {
            d.disconnect();
        }
    }

    public final h o(String str, String str2) {
        v11.e(str, "login");
        v11.e(str2, "accessToken");
        String g = g(str, str2);
        if (g == null) {
            throw new IOException("Can't prepare data for register Google request.");
        }
        HttpURLConnection d = this.a.d("https://www.mql5.com/api/users/register", g, i());
        if (d == null) {
            throw new IOException("Can't send register Google request.");
        }
        try {
            return m(k.c(j(d, d.getResponseCode())));
        } finally {
            d.disconnect();
        }
    }
}
