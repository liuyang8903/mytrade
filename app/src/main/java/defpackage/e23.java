package defpackage;

import android.graphics.Rect;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class e23 {
    private final hg a;

    public e23(hg hgVar) {
        v11.e(hgVar, "_bounds");
        this.a = hgVar;
    }

    public final Rect a() {
        return this.a.f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !v11.a(e23.class, obj.getClass())) {
            return false;
        }
        return v11.a(this.a, ((e23) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "WindowMetrics { bounds: " + a() + " }";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e23(Rect rect) {
        this(new hg(rect));
        v11.e(rect, "bounds");
    }
}
