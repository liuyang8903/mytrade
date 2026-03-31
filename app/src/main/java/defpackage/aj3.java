package defpackage;

import defpackage.vh3;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import net.metaquotes.channels.ChatMessage;
import okio.Segment;
import okio.internal.Buffer;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class aj3 {
    private static final String A;
    public static final kw0 B;
    public static final a z = new a(null);
    public final String a;
    public vh3.c b;
    public String c;
    public String d;
    public androidx.work.b e;
    public androidx.work.b f;
    public long g;
    public long h;
    public long i;
    public x60 j;
    public int k;
    public sb l;
    public long m;
    public long n;
    public long o;
    public long p;
    public boolean q;
    public j02 r;
    private int s;
    private final int t;
    private long u;
    private int v;
    private final int w;
    private String x;
    private Boolean y;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        public final long a(boolean z, int i, sb sbVar, long j, long j2, int i2, boolean z2, long j3, long j4, long j5, long j6) {
            k61.e(sbVar, "backoffPolicy");
            if (j6 != Long.MAX_VALUE && z2) {
                return i2 == 0 ? j6 : jc2.b(j6, 900000 + j2);
            }
            if (z) {
                return jc2.d(sbVar == sb.n ? j * i : (long) Math.scalb(j, i - 1), 18000000L) + j2;
            }
            if (z2) {
                long j7 = i2 == 0 ? j2 + j3 : j2 + j5;
                return (j4 == j5 || i2 != 0) ? j7 : j7 + (j5 - j4);
            }
            if (j2 == -1) {
                return Long.MAX_VALUE;
            }
            return j2 + j3;
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b {
        public String a;
        public vh3.c b;

        public b(String str, vh3.c cVar) {
            k61.e(str, "id");
            k61.e(cVar, "state");
            this.a = str;
            this.b = cVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return k61.a(this.a, bVar.a) && this.b == bVar.b;
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }

        public String toString() {
            return "IdAndState(id=" + this.a + ", state=" + this.b + ')';
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class c {
        private final String a;
        private final vh3.c b;
        private final androidx.work.b c;
        private final long d;
        private final long e;
        private final long f;
        private final x60 g;
        private final int h;
        private sb i;
        private long j;
        private long k;
        private int l;
        private final int m;
        private final long n;
        private final int o;
        private final List p;
        private final List q;

        public c(String str, vh3.c cVar, androidx.work.b bVar, long j, long j2, long j3, x60 x60Var, int i, sb sbVar, long j4, long j5, int i2, int i3, long j6, int i4, List list, List list2) {
            k61.e(str, "id");
            k61.e(cVar, "state");
            k61.e(bVar, "output");
            k61.e(x60Var, "constraints");
            k61.e(sbVar, "backoffPolicy");
            k61.e(list, "tags");
            k61.e(list2, "progress");
            this.a = str;
            this.b = cVar;
            this.c = bVar;
            this.d = j;
            this.e = j2;
            this.f = j3;
            this.g = x60Var;
            this.h = i;
            this.i = sbVar;
            this.j = j4;
            this.k = j5;
            this.l = i2;
            this.m = i3;
            this.n = j6;
            this.o = i4;
            this.p = list;
            this.q = list2;
        }

        private final long a() {
            if (this.b == vh3.c.m) {
                return aj3.z.a(c(), this.h, this.i, this.j, this.k, this.l, d(), this.d, this.f, this.e, this.n);
            }
            return Long.MAX_VALUE;
        }

        private final vh3.b b() {
            long j = this.e;
            if (j != 0) {
                return new vh3.b(j, this.f);
            }
            return null;
        }

        public final boolean c() {
            return this.b == vh3.c.m && this.h > 0;
        }

        public final boolean d() {
            return this.e != 0;
        }

        public final vh3 e() {
            androidx.work.b bVar = !this.q.isEmpty() ? (androidx.work.b) this.q.get(0) : androidx.work.b.c;
            UUID fromString = UUID.fromString(this.a);
            k61.d(fromString, "fromString(...)");
            return new vh3(fromString, this.b, new HashSet(this.p), this.c, bVar, this.h, this.m, this.g, this.d, b(), a(), this.o);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return k61.a(this.a, cVar.a) && this.b == cVar.b && k61.a(this.c, cVar.c) && this.d == cVar.d && this.e == cVar.e && this.f == cVar.f && k61.a(this.g, cVar.g) && this.h == cVar.h && this.i == cVar.i && this.j == cVar.j && this.k == cVar.k && this.l == cVar.l && this.m == cVar.m && this.n == cVar.n && this.o == cVar.o && k61.a(this.p, cVar.p) && k61.a(this.q, cVar.q);
        }

        public int hashCode() {
            return (((((((((((((((((((((((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + ar0.a(this.d)) * 31) + ar0.a(this.e)) * 31) + ar0.a(this.f)) * 31) + this.g.hashCode()) * 31) + this.h) * 31) + this.i.hashCode()) * 31) + ar0.a(this.j)) * 31) + ar0.a(this.k)) * 31) + this.l) * 31) + this.m) * 31) + ar0.a(this.n)) * 31) + this.o) * 31) + this.p.hashCode()) * 31) + this.q.hashCode();
        }

        public String toString() {
            return "WorkInfoPojo(id=" + this.a + ", state=" + this.b + ", output=" + this.c + ", initialDelay=" + this.d + ", intervalDuration=" + this.e + ", flexDuration=" + this.f + ", constraints=" + this.g + ", runAttemptCount=" + this.h + ", backoffPolicy=" + this.i + ", backoffDelayDuration=" + this.j + ", lastEnqueueTime=" + this.k + ", periodCount=" + this.l + ", generation=" + this.m + ", nextScheduleTimeOverride=" + this.n + ", stopReason=" + this.o + ", tags=" + this.p + ", progress=" + this.q + ')';
        }
    }

    static {
        String i = ge1.i("WorkSpec");
        k61.d(i, "tagWithPrefix(...)");
        A = i;
        B = new kw0() { // from class: zi3
            @Override // defpackage.kw0
            public final Object apply(Object obj) {
                List b2;
                b2 = aj3.b((List) obj);
                return b2;
            }
        };
    }

    public aj3(String str, vh3.c cVar, String str2, String str3, androidx.work.b bVar, androidx.work.b bVar2, long j, long j2, long j3, x60 x60Var, int i, sb sbVar, long j4, long j5, long j6, long j7, boolean z2, j02 j02Var, int i2, int i3, long j8, int i4, int i5, String str4, Boolean bool) {
        k61.e(str, "id");
        k61.e(cVar, "state");
        k61.e(str2, "workerClassName");
        k61.e(str3, "inputMergerClassName");
        k61.e(bVar, "input");
        k61.e(bVar2, "output");
        k61.e(x60Var, "constraints");
        k61.e(sbVar, "backoffPolicy");
        k61.e(j02Var, "outOfQuotaPolicy");
        this.a = str;
        this.b = cVar;
        this.c = str2;
        this.d = str3;
        this.e = bVar;
        this.f = bVar2;
        this.g = j;
        this.h = j2;
        this.i = j3;
        this.j = x60Var;
        this.k = i;
        this.l = sbVar;
        this.m = j4;
        this.n = j5;
        this.o = j6;
        this.p = j7;
        this.q = z2;
        this.r = j02Var;
        this.s = i2;
        this.t = i3;
        this.u = j8;
        this.v = i4;
        this.w = i5;
        this.x = str4;
        this.y = bool;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List b(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(j20.t(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((c) it.next()).e());
        }
        return arrayList;
    }

    public static /* synthetic */ aj3 e(aj3 aj3Var, String str, vh3.c cVar, String str2, String str3, androidx.work.b bVar, androidx.work.b bVar2, long j, long j2, long j3, x60 x60Var, int i, sb sbVar, long j4, long j5, long j6, long j7, boolean z2, j02 j02Var, int i2, int i3, long j8, int i4, int i5, String str4, Boolean bool, int i6, Object obj) {
        Boolean bool2;
        String str5;
        long j9;
        long j10;
        long j11;
        long j12;
        j02 j02Var2;
        int i7;
        int i8;
        long j13;
        int i9;
        vh3.c cVar2;
        int i10;
        boolean z3;
        String str6;
        String str7;
        androidx.work.b bVar3;
        androidx.work.b bVar4;
        long j14;
        long j15;
        long j16;
        x60 x60Var2;
        int i11;
        sb sbVar2;
        String str8 = (i6 & 1) != 0 ? aj3Var.a : str;
        vh3.c cVar3 = (i6 & 2) != 0 ? aj3Var.b : cVar;
        String str9 = (i6 & 4) != 0 ? aj3Var.c : str2;
        String str10 = (i6 & 8) != 0 ? aj3Var.d : str3;
        androidx.work.b bVar5 = (i6 & 16) != 0 ? aj3Var.e : bVar;
        androidx.work.b bVar6 = (i6 & 32) != 0 ? aj3Var.f : bVar2;
        long j17 = (i6 & 64) != 0 ? aj3Var.g : j;
        long j18 = (i6 & ChatMessage.IS_IMAGE) != 0 ? aj3Var.h : j2;
        long j19 = (i6 & ChatMessage.NOT_SENT) != 0 ? aj3Var.i : j3;
        x60 x60Var3 = (i6 & ChatMessage.OVERRIDE) != 0 ? aj3Var.j : x60Var;
        int i12 = (i6 & Segment.SHARE_MINIMUM) != 0 ? aj3Var.k : i;
        String str11 = str8;
        sb sbVar3 = (i6 & 2048) != 0 ? aj3Var.l : sbVar;
        vh3.c cVar4 = cVar3;
        long j20 = (i6 & Buffer.SEGMENTING_THRESHOLD) != 0 ? aj3Var.m : j4;
        long j21 = (i6 & Segment.SIZE) != 0 ? aj3Var.n : j5;
        long j22 = (i6 & 16384) != 0 ? aj3Var.o : j6;
        long j23 = (i6 & 32768) != 0 ? aj3Var.p : j7;
        boolean z4 = (i6 & 65536) != 0 ? aj3Var.q : z2;
        long j24 = j23;
        j02 j02Var3 = (i6 & 131072) != 0 ? aj3Var.r : j02Var;
        int i13 = (i6 & 262144) != 0 ? aj3Var.s : i2;
        j02 j02Var4 = j02Var3;
        int i14 = (i6 & 524288) != 0 ? aj3Var.t : i3;
        int i15 = i13;
        long j25 = (i6 & 1048576) != 0 ? aj3Var.u : j8;
        int i16 = (i6 & 2097152) != 0 ? aj3Var.v : i4;
        int i17 = (i6 & 4194304) != 0 ? aj3Var.w : i5;
        int i18 = i16;
        String str12 = (i6 & 8388608) != 0 ? aj3Var.x : str4;
        if ((i6 & 16777216) != 0) {
            str5 = str12;
            bool2 = aj3Var.y;
            j10 = j21;
            j11 = j22;
            j12 = j24;
            j02Var2 = j02Var4;
            i7 = i15;
            i8 = i14;
            j13 = j25;
            i9 = i18;
            i10 = i17;
            z3 = z4;
            str7 = str10;
            bVar3 = bVar5;
            bVar4 = bVar6;
            j14 = j17;
            j15 = j18;
            j16 = j19;
            x60Var2 = x60Var3;
            i11 = i12;
            sbVar2 = sbVar3;
            j9 = j20;
            cVar2 = cVar4;
            str6 = str9;
        } else {
            bool2 = bool;
            str5 = str12;
            j9 = j20;
            j10 = j21;
            j11 = j22;
            j12 = j24;
            j02Var2 = j02Var4;
            i7 = i15;
            i8 = i14;
            j13 = j25;
            i9 = i18;
            cVar2 = cVar4;
            i10 = i17;
            z3 = z4;
            str6 = str9;
            str7 = str10;
            bVar3 = bVar5;
            bVar4 = bVar6;
            j14 = j17;
            j15 = j18;
            j16 = j19;
            x60Var2 = x60Var3;
            i11 = i12;
            sbVar2 = sbVar3;
        }
        return aj3Var.d(str11, cVar2, str6, str7, bVar3, bVar4, j14, j15, j16, x60Var2, i11, sbVar2, j9, j10, j11, j12, z3, j02Var2, i7, i8, j13, i9, i10, str5, bool2);
    }

    public final long c() {
        return z.a(n(), this.k, this.l, this.m, this.n, this.s, o(), this.g, this.i, this.h, this.u);
    }

    public final aj3 d(String str, vh3.c cVar, String str2, String str3, androidx.work.b bVar, androidx.work.b bVar2, long j, long j2, long j3, x60 x60Var, int i, sb sbVar, long j4, long j5, long j6, long j7, boolean z2, j02 j02Var, int i2, int i3, long j8, int i4, int i5, String str4, Boolean bool) {
        k61.e(str, "id");
        k61.e(cVar, "state");
        k61.e(str2, "workerClassName");
        k61.e(str3, "inputMergerClassName");
        k61.e(bVar, "input");
        k61.e(bVar2, "output");
        k61.e(x60Var, "constraints");
        k61.e(sbVar, "backoffPolicy");
        k61.e(j02Var, "outOfQuotaPolicy");
        return new aj3(str, cVar, str2, str3, bVar, bVar2, j, j2, j3, x60Var, i, sbVar, j4, j5, j6, j7, z2, j02Var, i2, i3, j8, i4, i5, str4, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aj3)) {
            return false;
        }
        aj3 aj3Var = (aj3) obj;
        return k61.a(this.a, aj3Var.a) && this.b == aj3Var.b && k61.a(this.c, aj3Var.c) && k61.a(this.d, aj3Var.d) && k61.a(this.e, aj3Var.e) && k61.a(this.f, aj3Var.f) && this.g == aj3Var.g && this.h == aj3Var.h && this.i == aj3Var.i && k61.a(this.j, aj3Var.j) && this.k == aj3Var.k && this.l == aj3Var.l && this.m == aj3Var.m && this.n == aj3Var.n && this.o == aj3Var.o && this.p == aj3Var.p && this.q == aj3Var.q && this.r == aj3Var.r && this.s == aj3Var.s && this.t == aj3Var.t && this.u == aj3Var.u && this.v == aj3Var.v && this.w == aj3Var.w && k61.a(this.x, aj3Var.x) && k61.a(this.y, aj3Var.y);
    }

    public final Boolean f() {
        return this.y;
    }

    public final int g() {
        return this.t;
    }

    public final long h() {
        return this.u;
    }

    public int hashCode() {
        int hashCode = ((((((((((((((((((((((((((((((((((((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + ar0.a(this.g)) * 31) + ar0.a(this.h)) * 31) + ar0.a(this.i)) * 31) + this.j.hashCode()) * 31) + this.k) * 31) + this.l.hashCode()) * 31) + ar0.a(this.m)) * 31) + ar0.a(this.n)) * 31) + ar0.a(this.o)) * 31) + ar0.a(this.p)) * 31) + zc1.a(this.q)) * 31) + this.r.hashCode()) * 31) + this.s) * 31) + this.t) * 31) + ar0.a(this.u)) * 31) + this.v) * 31) + this.w) * 31;
        String str = this.x;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.y;
        return hashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final int i() {
        return this.v;
    }

    public final int j() {
        return this.s;
    }

    public final int k() {
        return this.w;
    }

    public final String l() {
        return this.x;
    }

    public final boolean m() {
        return !k61.a(x60.k, this.j);
    }

    public final boolean n() {
        return this.b == vh3.c.m && this.k > 0;
    }

    public final boolean o() {
        return this.h != 0;
    }

    public final void p(long j) {
        if (j > 18000000) {
            ge1.e().k(A, "Backoff delay duration exceeds maximum value");
        }
        if (j < 10000) {
            ge1.e().k(A, "Backoff delay duration less than minimum value");
        }
        this.m = jc2.h(j, 10000L, 18000000L);
    }

    public final void q(String str) {
        this.x = str;
    }

    public String toString() {
        return "{WorkSpec: " + this.a + '}';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ aj3(java.lang.String r37, vh3.c r38, java.lang.String r39, java.lang.String r40, androidx.work.b r41, androidx.work.b r42, long r43, long r45, long r47, defpackage.x60 r49, int r50, defpackage.sb r51, long r52, long r54, long r56, long r58, boolean r60, defpackage.j02 r61, int r62, int r63, long r64, int r66, int r67, java.lang.String r68, java.lang.Boolean r69, int r70, defpackage.qc0 r71) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aj3.<init>(java.lang.String, vh3$c, java.lang.String, java.lang.String, androidx.work.b, androidx.work.b, long, long, long, x60, int, sb, long, long, long, long, boolean, j02, int, int, long, int, int, java.lang.String, java.lang.Boolean, int, qc0):void");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public aj3(String str, String str2) {
        this(str, null, str2, null, null, null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 0L, 0, 0, null, null, 33554426, null);
        k61.e(str, "id");
        k61.e(str2, "workerClassName_");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public aj3(String str, aj3 aj3Var) {
        this(str, aj3Var.b, aj3Var.c, aj3Var.d, new androidx.work.b(aj3Var.e), new androidx.work.b(aj3Var.f), aj3Var.g, aj3Var.h, aj3Var.i, new x60(aj3Var.j), aj3Var.k, aj3Var.l, aj3Var.m, aj3Var.n, aj3Var.o, aj3Var.p, aj3Var.q, aj3Var.r, aj3Var.s, 0, aj3Var.u, aj3Var.v, aj3Var.w, aj3Var.x, aj3Var.y, 524288, null);
        k61.e(str, "newId");
        k61.e(aj3Var, "other");
    }
}
