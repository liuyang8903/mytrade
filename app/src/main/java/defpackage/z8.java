package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class z8 {
    private final AtomicReference a;

    public z8(Object obj) {
        this.a = new AtomicReference(obj);
    }

    public final boolean a(Object obj, Object obj2) {
        return y8.a(this.a, obj, obj2);
    }

    public final Object b() {
        return this.a.get();
    }
}
