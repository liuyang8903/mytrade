package defpackage;

import java.io.BufferedWriter;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ht0 {
    private final String a;
    private String b;
    private String c;
    private final it0 d;
    private final Map e;

    public ht0(String str) {
        this(str, new jt0());
    }

    public ht0 a(String str, int i) {
        return b(str, String.valueOf(i));
    }

    public ht0 b(String str, String str2) {
        if (str2 != null) {
            this.e.put(URLEncoder.encode(str, "UTF-8"), URLEncoder.encode(str2, "UTF-8"));
        }
        return this;
    }

    public HttpURLConnection c() {
        HttpURLConnection a = this.d.a(this.a);
        a.setRequestMethod("POST");
        a.setUseCaches(false);
        a.setDoOutput(true);
        String str = this.b;
        if (str != null && !str.isEmpty()) {
            a.setRequestProperty("User-Agent", this.b);
        }
        a.setRequestProperty("Content-Type", f11.e("application/x-www-form-urlencoded"));
        String str2 = this.c;
        if (str2 != null && !str2.isEmpty()) {
            a.setRequestProperty("Cookie", this.c);
        }
        OutputStream outputStream = a.getOutputStream();
        try {
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(outputStream, StandardCharsets.UTF_8);
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(outputStreamWriter);
                try {
                    bufferedWriter.write(d());
                    bufferedWriter.flush();
                    bufferedWriter.close();
                    outputStreamWriter.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    return a;
                } finally {
                }
            } finally {
            }
        } catch (Throwable th) {
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public String d() {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (Map.Entry entry : this.e.entrySet()) {
            sb.append((String) entry.getKey());
            sb.append("=");
            sb.append((String) entry.getValue());
            if (i < this.e.size() - 1) {
                sb.append("&");
            }
            i++;
        }
        return sb.toString();
    }

    public ht0 e(String str) {
        this.b = str;
        return this;
    }

    public ht0(String str, it0 it0Var) {
        this.e = new LinkedHashMap();
        this.a = str;
        this.d = it0Var;
    }
}
