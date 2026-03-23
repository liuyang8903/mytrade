package defpackage;

import defpackage.b52;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class g52 {
    public static final Object a(Throwable th) {
        v11.e(th, "exception");
        return new b52.b(th);
    }

    public static final void b(Object obj) {
        if (obj instanceof b52.b) {
            throw ((b52.b) obj).m;
        }
    }
}
