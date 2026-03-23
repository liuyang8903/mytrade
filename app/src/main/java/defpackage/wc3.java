package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class wc3 {
    private final String a;
    private final nc3 b;
    private nc3 c;

    /* synthetic */ wc3(String str, rc3 rc3Var) {
        nc3 nc3Var = new nc3(null);
        this.b = nc3Var;
        this.c = nc3Var;
        str.getClass();
        this.a = str;
    }

    public final wc3 a(String str, int i) {
        String valueOf = String.valueOf(i);
        fc3 fc3Var = new fc3(null);
        this.c.c = fc3Var;
        this.c = fc3Var;
        fc3Var.b = valueOf;
        fc3Var.a = "errorCode";
        return this;
    }

    public final wc3 b(String str, Object obj) {
        nc3 nc3Var = new nc3(null);
        this.c.c = nc3Var;
        this.c = nc3Var;
        nc3Var.b = obj;
        nc3Var.a = str;
        return this;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.a);
        sb.append('{');
        nc3 nc3Var = this.b.c;
        String str = "";
        while (nc3Var != null) {
            Object obj = nc3Var.b;
            sb.append(str);
            String str2 = nc3Var.a;
            if (str2 != null) {
                sb.append(str2);
                sb.append('=');
            }
            if (obj == null || !obj.getClass().isArray()) {
                sb.append(obj);
            } else {
                sb.append((CharSequence) Arrays.deepToString(new Object[]{obj}), 1, r3.length() - 1);
            }
            nc3Var = nc3Var.c;
            str = ", ";
        }
        sb.append('}');
        return sb.toString();
    }
}
