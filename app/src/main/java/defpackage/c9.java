package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class c9 {
    private final AtomicReference a;

    public c9(Object obj) {
        this.a = new AtomicReference(obj);
    }

    public final boolean a(Object obj, Object obj2) {
        return b9.a(this.a, obj, obj2);
    }

    public final Object b() {
        return this.a.get();
    }
}
