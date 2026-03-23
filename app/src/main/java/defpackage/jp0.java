package defpackage;

import java.io.BufferedWriter;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class jp0 {
    private final String a;
    private String b;
    private String c;
    private final kp0 d;
    private final Map e;

    public jp0(String str) {
        this(str, new lp0());
    }

    public jp0 a(String str, int i) {
        return b(str, String.valueOf(i));
    }

    public jp0 b(String str, String str2) {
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
        a.setRequestProperty("Content-Type", sw0.e("application/x-www-form-urlencoded"));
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

    public jp0 e(String str) {
        this.b = str;
        return this;
    }

    public jp0(String str, kp0 kp0Var) {
        this.e = new LinkedHashMap();
        this.a = str;
        this.d = kp0Var;
    }
}
