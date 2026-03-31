package net.metaquotes.channels;

import android.net.Uri;
import android.text.TextUtils;
import defpackage.ea0;
import defpackage.f11;
import defpackage.fd2;
import defpackage.h81;
import defpackage.k61;
import defpackage.l9;
import defpackage.m9;
import defpackage.n9;
import defpackage.n93;
import defpackage.o23;
import defpackage.q10;
import defpackage.qc0;
import defpackage.s03;
import defpackage.s63;
import defpackage.s93;
import defpackage.t93;
import defpackage.vk0;
import defpackage.ym1;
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
import okio.Segment;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class f {
    public static final a k = new a(null);
    private final f11 a;
    private final h81 b;
    private final n93 c;
    private final ym1 d;
    private final t93 e;
    private final s63 f;
    private final ea0 g;
    private final n9 h;
    private final o23 i;
    private final Set j;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String c(InputStreamReader inputStreamReader) {
            StringBuilder sb = new StringBuilder();
            char[] cArr = new char[Segment.SHARE_MINIMUM];
            while (true) {
                int read = inputStreamReader.read(cArr);
                if (read <= 0) {
                    String sb2 = sb.toString();
                    k61.d(sb2, "toString(...)");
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

    public f(f11 f11Var, h81 h81Var, n93 n93Var, ym1 ym1Var, t93 t93Var, s63 s63Var, ea0 ea0Var, n9 n9Var, o23 o23Var, Set set) {
        k61.e(f11Var, "httpApi");
        k61.e(h81Var, "journal");
        k61.e(n93Var, "userApi");
        k61.e(ym1Var, "mqID");
        k61.e(t93Var, "userInfoStorage");
        k61.e(s63Var, "uiLocale");
        k61.e(ea0Var, "countryCode");
        k61.e(n9Var, "authTokenStorage");
        k61.e(o23Var, "pushTokenStorage");
        k61.e(set, "authQueryInterceptors");
        this.a = f11Var;
        this.b = h81Var;
        this.c = n93Var;
        this.d = ym1Var;
        this.e = t93Var;
        this.f = s63Var;
        this.g = ea0Var;
        this.h = n9Var;
        this.i = o23Var;
        this.j = set;
    }

    private final String c(String str) {
        String b = CryptUtil.b(CryptUtil.a(str, 1));
        k61.d(b, "hex(...)");
        return b;
    }

    private final String d(String str) {
        String str2;
        String a2;
        String d = k.d();
        String b = CryptUtil.b(CryptUtil.a(str, 1));
        if (b == null || b.length() == 0 || (str2 = this.d.get()) == null || str2.length() == 0 || (a2 = m9.a.a(str2, b, d)) == null) {
            return null;
        }
        Uri.Builder builder = new Uri.Builder();
        builder.appendQueryParameter("mid", str2);
        builder.appendQueryParameter("ggtok", b);
        builder.appendQueryParameter("tok", vk0.a(str2, this.i.b()));
        builder.appendQueryParameter("sign", a2);
        builder.appendQueryParameter("rnd", d);
        return builder.build().getEncodedQuery();
    }

    private final g e() {
        g gVar = new g();
        Iterator it = this.j.iterator();
        while (it.hasNext()) {
            ((l9) it.next()).a(gVar);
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
        k61.d(sb2, "toString(...)");
        return sb2;
    }

    private final String g(String str, String str2) {
        String a2;
        if (str.length() == 0) {
            return null;
        }
        String d = k.d();
        String c = c(str2);
        if (c.length() == 0 || (a2 = m9.a.a(str, c)) == null) {
            return null;
        }
        Uri.Builder builder = new Uri.Builder();
        builder.appendQueryParameter("mid", this.d.get());
        builder.appendQueryParameter("username", str);
        builder.appendQueryParameter("ggtok", c);
        builder.appendQueryParameter("tok", vk0.a(this.d.get(), this.i.b()));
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
        String a3 = m9.a.a(str, str2);
        if (a3 == null) {
            return null;
        }
        builder.appendQueryParameter("userName", str);
        builder.appendQueryParameter("email", str2);
        builder.appendQueryParameter("sign", a3);
        String b = this.i.b();
        if (b != null && b.length() != 0 && (a2 = vk0.a(str3, b)) != null && a2.length() != 0) {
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
        if (k61.a(str, "[EmailExists]")) {
            return new d.b("Email", "Email exists.");
        }
        s93 b = this.c.b(str);
        if (b == null) {
            throw new IOException("Can't parse UserInfo.");
        }
        String str2 = b.x;
        if (TextUtils.isEmpty(str2)) {
            throw new IOException("Can't get user token.");
        }
        this.h.b(str2);
        k61.b(str2);
        if (str2.length() > 0) {
            this.e.b(b);
            return TextUtils.isEmpty(this.d.get()) ? h.b.a : h.a.a;
        }
        String c = this.c.c(str, "Email");
        if (TextUtils.isEmpty(c)) {
            return d.C0117d.a;
        }
        k61.b(c);
        return new d.b("Email", c);
    }

    private final h l(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONArray optJSONArray = jSONObject.optJSONArray("UserName");
            if (optJSONArray != null) {
                String optString = optJSONArray.optString(0);
                k61.b(optString);
                return new d.b("UserName", optString);
            }
            JSONArray optJSONArray2 = jSONObject.optJSONArray("Email");
            if (optJSONArray2 == null) {
                return d.C0117d.a;
            }
            String optString2 = optJSONArray2.optString(0);
            k61.b(optString2);
            return new d.b("Email", optString2);
        } catch (Exception unused) {
            return d.C0117d.a;
        }
    }

    private final h m(String str) {
        s93 b = this.c.b(str);
        if (b == null) {
            return new e().a(str);
        }
        this.h.b(b.x);
        String str2 = b.x;
        k61.d(str2, "token");
        if (str2.length() > 0) {
            this.e.b(b);
            return TextUtils.isEmpty(this.d.get()) ? h.b.a : h.a.a;
        }
        String c = this.c.c(str, "UserName");
        if (c != null && c.length() != 0) {
            return new d.b("UserName", c);
        }
        String c2 = this.c.c(str, "Email");
        return (c2 == null || c2.length() == 0) ? d.C0117d.a : new d.b("Email", c2);
    }

    public final h a(String str) {
        k61.e(str, "accessToken");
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
        k61.e(str3, "cdn");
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
                return d.C0117d.a;
            }
            switch (responseCode) {
                case 401:
                    return d.a.a;
                case 402:
                case 403:
                    return d.c.a;
                default:
                    if (responseCode != 200) {
                        return d.C0117d.a;
                    }
                    InputStreamReader inputStreamReader = new InputStreamReader(d2.getInputStream(), StandardCharsets.UTF_8);
                    char[] cArr = new char[Segment.SHARE_MINIMUM];
                    fd2 fd2Var = new fd2();
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        int read = inputStreamReader.read(cArr);
                        fd2Var.m = read;
                        if (read <= 0) {
                            String a2 = this.c.a(sb.toString());
                            if (!TextUtils.isEmpty(a2)) {
                                this.g.a(a2);
                            }
                            s93 b = this.c.b(sb.toString());
                            if (b == null) {
                                this.b.a("Chart", "auth protocol error");
                                return d.C0117d.a;
                            }
                            this.e.b(b);
                            if (TextUtils.isEmpty(b.x)) {
                                return d.C0117d.a;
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
        k61.e(str, "login");
        k61.e(str2, "email");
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
                k61.d(charset, "UTF_8");
                bufferedReader = new BufferedReader(new InputStreamReader(errorStream, charset), Segment.SIZE);
            } else {
                bufferedReader = null;
            }
            if (bufferedReader != null) {
                try {
                    h = s03.h(bufferedReader);
                } finally {
                }
            } else {
                h = null;
            }
            q10.a(bufferedReader, null);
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
        k61.e(str, "login");
        k61.e(str2, "accessToken");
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
