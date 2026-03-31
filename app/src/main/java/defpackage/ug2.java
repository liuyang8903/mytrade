package defpackage;

import android.database.SQLException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ug2 {
    public static final void a(vg2 vg2Var, String str) {
        k61.e(vg2Var, "<this>");
        k61.e(str, "sql");
        ci2 l0 = vg2Var.l0(str);
        try {
            l0.k0();
            q9.a(l0, null);
        } finally {
        }
    }

    public static final Void b(int i, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("Error code: " + i);
        if (str != null) {
            sb.append(", message: " + str);
        }
        throw new SQLException(sb.toString());
    }
}
