package defpackage;

import android.net.Uri;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class go3 {
    final String a;
    final Uri b;
    final String c;
    final String d;
    final boolean e;
    final boolean f;
    final boolean g;
    final boolean h;

    private go3(String str, Uri uri, String str2, String str3, boolean z, boolean z2, boolean z3, boolean z4, wo3 wo3Var) {
        this.a = null;
        this.b = uri;
        this.c = "";
        this.d = "";
        this.e = z;
        this.f = false;
        this.g = z3;
        this.h = false;
    }

    public final go3 a() {
        return new go3(null, this.b, this.c, this.d, this.e, false, true, false, null);
    }

    public final go3 b() {
        if (this.c.isEmpty()) {
            return new go3(null, this.b, this.c, this.d, true, false, this.g, false, null);
        }
        throw new IllegalStateException("Cannot set GServices prefix and skip GServices");
    }

    public final qo3 c(String str, double d) {
        return new eo3(this, "measurement.test.double_flag", Double.valueOf(-3.0d), true);
    }

    public final qo3 d(String str, long j) {
        return new co3(this, str, Long.valueOf(j), true);
    }

    public final qo3 e(String str, String str2) {
        return new fo3(this, str, str2, true);
    }

    public final qo3 f(String str, boolean z) {
        return new do3(this, str, Boolean.valueOf(z), true);
    }

    public go3(Uri uri) {
        this(null, uri, "", "", false, false, false, false, null);
    }
}
