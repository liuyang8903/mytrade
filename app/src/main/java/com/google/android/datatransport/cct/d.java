package com.google.android.datatransport.cct;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.google.android.datatransport.cct.d;
import defpackage.a91;
import defpackage.b91;
import defpackage.di0;
import defpackage.gi0;
import defpackage.h91;
import defpackage.hi0;
import defpackage.jb;
import defpackage.k00;
import defpackage.kb;
import defpackage.kj0;
import defpackage.l52;
import defpackage.m52;
import defpackage.p00;
import defpackage.rz1;
import defpackage.sc;
import defpackage.sm1;
import defpackage.u81;
import defpackage.v4;
import defpackage.vr0;
import defpackage.yr2;
import defpackage.z90;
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

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class d implements yr2 {
    private final z90 a;
    private final ConnectivityManager b;
    private final Context c;
    final URL d;
    private final p00 e;
    private final p00 f;
    private final int g;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a {
        final URL a;
        final sc b;
        final String c;

        a(URL url, sc scVar, String str) {
            this.a = url;
            this.b = scVar;
            this.c = str;
        }

        a a(URL url) {
            return new a(url, this.b, this.c);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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

    d(Context context, p00 p00Var, p00 p00Var2, int i) {
        this.a = sc.b();
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = m(com.google.android.datatransport.cct.a.c);
        this.e = p00Var2;
        this.f = p00Var;
        this.g = i;
    }

    public static /* synthetic */ a d(a aVar, b bVar) {
        URL url = bVar.b;
        if (url == null) {
            return null;
        }
        h91.b("CctTransportBackend", "Following redirect to: %s", url);
        return aVar.a(bVar.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public b e(a aVar) {
        h91.f("CctTransportBackend", "Making request to: %s", aVar.a);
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
                    h91.f("CctTransportBackend", "Status Code: %d", Integer.valueOf(responseCode));
                    h91.b("CctTransportBackend", "Content-Type: %s", httpURLConnection.getHeaderField("Content-Type"));
                    h91.b("CctTransportBackend", "Content-Encoding: %s", httpURLConnection.getHeaderField("Content-Encoding"));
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
                            b bVar = new b(responseCode, null, b91.b(new BufferedReader(new InputStreamReader(l))).c());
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
        } catch (hi0 e) {
            e = e;
            h91.d("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new b(400, null, 0L);
        } catch (ConnectException e2) {
            e = e2;
            h91.d("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new b(500, null, 0L);
        } catch (UnknownHostException e3) {
            e = e3;
            h91.d("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new b(500, null, 0L);
        } catch (IOException e4) {
            e = e4;
            h91.d("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new b(400, null, 0L);
        }
    }

    private static int f(NetworkInfo networkInfo) {
        if (networkInfo == null) {
            return sm1.b.UNKNOWN_MOBILE_SUBTYPE.b();
        }
        int subtype = networkInfo.getSubtype();
        if (subtype == -1) {
            return sm1.b.COMBINED.b();
        }
        if (sm1.b.a(subtype) != null) {
            return subtype;
        }
        return 0;
    }

    private static int g(NetworkInfo networkInfo) {
        return networkInfo == null ? sm1.c.NONE.b() : networkInfo.getType();
    }

    private static int h(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            h91.d("CctTransportBackend", "Unable to find version code for package", e);
            return -1;
        }
    }

    private sc i(jb jbVar) {
        u81.a j;
        HashMap hashMap = new HashMap();
        for (kj0 kj0Var : jbVar.b()) {
            String j2 = kj0Var.j();
            if (hashMap.containsKey(j2)) {
                ((List) hashMap.get(j2)).add(kj0Var);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(kj0Var);
                hashMap.put(j2, arrayList);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : hashMap.entrySet()) {
            kj0 kj0Var2 = (kj0) ((List) entry.getValue()).get(0);
            a91.a b2 = a91.a().f(rz1.DEFAULT).g(this.f.a()).h(this.e.a()).b(k00.a().c(k00.b.ANDROID_FIREBASE).b(v4.a().m(Integer.valueOf(kj0Var2.g("sdk-version"))).j(kj0Var2.b("model")).f(kj0Var2.b("hardware")).d(kj0Var2.b("device")).l(kj0Var2.b("product")).k(kj0Var2.b("os-uild")).h(kj0Var2.b("manufacturer")).e(kj0Var2.b("fingerprint")).c(kj0Var2.b("country")).g(kj0Var2.b("locale")).i(kj0Var2.b("mcc_mnc")).b(kj0Var2.b("application_build")).a()).a());
            try {
                b2.i(Integer.parseInt((String) entry.getKey()));
            } catch (NumberFormatException unused) {
                b2.j((String) entry.getKey());
            }
            ArrayList arrayList3 = new ArrayList();
            for (kj0 kj0Var3 : (List) entry.getValue()) {
                di0 e = kj0Var3.e();
                gi0 b3 = e.b();
                if (b3.equals(gi0.b("proto"))) {
                    j = u81.j(e.a());
                } else if (b3.equals(gi0.b("json"))) {
                    j = u81.i(new String(e.a(), Charset.forName("UTF-8")));
                } else {
                    h91.g("CctTransportBackend", "Received event of unsupported encoding %s. Skipping...", b3);
                }
                j.c(kj0Var3.f()).d(kj0Var3.k()).h(kj0Var3.h("tz-offset")).e(sm1.a().c(sm1.c.a(kj0Var3.g("net-type"))).b(sm1.b.a(kj0Var3.g("mobile-subtype"))).a());
                if (kj0Var3.d() != null) {
                    j.b(kj0Var3.d());
                }
                arrayList3.add(j.a());
            }
            b2.c(arrayList3);
            arrayList2.add(b2.a());
        }
        return sc.a(arrayList2);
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

    @Override // defpackage.yr2
    public kb a(jb jbVar) {
        sc i = i(jbVar);
        URL url = this.d;
        if (jbVar.c() != null) {
            try {
                com.google.android.datatransport.cct.a c = com.google.android.datatransport.cct.a.c(jbVar.c());
                r3 = c.d() != null ? c.d() : null;
                if (c.e() != null) {
                    url = m(c.e());
                }
            } catch (IllegalArgumentException unused) {
                return kb.a();
            }
        }
        try {
            b bVar = (b) l52.a(5, new a(url, i, r3), new vr0() { // from class: com.google.android.datatransport.cct.b
                @Override // defpackage.vr0
                public final Object apply(Object obj) {
                    d.b e;
                    e = d.this.e((d.a) obj);
                    return e;
                }
            }, new m52() { // from class: com.google.android.datatransport.cct.c
                @Override // defpackage.m52
                public final Object a(Object obj, Object obj2) {
                    return d.d((d.a) obj, (d.b) obj2);
                }
            });
            int i2 = bVar.a;
            if (i2 == 200) {
                return kb.e(bVar.c);
            }
            if (i2 < 500 && i2 != 404) {
                return i2 == 400 ? kb.d() : kb.a();
            }
            return kb.f();
        } catch (IOException e) {
            h91.d("CctTransportBackend", "Could not make request to the backend", e);
            return kb.f();
        }
    }

    @Override // defpackage.yr2
    public kj0 b(kj0 kj0Var) {
        NetworkInfo activeNetworkInfo = this.b.getActiveNetworkInfo();
        return kj0Var.l().a("sdk-version", Build.VERSION.SDK_INT).c("model", Build.MODEL).c("hardware", Build.HARDWARE).c("device", Build.DEVICE).c("product", Build.PRODUCT).c("os-uild", Build.ID).c("manufacturer", Build.MANUFACTURER).c("fingerprint", Build.FINGERPRINT).b("tz-offset", k()).a("net-type", g(activeNetworkInfo)).a("mobile-subtype", f(activeNetworkInfo)).c("country", Locale.getDefault().getCountry()).c("locale", Locale.getDefault().getLanguage()).c("mcc_mnc", j(this.c).getSimOperator()).c("application_build", Integer.toString(h(this.c))).d();
    }

    d(Context context, p00 p00Var, p00 p00Var2) {
        this(context, p00Var, p00Var2, 130000);
    }
}
