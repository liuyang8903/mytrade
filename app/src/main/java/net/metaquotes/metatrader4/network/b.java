package net.metaquotes.metatrader4.network;

import defpackage.ae0;
import defpackage.al;
import defpackage.g52;
import defpackage.l80;
import defpackage.mk2;
import defpackage.n70;
import defpackage.nh;
import defpackage.oo2;
import defpackage.qu2;
import defpackage.s70;
import defpackage.sa0;
import defpackage.v00;
import defpackage.v11;
import defpackage.vw0;
import defpackage.w11;
import defpackage.yi2;
import defpackage.zr0;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;
import net.metaquotes.metatrader4.network.c;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class b {
    public static final a a = new a(null);

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    /* renamed from: net.metaquotes.metatrader4.network.b$b, reason: collision with other inner class name */
    static final class C0137b extends mk2 implements zr0 {
        int q;
        final /* synthetic */ String r;
        final /* synthetic */ String s;
        final /* synthetic */ String t;
        final /* synthetic */ String u;
        final /* synthetic */ b v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0137b(String str, String str2, String str3, String str4, b bVar, n70 n70Var) {
            super(2, n70Var);
            this.r = str;
            this.s = str2;
            this.t = str3;
            this.u = str4;
            this.v = bVar;
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(l80 l80Var, n70 n70Var) {
            return ((C0137b) s(l80Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            return new C0137b(this.r, this.s, this.t, this.u, this.v, n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            w11.c();
            if (this.q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g52.b(obj);
            URLConnection openConnection = new URL(this.r).openConnection();
            v11.c(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
            httpURLConnection.setConnectTimeout(60000);
            httpURLConnection.setRequestMethod(this.s);
            String str = this.t;
            if (str != null && !yi2.O(str)) {
                httpURLConnection.setRequestProperty("User-Agent", vw0.d(this.t));
            }
            httpURLConnection.setDoInput(true);
            String c = new s70().c();
            if (c != null && !yi2.O(c)) {
                httpURLConnection.setRequestProperty("Cookie", vw0.d(c));
            }
            String str2 = this.u;
            if (str2 != null && !yi2.O(str2)) {
                OutputStream outputStream = httpURLConnection.getOutputStream();
                String str3 = this.u;
                try {
                    OutputStreamWriter outputStreamWriter = new OutputStreamWriter(outputStream);
                    try {
                        BufferedWriter bufferedWriter = new BufferedWriter(outputStreamWriter);
                        try {
                            bufferedWriter.write(str3);
                            bufferedWriter.flush();
                            qu2 qu2Var = qu2.a;
                            v00.a(bufferedWriter, null);
                            v00.a(outputStreamWriter, null);
                            v00.a(outputStream, null);
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
            }
            if (httpURLConnection.getResponseCode() == 200) {
                String d = this.v.d(httpURLConnection.getInputStream());
                Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                v11.d(headerFields, "getHeaderFields(...)");
                return new c.b(d, headerFields);
            }
            int responseCode = httpURLConnection.getResponseCode();
            String d2 = this.v.d(httpURLConnection.getErrorStream());
            Map<String, List<String>> headerFields2 = httpURLConnection.getHeaderFields();
            v11.d(headerFields2, "getHeaderFields(...)");
            return new c.a(responseCode, d2, headerFields2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String d(InputStream inputStream) {
        String h = inputStream != null ? oo2.h(new BufferedReader(new InputStreamReader(inputStream, al.b), 8192)) : null;
        if (h == null || h.length() == 0) {
            return null;
        }
        return h;
    }

    private final Object e(String str, String str2, String str3, String str4, n70 n70Var) {
        return nh.c(ae0.b(), new C0137b(str2, str, str4, str3, this, null), n70Var);
    }

    public final Object b(String str, String str2, n70 n70Var) {
        return e("GET", str, null, str2, n70Var);
    }

    public final Object c(String str, String str2, String str3, n70 n70Var) {
        return e("POST", str, str2, str3, n70Var);
    }
}
