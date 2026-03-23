package defpackage;

import defpackage.ja;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class k00 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static abstract class a {
        public abstract k00 a();

        public abstract a b(v4 v4Var);

        public abstract a c(b bVar);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public enum b {
        UNKNOWN(0),
        ANDROID_FIREBASE(23);

        private final int m;

        b(int i) {
            this.m = i;
        }
    }

    public static a a() {
        return new ja.b();
    }

    public abstract v4 b();

    public abstract b c();
}
