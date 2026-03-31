package defpackage;

import com.google.android.gms.common.Feature;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class tm3 {
    private final d6 a;
    private final Feature b;

    /* synthetic */ tm3(d6 d6Var, Feature feature, sm3 sm3Var) {
        this.a = d6Var;
        this.b = feature;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof tm3)) {
            tm3 tm3Var = (tm3) obj;
            if (rx1.a(this.a, tm3Var.a) && rx1.a(this.b, tm3Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return rx1.b(this.a, this.b);
    }

    public final String toString() {
        return rx1.c(this).a("key", this.a).a("feature", this.b).toString();
    }
}
