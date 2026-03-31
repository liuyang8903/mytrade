package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class o34 extends k44 {
    private final Context a;
    private final c54 b;

    o34(Context context, c54 c54Var) {
        if (context == null) {
            throw new NullPointerException("Null context");
        }
        this.a = context;
        this.b = c54Var;
    }

    @Override // defpackage.k44
    final Context a() {
        return this.a;
    }

    @Override // defpackage.k44
    final c54 b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        c54 c54Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof k44) {
            k44 k44Var = (k44) obj;
            if (this.a.equals(k44Var.a()) && ((c54Var = this.b) != null ? c54Var.equals(k44Var.b()) : k44Var.b() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        c54 c54Var = this.b;
        return hashCode ^ (c54Var == null ? 0 : c54Var.hashCode());
    }

    public final String toString() {
        return "FlagsContext{context=" + this.a.toString() + ", hermeticFileOverrides=" + String.valueOf(this.b) + "}";
    }
}
