package defpackage;

import android.os.Bundle;
import defpackage.u5;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class qn2 implements u5.d {
    public static final qn2 n = a().a();
    private final String m;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class a {
        private String a;

        /* synthetic */ a(x53 x53Var) {
        }

        public qn2 a() {
            return new qn2(this.a, null);
        }
    }

    /* synthetic */ qn2(String str, z53 z53Var) {
        this.m = str;
    }

    public static a a() {
        return new a(null);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        String str = this.m;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof qn2) {
            return sp1.a(this.m, ((qn2) obj).m);
        }
        return false;
    }

    public final int hashCode() {
        return sp1.b(this.m);
    }
}
