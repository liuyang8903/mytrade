package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class at3 {
    private final String a;
    private final rs3 b;
    private rs3 c;

    /* synthetic */ at3(String str, vs3 vs3Var) {
        rs3 rs3Var = new rs3(null);
        this.b = rs3Var;
        this.c = rs3Var;
        str.getClass();
        this.a = str;
    }

    public final at3 a(String str, int i) {
        String valueOf = String.valueOf(i);
        js3 js3Var = new js3(null);
        this.c.c = js3Var;
        this.c = js3Var;
        js3Var.b = valueOf;
        js3Var.a = "errorCode";
        return this;
    }

    public final at3 b(String str, Object obj) {
        rs3 rs3Var = new rs3(null);
        this.c.c = rs3Var;
        this.c = rs3Var;
        rs3Var.b = obj;
        rs3Var.a = str;
        return this;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.a);
        sb.append('{');
        rs3 rs3Var = this.b.c;
        String str = "";
        while (rs3Var != null) {
            Object obj = rs3Var.b;
            sb.append(str);
            String str2 = rs3Var.a;
            if (str2 != null) {
                sb.append(str2);
                sb.append('=');
            }
            if (obj == null || !obj.getClass().isArray()) {
                sb.append(obj);
            } else {
                sb.append((CharSequence) Arrays.deepToString(new Object[]{obj}), 1, r3.length() - 1);
            }
            rs3Var = rs3Var.c;
            str = ", ";
        }
        sb.append('}');
        return sb.toString();
    }
}
