package defpackage;

import android.net.NetworkRequest;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class nt1 {
    public static final a b = new a(null);
    private static final String c;
    private final Object a;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        public final String a() {
            return nt1.c;
        }

        private a() {
        }
    }

    static {
        String i = ge1.i("NetworkRequestCompat");
        k61.d(i, "tagWithPrefix(...)");
        c = i;
    }

    public nt1(Object obj) {
        this.a = obj;
    }

    public final NetworkRequest b() {
        return (NetworkRequest) this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof nt1) && k61.a(this.a, ((nt1) obj).a);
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

    public /* synthetic */ nt1(Object obj, int i, qc0 qc0Var) {
        this((i & 1) != 0 ? null : obj);
    }
}
