package defpackage;

import android.graphics.Rect;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ig3 {
    private final pg a;

    public ig3(pg pgVar) {
        k61.e(pgVar, "_bounds");
        this.a = pgVar;
    }

    public final Rect a() {
        return this.a.f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !k61.a(ig3.class, obj.getClass())) {
            return false;
        }
        return k61.a(this.a, ((ig3) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "WindowMetrics { bounds: " + a() + " }";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ig3(Rect rect) {
        this(new pg(rect));
        k61.e(rect, "bounds");
    }
}
