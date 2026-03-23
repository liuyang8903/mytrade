package defpackage;

import android.net.NetworkRequest;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class dn1 {
    public static final a b = new a(null);
    private static final String c;
    private final Object a;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        public final String a() {
            return dn1.c;
        }

        private a() {
        }
    }

    static {
        String i = e91.i("NetworkRequestCompat");
        v11.d(i, "tagWithPrefix(\"NetworkRequestCompat\")");
        c = i;
    }

    public dn1(Object obj) {
        this.a = obj;
    }

    public final NetworkRequest b() {
        return (NetworkRequest) this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dn1) && v11.a(this.a, ((dn1) obj).a);
    }

    public int hashCode() {
        Object obj = this.a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        return "NetworkRequestCompat(wrapped=" + this.a + ')';
    }

    public /* synthetic */ dn1(Object obj, int i, sa0 sa0Var) {
        this((i & 1) != 0 ? null : obj);
    }
}
