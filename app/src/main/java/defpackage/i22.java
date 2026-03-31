package defpackage;

import android.content.res.Configuration;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class i22 {
    private final boolean a;
    private Configuration b;

    public i22(boolean z) {
        this.a = z;
    }

    public final boolean a() {
        return this.a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public i22(boolean z, Configuration configuration) {
        this(z);
        k61.e(configuration, "newConfig");
        this.b = configuration;
    }
}
