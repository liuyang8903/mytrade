package defpackage;

import android.text.TextUtils;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import net.metaquotes.metatrader4.tools.Journal;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class z5 {
    private static volatile String b = "";
    public final AtomicInteger a = new AtomicInteger(0);

    private HttpURLConnection h(String str, String str2, x80 x80Var) {
        HttpURLConnection a;
        String e = e();
        if (e == null || (a = g11.a(new URL(str))) == null) {
            return null;
        }
        a.setConnectTimeout(b());
        a.setReadTimeout(k());
        a.setUseCaches(false);
        a.setRequestMethod(e);
        String a2 = i11.a();
        if (!TextUtils.isEmpty(a2)) {
            a.setRequestProperty("User-Agent", i11.d(a2));
        }
        String c = x80Var.a("server", b).c();
        if (!TextUtils.isEmpty(c)) {
            a.setRequestProperty("Cookie", i11.d(c));
        }
        if (str2 != null) {
            try {
                if ("POST".equals(e)) {
                    OutputStream outputStream = a.getOutputStream();
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, StandardCharsets.UTF_8));
                    bufferedWriter.write(str2);
                    bufferedWriter.flush();
                    bufferedWriter.close();
                    outputStream.close();
                    return a;
                }
            } catch (IOException unused) {
                Journal.add("Api", "I/O Error");
                a.disconnect();
                return null;
            }
        }
        return a;
    }

    public static void m(String str) {
        if (str == null) {
            b = "";
        } else {
            b = str;
        }
    }

    public boolean a() {
        return this.a.get() < 3;
    }

    public int b() {
        return 9000;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean c(defpackage.e6 r9, defpackage.x80 r10) {
        /*
            r8 = this;
            r0 = 1
            r1 = 0
            r2 = 0
            r3 = -1
            java.lang.String r4 = r8.g(r9)     // Catch: java.io.IOException -> L3b
            if (r4 != 0) goto Lb
            return r1
        Lb:
            java.lang.String r5 = r8.d()     // Catch: java.io.IOException -> L3b
            java.net.HttpURLConnection r10 = r8.h(r4, r5, r10)     // Catch: java.io.IOException -> L3b
            if (r10 != 0) goto L16
            return r1
        L16:
            int r4 = r10.getResponseCode()     // Catch: java.io.IOException -> L39
            r5 = 200(0xc8, float:2.8E-43)
            if (r4 != r5) goto L2a
            java.io.InputStream r6 = r10.getInputStream()     // Catch: java.io.IOException -> L3d
            java.util.Map r7 = r10.getHeaderFields()     // Catch: java.io.IOException -> L3d
            r8.j(r7, r6, r4)     // Catch: java.io.IOException -> L3d
            goto L32
        L2a:
            if (r9 == 0) goto L2f
            r9.g(r3)     // Catch: java.io.IOException -> L3d
        L2f:
            r8.j(r2, r2, r4)     // Catch: java.io.IOException -> L3d
        L32:
            r10.disconnect()     // Catch: java.io.IOException -> L3d
            if (r4 != r5) goto L38
            return r0
        L38:
            return r1
        L39:
            r4 = r3
            goto L3d
        L3b:
            r10 = r2
            goto L39
        L3d:
            if (r9 == 0) goto L42
            r9.g(r3)
        L42:
            r8.j(r2, r2, r4)
            if (r10 == 0) goto L4a
            r10.disconnect()
        L4a:
            java.lang.String r9 = r8.f()
            java.lang.Object[] r10 = new java.lang.Object[r0]
            r10[r1] = r9
            java.lang.String r9 = "Api"
            java.lang.String r0 = "Command \"%1s\" failed"
            net.metaquotes.metatrader4.tools.Journal.add(r9, r0, r10)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z5.c(e6, x80):boolean");
    }

    protected String d() {
        return null;
    }

    public String e() {
        return "GET";
    }

    public abstract String f();

    public abstract String g(e6 e6Var);

    public abstract void i(InputStream inputStream, int i);

    public void j(Map map, InputStream inputStream, int i) {
        i(inputStream, i);
    }

    public int k() {
        return 3000;
    }

    public void l() {
        this.a.set(0);
    }

    public boolean n() {
        return false;
    }
}
