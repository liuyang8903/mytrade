package defpackage;

import android.content.res.Configuration;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ci1 {
    private final boolean a;
    private Configuration b;

    public ci1(boolean z) {
        this.a = z;
    }

    public final boolean a() {
        return this.a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ci1(boolean z, Configuration configuration) {
        this(z);
        v11.e(configuration, "newConfig");
        this.b = configuration;
    }
}
