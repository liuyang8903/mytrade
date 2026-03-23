package defpackage;

import java.util.Set;
import java.util.UUID;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class z23 {
    public static final a m = new a(null);
    private final UUID a;
    private final c b;
    private final Set c;
    private final androidx.work.b d;
    private final androidx.work.b e;
    private final int f;
    private final int g;
    private final q50 h;
    private final long i;
    private final b j;
    private final long k;
    private final int l;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
            if (obj != null && v11.a(b.class, obj.getClass())) {
                b bVar = (b) obj;
                if (bVar.a == this.a && bVar.b == this.b) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (y23.a(this.a) * 31) + y23.a(this.b);
        }

        public String toString() {
            return "PeriodicityInfo{repeatIntervalMillis=" + this.a + ", flexIntervalMillis=" + this.b + '}';
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public enum c {
        ENQUEUED,
        RUNNING,
        SUCCEEDED,
        FAILED,
        BLOCKED,
        CANCELLED;

        public final boolean b() {
            return this == SUCCEEDED || this == FAILED || this == CANCELLED;
        }
    }

    public z23(UUID uuid, c cVar, Set set, androidx.work.b bVar, androidx.work.b bVar2, int i, int i2, q50 q50Var, long j, b bVar3, long j2, int i3) {
        v11.e(uuid, "id");
        v11.e(cVar, "state");
        v11.e(set, "tags");
        v11.e(bVar, "outputData");
        v11.e(bVar2, "progress");
        v11.e(q50Var, "constraints");
        this.a = uuid;
        this.b = cVar;
        this.c = set;
        this.d = bVar;
        this.e = bVar2;
        this.f = i;
        this.g = i2;
        this.h = q50Var;
        this.i = j;
        this.j = bVar3;
        this.k = j2;
        this.l = i3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !v11.a(z23.class, obj.getClass())) {
            return false;
        }
        z23 z23Var = (z23) obj;
        if (this.f == z23Var.f && this.g == z23Var.g && v11.a(this.a, z23Var.a) && this.b == z23Var.b && v11.a(this.d, z23Var.d) && v11.a(this.h, z23Var.h) && this.i == z23Var.i && v11.a(this.j, z23Var.j) && this.k == z23Var.k && this.l == z23Var.l && v11.a(this.c, z23Var.c)) {
            return v11.a(this.e, z23Var.e);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((((((((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.d.hashCode()) * 31) + this.c.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f) * 31) + this.g) * 31) + this.h.hashCode()) * 31) + y23.a(this.i)) * 31;
        b bVar = this.j;
        return ((((hashCode + (bVar != null ? bVar.hashCode() : 0)) * 31) + y23.a(this.k)) * 31) + this.l;
    }

    public String toString() {
        return "WorkInfo{id='" + this.a + "', state=" + this.b + ", outputData=" + this.d + ", tags=" + this.c + ", progress=" + this.e + ", runAttemptCount=" + this.f + ", generation=" + this.g + ", constraints=" + this.h + ", initialDelayMillis=" + this.i + ", periodicityInfo=" + this.j + ", nextScheduleTimeMillis=" + this.k + "}, stopReason=" + this.l;
    }
}
