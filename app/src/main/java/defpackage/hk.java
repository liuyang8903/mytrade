package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class hk implements cm0 {
    private final Context a;

    public hk(Context context) {
        this.a = context;
    }

    @Override // defpackage.cm0
    public String a() {
        return ji2.p(this.a).toString();
    }

    @Override // defpackage.cm0
    public String b() {
        if (!"mounted".equals(ji2.g())) {
            return null;
        }
        StringBuilder h = ji2.h();
        if (!ji2.a(h, "community") || !ji2.a(h, "attaches")) {
            return null;
        }
        h.append("/");
        return h.toString();
    }

    @Override // defpackage.cm0
    public String c() {
        if (!"mounted".equals(ji2.g())) {
            return null;
        }
        StringBuilder h = ji2.h();
        if (!ji2.a(h, "community")) {
            return null;
        }
        h.append("/");
        return h.toString();
    }
}
