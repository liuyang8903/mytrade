package defpackage;

import java.util.Set;
import java.util.UUID;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class vh3 {
    public static final a m = new a(null);
    private final UUID a;
    private final c b;
    private final Set c;
    private final androidx.work.b d;
    private final androidx.work.b e;
    private final int f;
    private final int g;
    private final x60 h;
    private final long i;
    private final b j;
    private final long k;
    private final int l;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b {
        private final long a;
        private final long b;

        public b(long j, long j2) {
            this.a = j;
            this.b = j2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && k61.a(b.class, obj.getClass())) {
                b bVar = (b) obj;
                if (bVar.a == this.a && bVar.b == this.b) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (ar0.a(this.a) * 31) + ar0.a(this.b);
        }

        public String toString() {
            return "PeriodicityInfo{repeatIntervalMillis=" + this.a + ", flexIntervalMillis=" + this.b + '}';
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class c {
        public static final c m = new c("ENQUEUED", 0);
        public static final c n = new c("RUNNING", 1);
        public static final c o = new c("SUCCEEDED", 2);
        public static final c p = new c("FAILED", 3);
        public static final c q = new c("BLOCKED", 4);
        public static final c r = new c("CANCELLED", 5);
        private static final /* synthetic */ c[] s;
        private static final /* synthetic */ ll0 t;

        static {
            c[] d = d();
            s = d;
            t = ml0.a(d);
        }

        private c(String str, int i) {
        }

        private static final /* synthetic */ c[] d() {
            return new c[]{m, n, o, p, q, r};
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) s.clone();
        }

        public final boolean e() {
            return this == o || this == p || this == r;
        }
    }

    public vh3(UUID uuid, c cVar, Set set, androidx.work.b bVar, androidx.work.b bVar2, int i, int i2, x60 x60Var, long j, b bVar3, long j2, int i3) {
        k61.e(uuid, "id");
        k61.e(cVar, "state");
        k61.e(set, "tags");
        k61.e(bVar, "outputData");
        k61.e(bVar2, "progress");
        k61.e(x60Var, "constraints");
        this.a = uuid;
        this.b = cVar;
        this.c = set;
        this.d = bVar;
        this.e = bVar2;
        this.f = i;
        this.g = i2;
        this.h = x60Var;
        this.i = j;
        this.j = bVar3;
        this.k = j2;
        this.l = i3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !k61.a(vh3.class, obj.getClass())) {
            return false;
        }
        vh3 vh3Var = (vh3) obj;
        if (this.f == vh3Var.f && this.g == vh3Var.g && k61.a(this.a, vh3Var.a) && this.b == vh3Var.b && k61.a(this.d, vh3Var.d) && k61.a(this.h, vh3Var.h) && this.i == vh3Var.i && k61.a(this.j, vh3Var.j) && this.k == vh3Var.k && this.l == vh3Var.l && k61.a(this.c, vh3Var.c)) {
            return k61.a(this.e, vh3Var.e);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((((((((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.d.hashCode()) * 31) + this.c.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f) * 31) + this.g) * 31) + this.h.hashCode()) * 31) + ar0.a(this.i)) * 31;
        b bVar = this.j;
        return ((((hashCode + (bVar != null ? bVar.hashCode() : 0)) * 31) + ar0.a(this.k)) * 31) + this.l;
    }

    public String toString() {
        return "WorkInfo{id='" + this.a + "', state=" + this.b + ", outputData=" + this.d + ", tags=" + this.c + ", progress=" + this.e + ", runAttemptCount=" + this.f + ", generation=" + this.g + ", constraints=" + this.h + ", initialDelayMillis=" + this.i + ", periodicityInfo=" + this.j + ", nextScheduleTimeMillis=" + this.k + "}, stopReason=" + this.l;
    }
}
