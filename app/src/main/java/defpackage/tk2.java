package defpackage;

import android.content.Context;
import android.text.TextUtils;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import net.metaquotes.tools.BrokerSignature;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class tk2 implements Callable {
    private final Context a;
    private final String b;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class a {
        private final zq2 a;
        private String b = null;

        public a(zq2 zq2Var) {
            this.a = zq2Var;
        }

        public String a() {
            String str;
            String str2 = this.b;
            if (str2 == null || str2.isEmpty()) {
                throw new IllegalArgumentException("Search keyword can't be null or empty");
            }
            try {
                str = URLEncoder.encode(this.b, "UTF-8");
            } catch (UnsupportedEncodingException unused) {
                str = null;
            }
            if (str == null) {
                return null;
            }
            return String.format("company=%s&signature=%s", str, this.a.a(String.format("company=%s&code=mt4", this.b)));
        }

        public a b(String str) {
            this.b = str;
            return this;
        }
    }

    public tk2(Context context, String str) {
        this.a = context;
        this.b = str;
    }

    private HttpURLConnection b(e6 e6Var, String str) {
        HttpURLConnection a2 = g11.a(new URL(e6Var.f() + "public/mt4/network/mobile"));
        if (a2 == null) {
            throw new IOException("Can't open connection. Connection is null.");
        }
        a2.setConnectTimeout(9000);
        a2.setReadTimeout(3000);
        a2.setUseCaches(false);
        a2.setRequestMethod("POST");
        String a3 = i11.a();
        if (!TextUtils.isEmpty(a3)) {
            a2.setRequestProperty("User-Agent", i11.d(a3));
        }
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        String c = new x80().a("server", r0 != null ? r0.p() : null).c();
        if (!TextUtils.isEmpty(c)) {
            a2.setRequestProperty("Cookie", i11.d(c));
        }
        if (str != null) {
            OutputStream outputStream = a2.getOutputStream();
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, StandardCharsets.UTF_8));
            bufferedWriter.write(str);
            bufferedWriter.flush();
            bufferedWriter.close();
            outputStream.close();
        }
        return a2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x007e, code lost:
    
        throw r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0086, code lost:
    
        throw new java.io.IOException("No API points available");
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005d, code lost:
    
        return b(r0.h(), r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005e, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005f, code lost:
    
        r1 = r7;
        net.metaquotes.metatrader4.tools.Journal.add("BrokerInfoAPI", "GEO point failed: " + r1.getClass().getSimpleName());
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0053, code lost:
    
        if (r1 == null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x007c, code lost:
    
        if (r1 != null) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.net.HttpURLConnection c(java.lang.String r7) {
        /*
            r6 = this;
            wm1 r0 = new wm1
            r0.<init>()
            r1 = 0
        L6:
            e6 r2 = r0.i()
            java.lang.String r3 = "BrokerInfoAPI"
            if (r2 == 0) goto L53
            int r4 = r2.d()
            if (r4 != 0) goto L17
            if (r1 == 0) goto L17
            goto L53
        L17:
            java.net.HttpURLConnection r7 = r6.b(r2, r7)     // Catch: java.io.IOException -> L1c
            return r7
        L1c:
            r1 = move-exception
            int r4 = r2.d()
            if (r4 == 0) goto L6
            int r4 = r2.d()
            r0.l(r4)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Point api"
            r4.append(r5)
            int r2 = r2.d()
            r4.append(r2)
            java.lang.String r2 = " failed: "
            r4.append(r2)
            java.lang.Class r2 = r1.getClass()
            java.lang.String r2 = r2.getSimpleName()
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            net.metaquotes.metatrader4.tools.Journal.add(r3, r2)
            goto L6
        L53:
            if (r1 == 0) goto L7c
            e6 r0 = r0.h()     // Catch: java.io.IOException -> L5e
            java.net.HttpURLConnection r7 = r6.b(r0, r7)     // Catch: java.io.IOException -> L5e
            return r7
        L5e:
            r7 = move-exception
            r1 = r7
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r0 = "GEO point failed: "
            r7.append(r0)
            java.lang.Class r0 = r1.getClass()
            java.lang.String r0 = r0.getSimpleName()
            r7.append(r0)
            java.lang.String r7 = r7.toString()
            net.metaquotes.metatrader4.tools.Journal.add(r3, r7)
        L7c:
            if (r1 == 0) goto L7f
            throw r1
        L7f:
            java.io.IOException r7 = new java.io.IOException
            java.lang.String r0 = "No API points available"
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tk2.c(java.lang.String):java.net.HttpURLConnection");
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public List call() {
        String str = this.b;
        if (str == null || str.isEmpty()) {
            return new ArrayList();
        }
        HttpURLConnection c = c(new a(new BrokerSignature()).b(this.b).a());
        Map<String, List<String>> headerFields = c.getHeaderFields();
        int responseCode = c.getResponseCode();
        if (responseCode == 404) {
            return new ArrayList();
        }
        if (headerFields == null || responseCode != 200) {
            throw new IOException("HTTP code: " + responseCode + ", message: " + c.getResponseMessage());
        }
        String b = j11.b(c);
        new ph().a(headerFields, b);
        sh c2 = new hh().c(headerFields, b);
        if (c2 != null) {
            gx0 gx0Var = c2.b;
            if (gx0Var != null) {
                net.metaquotes.metatrader4.terminal.a.t0(gx0Var.b);
            }
            return c2.a;
        }
        throw new IOException("Can't parse response: " + b);
    }
}
