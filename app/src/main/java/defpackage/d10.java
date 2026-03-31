package defpackage;

import defpackage.oa;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class d10 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static abstract class a {
        public abstract d10 a();

        public abstract a b(q4 q4Var);

        public abstract a c(b bVar);
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public enum b {
        UNKNOWN(0),
        ANDROID_FIREBASE(23);

        private final int m;

        b(int i) {
            this.m = i;
        }
    }

    public static a a() {
        return new oa.b();
    }

    public abstract q4 b();

    public abstract b c();
}
