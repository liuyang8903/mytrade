package net.metaquotes.channels;

import defpackage.k61;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public interface d extends h {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a implements d {
        public static final a a = new a();

        private a() {
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof a);
        }

        public int hashCode() {
            return 1203313386;
        }

        public String toString() {
            return "AccessDenied";
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b implements d {
        private final String a;
        private final String b;

        public b(String str, String str2) {
            k61.e(str, "field");
            k61.e(str2, "message");
            this.a = str;
            this.b = str2;
        }

        public final String a() {
            return this.a;
        }

        public final String b() {
            return this.b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return k61.a(this.a, bVar.a) && k61.a(this.b, bVar.b);
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }

        public String toString() {
            return "FieldError(field=" + this.a + ", message=" + this.b + ")";
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class c implements d {
        public static final c a = new c();

        private c() {
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof c);
        }

        public int hashCode() {
            return 1849274126;
        }

        public String toString() {
            return "Forbidden";
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    /* renamed from: net.metaquotes.channels.d$d, reason: collision with other inner class name */
    public static final class C0117d implements d {
        public static final C0117d a = new C0117d();

        private C0117d() {
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof C0117d);
        }

        public int hashCode() {
            return -948745760;
        }

        public String toString() {
            return "InternalError";
        }
    }
}
