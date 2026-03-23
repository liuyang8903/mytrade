package defpackage;

import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import java.util.LinkedHashSet;
import java.util.Set;
import net.metaquotes.channels.ChatMessage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class q50 {
    public static final b j = new b(null);
    public static final q50 k = new q50(null, false, false, false, 15, null);
    private final mn1 a;
    private final dn1 b;
    private final boolean c;
    private final boolean d;
    private final boolean e;
    private final boolean f;
    private final long g;
    private final long h;
    private final Set i;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        private boolean a;
        private boolean b;
        private boolean e;
        private boolean f;
        private dn1 c = new dn1(null, 1, null);
        private mn1 d = mn1.NOT_REQUIRED;
        private long g = -1;
        private long h = -1;
        private Set i = new LinkedHashSet();

        public final q50 a() {
            Set d;
            long j;
            long j2;
            int i = Build.VERSION.SDK_INT;
            if (i >= 24) {
                d = j10.t0(this.i);
                j = this.g;
                j2 = this.h;
            } else {
                d = sd2.d();
                j = -1;
                j2 = -1;
            }
            return new q50(this.c, this.d, this.a, i >= 23 && this.b, this.e, this.f, j, j2, d);
        }

        public final a b(mn1 mn1Var) {
            v11.e(mn1Var, "networkType");
            this.d = mn1Var;
            this.c = new dn1(null, 1, null);
            return this;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b {
        public /* synthetic */ b(sa0 sa0Var) {
            this();
        }

        private b() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class c {
        private final Uri a;
        private final boolean b;

        public c(Uri uri, boolean z) {
            v11.e(uri, "uri");
            this.a = uri;
            this.b = z;
        }

        public final Uri a() {
            return this.a;
        }

        public final boolean b() {
            return this.b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!v11.a(c.class, obj != null ? obj.getClass() : null)) {
                return false;
            }
            v11.c(obj, "null cannot be cast to non-null type androidx.work.Constraints.ContentUriTrigger");
            c cVar = (c) obj;
            return v11.a(this.a, cVar.a) && this.b == cVar.b;
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + w71.a(this.b);
        }
    }

    public /* synthetic */ q50(mn1 mn1Var, boolean z, boolean z2, boolean z3, int i, sa0 sa0Var) {
        this((i & 1) != 0 ? mn1.NOT_REQUIRED : mn1Var, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? false : z3);
    }

    public final long a() {
        return this.h;
    }

    public final long b() {
        return this.g;
    }

    public final Set c() {
        return this.i;
    }

    public final NetworkRequest d() {
        return this.b.b();
    }

    public final dn1 e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !v11.a(q50.class, obj.getClass())) {
            return false;
        }
        q50 q50Var = (q50) obj;
        if (this.c == q50Var.c && this.d == q50Var.d && this.e == q50Var.e && this.f == q50Var.f && this.g == q50Var.g && this.h == q50Var.h && v11.a(d(), q50Var.d()) && this.a == q50Var.a) {
            return v11.a(this.i, q50Var.i);
        }
        return false;
    }

    public final mn1 f() {
        return this.a;
    }

    public final boolean g() {
        return Build.VERSION.SDK_INT < 24 || !this.i.isEmpty();
    }

    public final boolean h() {
        return this.e;
    }

    public int hashCode() {
        int hashCode = ((((((((this.a.hashCode() * 31) + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31;
        long j2 = this.g;
        int i = (hashCode + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.h;
        int hashCode2 = (((i + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.i.hashCode()) * 31;
        NetworkRequest d = d();
        return hashCode2 + (d != null ? d.hashCode() : 0);
    }

    public final boolean i() {
        return this.c;
    }

    public final boolean j() {
        return this.d;
    }

    public final boolean k() {
        return this.f;
    }

    public String toString() {
        return "Constraints{requiredNetworkType=" + this.a + ", requiresCharging=" + this.c + ", requiresDeviceIdle=" + this.d + ", requiresBatteryNotLow=" + this.e + ", requiresStorageNotLow=" + this.f + ", contentTriggerUpdateDelayMillis=" + this.g + ", contentTriggerMaxDelayMillis=" + this.h + ", contentUriTriggers=" + this.i + ", }";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public q50(mn1 mn1Var, boolean z, boolean z2, boolean z3) {
        this(mn1Var, z, false, z2, z3);
        v11.e(mn1Var, "requiredNetworkType");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public q50(mn1 mn1Var, boolean z, boolean z2, boolean z3, boolean z4) {
        this(mn1Var, z, z2, z3, z4, -1L, 0L, null, 192, null);
        v11.e(mn1Var, "requiredNetworkType");
    }

    public /* synthetic */ q50(mn1 mn1Var, boolean z, boolean z2, boolean z3, boolean z4, long j2, long j3, Set set, int i, sa0 sa0Var) {
        this((i & 1) != 0 ? mn1.NOT_REQUIRED : mn1Var, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? false : z3, (i & 16) != 0 ? false : z4, (i & 32) != 0 ? -1L : j2, (i & 64) != 0 ? -1L : j3, (i & ChatMessage.IS_IMAGE) != 0 ? sd2.d() : set);
    }

    public q50(mn1 mn1Var, boolean z, boolean z2, boolean z3, boolean z4, long j2, long j3, Set set) {
        v11.e(mn1Var, "requiredNetworkType");
        v11.e(set, "contentUriTriggers");
        this.b = new dn1(null, 1, null);
        this.a = mn1Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
        this.f = z4;
        this.g = j2;
        this.h = j3;
        this.i = set;
    }

    public q50(dn1 dn1Var, mn1 mn1Var, boolean z, boolean z2, boolean z3, boolean z4, long j2, long j3, Set set) {
        v11.e(dn1Var, "requiredNetworkRequestCompat");
        v11.e(mn1Var, "requiredNetworkType");
        v11.e(set, "contentUriTriggers");
        this.b = dn1Var;
        this.a = mn1Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
        this.f = z4;
        this.g = j2;
        this.h = j3;
        this.i = set;
    }

    public q50(q50 q50Var) {
        v11.e(q50Var, "other");
        this.c = q50Var.c;
        this.d = q50Var.d;
        this.b = q50Var.b;
        this.a = q50Var.a;
        this.e = q50Var.e;
        this.f = q50Var.f;
        this.i = q50Var.i;
        this.g = q50Var.g;
        this.h = q50Var.h;
    }
}
