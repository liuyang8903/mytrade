package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class ln3 extends ho3 {
    private final Context a;
    private final zo3 b;

    ln3(Context context, zo3 zo3Var) {
        if (context == null) {
            throw new NullPointerException("Null context");
        }
        this.a = context;
        this.b = zo3Var;
    }

    @Override // defpackage.ho3
    final Context a() {
        return this.a;
    }

    @Override // defpackage.ho3
    final zo3 b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        zo3 zo3Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof ho3) {
            ho3 ho3Var = (ho3) obj;
            if (this.a.equals(ho3Var.a()) && ((zo3Var = this.b) != null ? zo3Var.equals(ho3Var.b()) : ho3Var.b() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        zo3 zo3Var = this.b;
        return hashCode ^ (zo3Var == null ? 0 : zo3Var.hashCode());
    }

    public final String toString() {
        return "FlagsContext{context=" + this.a.toString() + ", hermeticFileOverrides=" + String.valueOf(this.b) + "}";
    }
}
