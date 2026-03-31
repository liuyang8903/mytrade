package net.metaquotes.metatrader4.network;

import defpackage.ai;
import defpackage.b83;
import defpackage.bf2;
import defpackage.bw0;
import defpackage.dg0;
import defpackage.i11;
import defpackage.k61;
import defpackage.l61;
import defpackage.nw2;
import defpackage.q10;
import defpackage.qc0;
import defpackage.s03;
import defpackage.s80;
import defpackage.sl;
import defpackage.vu2;
import defpackage.w90;
import defpackage.x80;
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
import okio.Segment;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class b {
    public static final a a = new a(null);

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    /* renamed from: net.metaquotes.metatrader4.network.b$b, reason: collision with other inner class name */
    static final class C0127b extends nw2 implements bw0 {
        int n;
        final /* synthetic */ String o;
        final /* synthetic */ String p;
        final /* synthetic */ String q;
        final /* synthetic */ String r;
        final /* synthetic */ b s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0127b(String str, String str2, String str3, String str4, b bVar, s80 s80Var) {
            super(2, s80Var);
            this.o = str;
            this.p = str2;
            this.q = str3;
            this.r = str4;
            this.s = bVar;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return new C0127b(this.o, this.p, this.q, this.r, this.s, s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            l61.e();
            if (this.n != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bf2.b(obj);
            URLConnection openConnection = new URL(this.o).openConnection();
            k61.c(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
            httpURLConnection.setConnectTimeout(60000);
            httpURLConnection.setRequestMethod(this.p);
            String str = this.q;
            if (str != null && !vu2.W(str)) {
                httpURLConnection.setRequestProperty("User-Agent", i11.d(this.q));
            }
            httpURLConnection.setDoInput(true);
            String c = new x80().c();
            if (c != null && !vu2.W(c)) {
                httpURLConnection.setRequestProperty("Cookie", i11.d(c));
            }
            String str2 = this.r;
            if (str2 != null && !vu2.W(str2)) {
                OutputStream outputStream = httpURLConnection.getOutputStream();
                String str3 = this.r;
                try {
                    OutputStreamWriter outputStreamWriter = new OutputStreamWriter(outputStream);
                    try {
                        BufferedWriter bufferedWriter = new BufferedWriter(outputStreamWriter);
                        try {
                            bufferedWriter.write(str3);
                            bufferedWriter.flush();
                            b83 b83Var = b83.a;
                            q10.a(bufferedWriter, null);
                            q10.a(outputStreamWriter, null);
                            q10.a(outputStream, null);
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
            }
            if (httpURLConnection.getResponseCode() == 200) {
                String d = this.s.d(httpURLConnection.getInputStream());
                Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                k61.d(headerFields, "getHeaderFields(...)");
                return new c.b(d, headerFields);
            }
            int responseCode = httpURLConnection.getResponseCode();
            String d2 = this.s.d(httpURLConnection.getErrorStream());
            Map<String, List<String>> headerFields2 = httpURLConnection.getHeaderFields();
            k61.d(headerFields2, "getHeaderFields(...)");
            return new c.a(responseCode, d2, headerFields2);
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((C0127b) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String d(InputStream inputStream) {
        String h = inputStream != null ? s03.h(new BufferedReader(new InputStreamReader(inputStream, sl.b), Segment.SIZE)) : null;
        if (h == null || h.length() == 0) {
            return null;
        }
        return h;
    }

    private final Object e(String str, String str2, String str3, String str4, s80 s80Var) {
        return ai.e(dg0.b(), new C0127b(str2, str, str4, str3, this, null), s80Var);
    }

    public final Object b(String str, String str2, s80 s80Var) {
        return e("GET", str, null, str2, s80Var);
    }

    public final Object c(String str, String str2, String str3, s80 s80Var) {
        return e("POST", str, str2, str3, s80Var);
    }
}
