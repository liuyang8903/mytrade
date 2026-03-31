package defpackage;

import android.util.Base64;
import defpackage.ib;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class p43 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static abstract class a {
        public abstract p43 a();

        public abstract a b(String str);

        public abstract a c(byte[] bArr);

        public abstract a d(e62 e62Var);
    }

    public static a a() {
        return new ib.b().d(e62.DEFAULT);
    }

    public abstract String b();

    public abstract byte[] c();

    public abstract e62 d();

    public boolean e() {
        return c() != null;
    }

    public p43 f(e62 e62Var) {
        return a().b(b()).d(e62Var).c(c()).a();
    }

    public final String toString() {
        return String.format("TransportContext(%s, %s, %s)", b(), d(), c() == null ? "" : Base64.encodeToString(c(), 2));
    }
}
