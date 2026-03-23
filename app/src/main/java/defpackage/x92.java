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

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class x92 implements Callable {
    private final Context a;
    private final String b;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class a {
        private final tf2 a;
        private String b = null;

        public a(tf2 tf2Var) {
            this.a = tf2Var;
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

    public x92(Context context, String str) {
        this.a = context;
        this.b = str;
    }

    private HttpURLConnection b(String str) {
        HttpURLConnection a2 = tw0.a(new URL(new vg1().h().e() + "public/mt4/network/mobile"));
        if (a2 == null) {
            throw new IOException("Can't open connection. Connection is null.");
        }
        a2.setConnectTimeout(9000);
        a2.setReadTimeout(3000);
        a2.setUseCaches(false);
        a2.setRequestMethod("POST");
        String a3 = vw0.a();
        if (!TextUtils.isEmpty(a3)) {
            a2.setRequestProperty("User-Agent", vw0.d(a3));
        }
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        String c = new s70().a("server", r0 != null ? r0.p() : null).c();
        if (!TextUtils.isEmpty(c)) {
            a2.setRequestProperty("Cookie", vw0.d(c));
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

    @Override // java.util.concurrent.Callable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public List call() {
        String str = this.b;
        if (str == null || str.isEmpty()) {
            return new ArrayList();
        }
        HttpURLConnection b = b(new a(new BrokerSignature()).b(this.b).a());
        Map<String, List<String>> headerFields = b.getHeaderFields();
        int responseCode = b.getResponseCode();
        if (responseCode == 404) {
            return new ArrayList();
        }
        if (headerFields == null || responseCode != 200) {
            throw new IOException("HTTP code: " + responseCode + ", message: " + b.getResponseMessage());
        }
        String b2 = ww0.b(b);
        new fh().a(headerFields, b2);
        ih c = new zg().c(headerFields, b2);
        if (c != null) {
            ct0 ct0Var = c.b;
            if (ct0Var != null) {
                net.metaquotes.metatrader4.terminal.a.t0(ct0Var.b);
            }
            return c.a;
        }
        throw new IOException("Can't parse response: " + b2);
    }
}
