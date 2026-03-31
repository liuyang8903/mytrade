package defpackage;

import android.net.Uri;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class j44 {
    final String a;
    final Uri b;
    final String c;
    final String d;
    final boolean e;
    final boolean f;
    final boolean g;
    final boolean h;

    private j44(String str, Uri uri, String str2, String str3, boolean z, boolean z2, boolean z3, boolean z4, z44 z44Var) {
        this.a = null;
        this.b = uri;
        this.c = "";
        this.d = "";
        this.e = z;
        this.f = false;
        this.g = z3;
        this.h = false;
    }

    public final j44 a() {
        return new j44(null, this.b, this.c, this.d, this.e, false, true, false, null);
    }

    public final j44 b() {
        if (this.c.isEmpty()) {
            return new j44(null, this.b, this.c, this.d, true, false, this.g, false, null);
        }
        throw new IllegalStateException("Cannot set GServices prefix and skip GServices");
    }

    public final t44 c(String str, double d) {
        return new h44(this, "measurement.test.double_flag", Double.valueOf(-3.0d), true);
    }

    public final t44 d(String str, long j) {
        return new f44(this, str, Long.valueOf(j), true);
    }

    public final t44 e(String str, String str2) {
        return new i44(this, str, str2, true);
    }

    public final t44 f(String str, boolean z) {
        return new g44(this, str, Boolean.valueOf(z), true);
    }

    public j44(Uri uri) {
        this(null, uri, "", "", false, false, false, false, null);
    }
}
