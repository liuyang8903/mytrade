package defpackage;

import com.google.android.gms.common.Feature;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class p63 {
    private final c6 a;
    private final Feature b;

    /* synthetic */ p63(c6 c6Var, Feature feature, o63 o63Var) {
        this.a = c6Var;
        this.b = feature;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof p63)) {
            p63 p63Var = (p63) obj;
            if (sp1.a(this.a, p63Var.a) && sp1.a(this.b, p63Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return sp1.b(this.a, this.b);
    }

    public final String toString() {
        return sp1.c(this).a("key", this.a).a("feature", this.b).toString();
    }
}
