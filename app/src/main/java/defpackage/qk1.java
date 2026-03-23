package defpackage;

import android.net.Uri;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class qk1 {
    private final Uri a;
    private final String b;
    private final String c;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public static final C0170a d = new C0170a(null);
        private Uri a;
        private String b;
        private String c;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: qk1$a$a, reason: collision with other inner class name */
        public static final class C0170a {
            public /* synthetic */ C0170a(sa0 sa0Var) {
                this();
            }

            public final a a(Uri uri) {
                v11.e(uri, "uri");
                a aVar = new a(null);
                aVar.c(uri);
                return aVar;
            }

            private C0170a() {
            }
        }

        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        public static final a b(Uri uri) {
            return d.a(uri);
        }

        public final qk1 a() {
            return new qk1(this.a, this.b, this.c);
        }

        public final a c(Uri uri) {
            v11.e(uri, "uri");
            this.a = uri;
            return this;
        }

        private a() {
        }
    }

    public qk1(Uri uri, String str, String str2) {
        this.a = uri;
        this.b = str;
        this.c = str2;
    }

    public String a() {
        return this.b;
    }

    public String b() {
        return this.c;
    }

    public Uri c() {
        return this.a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("NavDeepLinkRequest");
        sb.append("{");
        if (c() != null) {
            sb.append(" uri=");
            sb.append(String.valueOf(c()));
        }
        if (a() != null) {
            sb.append(" action=");
            sb.append(a());
        }
        if (b() != null) {
            sb.append(" mimetype=");
            sb.append(b());
        }
        sb.append(" }");
        String sb2 = sb.toString();
        v11.d(sb2, "toString(...)");
        return sb2;
    }
}
