package defpackage;

import android.net.Uri;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class yq1 {
    private final Uri a;
    private final String b;
    private final String c;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public static final C0202a d = new C0202a(null);
        private Uri a;
        private String b;
        private String c;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: yq1$a$a, reason: collision with other inner class name */
        public static final class C0202a {
            public /* synthetic */ C0202a(qc0 qc0Var) {
                this();
            }

            public final a a(Uri uri) {
                k61.e(uri, "uri");
                a aVar = new a(null);
                aVar.c(uri);
                return aVar;
            }

            private C0202a() {
            }
        }

        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        public static final a b(Uri uri) {
            return d.a(uri);
        }

        public final yq1 a() {
            return new yq1(this.a, this.b, this.c);
        }

        public final a c(Uri uri) {
            k61.e(uri, "uri");
            this.a = uri;
            return this;
        }

        private a() {
        }
    }

    public yq1(Uri uri, String str, String str2) {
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
        k61.d(sb2, "toString(...)");
        return sb2;
    }
}
