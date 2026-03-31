package com.google.android.datatransport.cct;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.google.android.datatransport.cct.d;
import defpackage.ad;
import defpackage.b92;
import defpackage.ce1;
import defpackage.ct1;
import defpackage.d10;
import defpackage.de1;
import defpackage.gf2;
import defpackage.hf2;
import defpackage.i10;
import defpackage.je1;
import defpackage.nb;
import defpackage.o43;
import defpackage.ob;
import defpackage.q4;
import defpackage.qb0;
import defpackage.qk0;
import defpackage.tk0;
import defpackage.uk0;
import defpackage.wd1;
import defpackage.xl0;
import defpackage.xv0;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class d implements o43 {
    private final qb0 a;
    private final ConnectivityManager b;
    private final Context c;
    final URL d;
    private final i10 e;
    private final i10 f;
    private final int g;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a {
        final URL a;
        final ad b;
        final String c;

        a(URL url, ad adVar, String str) {
            this.a = url;
            this.b = adVar;
            this.c = str;
        }

        a a(URL url) {
            return new a(url, this.b, this.c);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b {
        final int a;
        final URL b;
        final long c;

        b(int i, URL url, long j) {
            this.a = i;
            this.b = url;
            this.c = j;
        }
    }

    d(Context context, i10 i10Var, i10 i10Var2, int i) {
        this.a = ad.b();
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = m(com.google.android.datatransport.cct.a.c);
        this.e = i10Var2;
        this.f = i10Var;
        this.g = i;
    }

    public static /* synthetic */ a d(a aVar, b bVar) {
        URL url = bVar.b;
        if (url == null) {
            return null;
        }
        je1.b("CctTransportBackend", "Following redirect to: %s", url);
        return aVar.a(bVar.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public b e(a aVar) {
        je1.f("CctTransportBackend", "Making request to: %s", aVar.a);
        HttpURLConnection httpURLConnection = (HttpURLConnection) aVar.a.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(this.g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", String.format("datatransport/%s android/", "3.1.9"));
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = aVar.c;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    this.a.a(aVar.b, new BufferedWriter(new OutputStreamWriter(gZIPOutputStream)));
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    je1.f("CctTransportBackend", "Status Code: %d", Integer.valueOf(responseCode));
                    je1.b("CctTransportBackend", "Content-Type: %s", httpURLConnection.getHeaderField("Content-Type"));
                    je1.b("CctTransportBackend", "Content-Encoding: %s", httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new b(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new b(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream l = l(inputStream, httpURLConnection.getHeaderField("Content-Encoding"));
                        try {
                            b bVar = new b(responseCode, null, de1.b(new BufferedReader(new InputStreamReader(l))).c());
                            if (l != null) {
                                l.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return bVar;
                        } finally {
                        }
                    } catch (Throwable th) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } finally {
                }
            } catch (Throwable th3) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        } catch (ConnectException e) {
            e = e;
            je1.d("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new b(500, null, 0L);
        } catch (UnknownHostException e2) {
            e = e2;
            je1.d("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new b(500, null, 0L);
        } catch (IOException e3) {
            e = e3;
            je1.d("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new b(400, null, 0L);
        } catch (uk0 e4) {
            e = e4;
            je1.d("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new b(400, null, 0L);
        }
    }

    private static int f(NetworkInfo networkInfo) {
        if (networkInfo == null) {
            return ct1.b.UNKNOWN_MOBILE_SUBTYPE.e();
        }
        int subtype = networkInfo.getSubtype();
        if (subtype == -1) {
            return ct1.b.COMBINED.e();
        }
        if (ct1.b.d(subtype) != null) {
            return subtype;
        }
        return 0;
    }

    private static int g(NetworkInfo networkInfo) {
        return networkInfo == null ? ct1.c.NONE.e() : networkInfo.getType();
    }

    private static int h(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            je1.d("CctTransportBackend", "Unable to find version code for package", e);
            return -1;
        }
    }

    private ad i(nb nbVar) {
        wd1.a j;
        HashMap hashMap = new HashMap();
        for (xl0 xl0Var : nbVar.b()) {
            String j2 = xl0Var.j();
            if (hashMap.containsKey(j2)) {
                ((List) hashMap.get(j2)).add(xl0Var);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(xl0Var);
                hashMap.put(j2, arrayList);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : hashMap.entrySet()) {
            xl0 xl0Var2 = (xl0) ((List) entry.getValue()).get(0);
            ce1.a b2 = ce1.a().f(b92.DEFAULT).g(this.f.a()).h(this.e.a()).b(d10.a().c(d10.b.ANDROID_FIREBASE).b(q4.a().m(Integer.valueOf(xl0Var2.g("sdk-version"))).j(xl0Var2.b("model")).f(xl0Var2.b("hardware")).d(xl0Var2.b("device")).l(xl0Var2.b("product")).k(xl0Var2.b("os-uild")).h(xl0Var2.b("manufacturer")).e(xl0Var2.b("fingerprint")).c(xl0Var2.b("country")).g(xl0Var2.b("locale")).i(xl0Var2.b("mcc_mnc")).b(xl0Var2.b("application_build")).a()).a());
            try {
                b2.i(Integer.parseInt((String) entry.getKey()));
            } catch (NumberFormatException unused) {
                b2.j((String) entry.getKey());
            }
            ArrayList arrayList3 = new ArrayList();
            for (xl0 xl0Var3 : (List) entry.getValue()) {
                qk0 e = xl0Var3.e();
                tk0 b3 = e.b();
                if (b3.equals(tk0.b("proto"))) {
                    j = wd1.j(e.a());
                } else if (b3.equals(tk0.b("json"))) {
                    j = wd1.i(new String(e.a(), Charset.forName("UTF-8")));
                } else {
                    je1.g("CctTransportBackend", "Received event of unsupported encoding %s. Skipping...", b3);
                }
                j.c(xl0Var3.f()).d(xl0Var3.k()).h(xl0Var3.h("tz-offset")).e(ct1.a().c(ct1.c.d(xl0Var3.g("net-type"))).b(ct1.b.d(xl0Var3.g("mobile-subtype"))).a());
                if (xl0Var3.d() != null) {
                    j.b(xl0Var3.d());
                }
                arrayList3.add(j.a());
            }
            b2.c(arrayList3);
            arrayList2.add(b2.a());
        }
        return ad.a(arrayList2);
    }

    private static TelephonyManager j(Context context) {
        return (TelephonyManager) context.getSystemService("phone");
    }

    static long k() {
        Calendar.getInstance();
        return TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
    }

    private static InputStream l(InputStream inputStream, String str) {
        return "gzip".equals(str) ? new GZIPInputStream(inputStream) : inputStream;
    }

    private static URL m(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException("Invalid url: " + str, e);
        }
    }

    @Override // defpackage.o43
    public ob a(nb nbVar) {
        ad i = i(nbVar);
        URL url = this.d;
        if (nbVar.c() != null) {
            try {
                com.google.android.datatransport.cct.a c = com.google.android.datatransport.cct.a.c(nbVar.c());
                r3 = c.d() != null ? c.d() : null;
                if (c.e() != null) {
                    url = m(c.e());
                }
            } catch (IllegalArgumentException unused) {
                return ob.a();
            }
        }
        try {
            b bVar = (b) gf2.a(5, new a(url, i, r3), new xv0() { // from class: com.google.android.datatransport.cct.b
                @Override // defpackage.xv0
                public final Object apply(Object obj) {
                    d.b e;
                    e = d.this.e((d.a) obj);
                    return e;
                }
            }, new hf2() { // from class: com.google.android.datatransport.cct.c
                @Override // defpackage.hf2
                public final Object a(Object obj, Object obj2) {
                    return d.d((d.a) obj, (d.b) obj2);
                }
            });
            int i2 = bVar.a;
            if (i2 == 200) {
                return ob.e(bVar.c);
            }
            if (i2 < 500 && i2 != 404) {
                return i2 == 400 ? ob.d() : ob.a();
            }
            return ob.f();
        } catch (IOException e) {
            je1.d("CctTransportBackend", "Could not make request to the backend", e);
            return ob.f();
        }
    }

    @Override // defpackage.o43
    public xl0 b(xl0 xl0Var) {
        NetworkInfo activeNetworkInfo = this.b.getActiveNetworkInfo();
        return xl0Var.l().a("sdk-version", Build.VERSION.SDK_INT).c("model", Build.MODEL).c("hardware", Build.HARDWARE).c("device", Build.DEVICE).c("product", Build.PRODUCT).c("os-uild", Build.ID).c("manufacturer", Build.MANUFACTURER).c("fingerprint", Build.FINGERPRINT).b("tz-offset", k()).a("net-type", g(activeNetworkInfo)).a("mobile-subtype", f(activeNetworkInfo)).c("country", Locale.getDefault().getCountry()).c("locale", Locale.getDefault().getLanguage()).c("mcc_mnc", j(this.c).getSimOperator()).c("application_build", Integer.toString(h(this.c))).d();
    }

    d(Context context, i10 i10Var, i10 i10Var2) {
        this(context, i10Var, i10Var2, 130000);
    }
}
