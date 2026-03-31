package defpackage;

import android.os.Bundle;
import defpackage.v5;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class tz2 implements v5.d {
    public static final tz2 n = a().a();
    private final String m;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class a {
        private String a;

        /* synthetic */ a(bm3 bm3Var) {
        }

        public tz2 a() {
            return new tz2(this.a, null);
        }
    }

    /* synthetic */ tz2(String str, dm3 dm3Var) {
        this.m = str;
    }

    public static a a() {
        return new a(null);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        String str = this.m;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof tz2) {
            return rx1.a(this.m, ((tz2) obj).m);
        }
        return false;
    }

    public final int hashCode() {
        return rx1.b(this.m);
    }
}
