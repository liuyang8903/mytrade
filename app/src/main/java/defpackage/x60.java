package defpackage;

import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import java.util.LinkedHashSet;
import java.util.Set;
import net.metaquotes.channels.ChatMessage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class x60 {
    public static final b j = new b(null);
    public static final x60 k = new x60(null, false, false, false, 15, null);
    private final yt1 a;
    private final nt1 b;
    private final boolean c;
    private final boolean d;
    private final boolean e;
    private final boolean f;
    private final long g;
    private final long h;
    private final Set i;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        private boolean a;
        private boolean b;
        private boolean e;
        private boolean f;
        private nt1 c = new nt1(null, 1, null);
        private yt1 d = yt1.m;
        private long g = -1;
        private long h = -1;
        private Set i = new LinkedHashSet();

        public final x60 a() {
            Set d;
            long j;
            long j2;
            if (Build.VERSION.SDK_INT >= 24) {
                d = j20.A0(this.i);
                j = this.g;
                j2 = this.h;
            } else {
                d = uo2.d();
                j = -1;
                j2 = -1;
            }
            return new x60(this.c, this.d, this.a, this.b, this.e, this.f, j, j2, d);
        }

        public final a b(yt1 yt1Var) {
            k61.e(yt1Var, "networkType");
            this.d = yt1Var;
            this.c = new nt1(null, 1, null);
            return this;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b {
        public /* synthetic */ b(qc0 qc0Var) {
            this();
        }

        private b() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class c {
        private final Uri a;
        private final boolean b;

        public c(Uri uri, boolean z) {
            k61.e(uri, "uri");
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
            if (!k61.a(c.class, obj != null ? obj.getClass() : null)) {
                return false;
            }
            k61.c(obj, "null cannot be cast to non-null type androidx.work.Constraints.ContentUriTrigger");
            c cVar = (c) obj;
            return k61.a(this.a, cVar.a) && this.b == cVar.b;
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + zc1.a(this.b);
        }
    }

    public /* synthetic */ x60(yt1 yt1Var, boolean z, boolean z2, boolean z3, int i, qc0 qc0Var) {
        this((i & 1) != 0 ? yt1.m : yt1Var, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? false : z3);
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

    public final nt1 e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !k61.a(x60.class, obj.getClass())) {
            return false;
        }
        x60 x60Var = (x60) obj;
        if (this.c == x60Var.c && this.d == x60Var.d && this.e == x60Var.e && this.f == x60Var.f && this.g == x60Var.g && this.h == x60Var.h && k61.a(d(), x60Var.d()) && this.a == x60Var.a) {
            return k61.a(this.i, x60Var.i);
        }
        return false;
    }

    public final yt1 f() {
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
    public x60(yt1 yt1Var, boolean z, boolean z2, boolean z3) {
        this(yt1Var, z, false, z2, z3);
        k61.e(yt1Var, "requiredNetworkType");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public x60(yt1 yt1Var, boolean z, boolean z2, boolean z3, boolean z4) {
        this(yt1Var, z, z2, z3, z4, -1L, 0L, null, 192, null);
        k61.e(yt1Var, "requiredNetworkType");
    }

    public /* synthetic */ x60(yt1 yt1Var, boolean z, boolean z2, boolean z3, boolean z4, long j2, long j3, Set set, int i, qc0 qc0Var) {
        this((i & 1) != 0 ? yt1.m : yt1Var, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? false : z3, (i & 16) != 0 ? false : z4, (i & 32) != 0 ? -1L : j2, (i & 64) != 0 ? -1L : j3, (i & ChatMessage.IS_IMAGE) != 0 ? uo2.d() : set);
    }

    public x60(yt1 yt1Var, boolean z, boolean z2, boolean z3, boolean z4, long j2, long j3, Set set) {
        k61.e(yt1Var, "requiredNetworkType");
        k61.e(set, "contentUriTriggers");
        this.b = new nt1(null, 1, null);
        this.a = yt1Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
        this.f = z4;
        this.g = j2;
        this.h = j3;
        this.i = set;
    }

    public x60(nt1 nt1Var, yt1 yt1Var, boolean z, boolean z2, boolean z3, boolean z4, long j2, long j3, Set set) {
        k61.e(nt1Var, "requiredNetworkRequestCompat");
        k61.e(yt1Var, "requiredNetworkType");
        k61.e(set, "contentUriTriggers");
        this.b = nt1Var;
        this.a = yt1Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
        this.f = z4;
        this.g = j2;
        this.h = j3;
        this.i = set;
    }

    public x60(x60 x60Var) {
        k61.e(x60Var, "other");
        this.c = x60Var.c;
        this.d = x60Var.d;
        this.b = x60Var.b;
        this.a = x60Var.a;
        this.e = x60Var.e;
        this.f = x60Var.f;
        this.i = x60Var.i;
        this.g = x60Var.g;
        this.h = x60Var.h;
    }
}
