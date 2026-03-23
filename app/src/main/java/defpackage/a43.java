package defpackage;

import defpackage.z23;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import net.metaquotes.channels.ChatMessage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class a43 {
    public static final is0 A;
    public static final a y = new a(null);
    private static final String z;
    public final String a;
    public z23.c b;
    public String c;
    public String d;
    public androidx.work.b e;
    public androidx.work.b f;
    public long g;
    public long h;
    public long i;
    public q50 j;
    public int k;
    public ob l;
    public long m;
    public long n;
    public long o;
    public long p;
    public boolean q;
    public js1 r;
    private int s;
    private final int t;
    private long u;
    private int v;
    private final int w;
    private String x;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        public final long a(boolean z, int i, ob obVar, long j, long j2, int i2, boolean z2, long j3, long j4, long j5, long j6) {
            v11.e(obVar, "backoffPolicy");
            if (j6 != Long.MAX_VALUE && z2) {
                return i2 == 0 ? j6 : z22.b(j6, 900000 + j2);
            }
            if (z) {
                return z22.d(obVar == ob.LINEAR ? j * i : (long) Math.scalb(j, i - 1), 18000000L) + j2;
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

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b {
        public String a;
        public z23.c b;

        public b(String str, z23.c cVar) {
            v11.e(str, "id");
            v11.e(cVar, "state");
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
            return v11.a(this.a, bVar.a) && this.b == bVar.b;
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }

        public String toString() {
            return "IdAndState(id=" + this.a + ", state=" + this.b + ')';
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class c {
        private final String a;
        private final z23.c b;
        private final androidx.work.b c;
        private final long d;
        private final long e;
        private final long f;
        private final q50 g;
        private final int h;
        private ob i;
        private long j;
        private long k;
        private int l;
        private final int m;
        private final long n;
        private final int o;
        private final List p;
        private final List q;

        public c(String str, z23.c cVar, androidx.work.b bVar, long j, long j2, long j3, q50 q50Var, int i, ob obVar, long j4, long j5, int i2, int i3, long j6, int i4, List list, List list2) {
            v11.e(str, "id");
            v11.e(cVar, "state");
            v11.e(bVar, "output");
            v11.e(q50Var, "constraints");
            v11.e(obVar, "backoffPolicy");
            v11.e(list, "tags");
            v11.e(list2, "progress");
            this.a = str;
            this.b = cVar;
            this.c = bVar;
            this.d = j;
            this.e = j2;
            this.f = j3;
            this.g = q50Var;
            this.h = i;
            this.i = obVar;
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
            if (this.b == z23.c.ENQUEUED) {
                return a43.y.a(c(), this.h, this.i, this.j, this.k, this.l, d(), this.d, this.f, this.e, this.n);
            }
            return Long.MAX_VALUE;
        }

        private final z23.b b() {
            long j = this.e;
            if (j != 0) {
                return new z23.b(j, this.f);
            }
            return null;
        }

        public final boolean c() {
            return this.b == z23.c.ENQUEUED && this.h > 0;
        }

        public final boolean d() {
            return this.e != 0;
        }

        public final z23 e() {
            androidx.work.b bVar = !this.q.isEmpty() ? (androidx.work.b) this.q.get(0) : androidx.work.b.c;
            UUID fromString = UUID.fromString(this.a);
            v11.d(fromString, "fromString(id)");
            return new z23(fromString, this.b, new HashSet(this.p), this.c, bVar, this.h, this.m, this.g, this.d, b(), a(), this.o);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return v11.a(this.a, cVar.a) && this.b == cVar.b && v11.a(this.c, cVar.c) && this.d == cVar.d && this.e == cVar.e && this.f == cVar.f && v11.a(this.g, cVar.g) && this.h == cVar.h && this.i == cVar.i && this.j == cVar.j && this.k == cVar.k && this.l == cVar.l && this.m == cVar.m && this.n == cVar.n && this.o == cVar.o && v11.a(this.p, cVar.p) && v11.a(this.q, cVar.q);
        }

        public int hashCode() {
            return (((((((((((((((((((((((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + y23.a(this.d)) * 31) + y23.a(this.e)) * 31) + y23.a(this.f)) * 31) + this.g.hashCode()) * 31) + this.h) * 31) + this.i.hashCode()) * 31) + y23.a(this.j)) * 31) + y23.a(this.k)) * 31) + this.l) * 31) + this.m) * 31) + y23.a(this.n)) * 31) + this.o) * 31) + this.p.hashCode()) * 31) + this.q.hashCode();
        }

        public String toString() {
            return "WorkInfoPojo(id=" + this.a + ", state=" + this.b + ", output=" + this.c + ", initialDelay=" + this.d + ", intervalDuration=" + this.e + ", flexDuration=" + this.f + ", constraints=" + this.g + ", runAttemptCount=" + this.h + ", backoffPolicy=" + this.i + ", backoffDelayDuration=" + this.j + ", lastEnqueueTime=" + this.k + ", periodCount=" + this.l + ", generation=" + this.m + ", nextScheduleTimeOverride=" + this.n + ", stopReason=" + this.o + ", tags=" + this.p + ", progress=" + this.q + ')';
        }
    }

    static {
        String i = e91.i("WorkSpec");
        v11.d(i, "tagWithPrefix(\"WorkSpec\")");
        z = i;
        A = new is0() { // from class: z33
            @Override // defpackage.is0
            public final Object apply(Object obj) {
                List b2;
                b2 = a43.b((List) obj);
                return b2;
            }
        };
    }

    public a43(String str, z23.c cVar, String str2, String str3, androidx.work.b bVar, androidx.work.b bVar2, long j, long j2, long j3, q50 q50Var, int i, ob obVar, long j4, long j5, long j6, long j7, boolean z2, js1 js1Var, int i2, int i3, long j8, int i4, int i5, String str4) {
        v11.e(str, "id");
        v11.e(cVar, "state");
        v11.e(str2, "workerClassName");
        v11.e(str3, "inputMergerClassName");
        v11.e(bVar, "input");
        v11.e(bVar2, "output");
        v11.e(q50Var, "constraints");
        v11.e(obVar, "backoffPolicy");
        v11.e(js1Var, "outOfQuotaPolicy");
        this.a = str;
        this.b = cVar;
        this.c = str2;
        this.d = str3;
        this.e = bVar;
        this.f = bVar2;
        this.g = j;
        this.h = j2;
        this.i = j3;
        this.j = q50Var;
        this.k = i;
        this.l = obVar;
        this.m = j4;
        this.n = j5;
        this.o = j6;
        this.p = j7;
        this.q = z2;
        this.r = js1Var;
        this.s = i2;
        this.t = i3;
        this.u = j8;
        this.v = i4;
        this.w = i5;
        this.x = str4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List b(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(j10.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((c) it.next()).e());
        }
        return arrayList;
    }

    public static /* synthetic */ a43 e(a43 a43Var, String str, z23.c cVar, String str2, String str3, androidx.work.b bVar, androidx.work.b bVar2, long j, long j2, long j3, q50 q50Var, int i, ob obVar, long j4, long j5, long j6, long j7, boolean z2, js1 js1Var, int i2, int i3, long j8, int i4, int i5, String str4, int i6, Object obj) {
        String str5;
        int i7;
        ob obVar2;
        long j9;
        long j10;
        long j11;
        long j12;
        js1 js1Var2;
        int i8;
        int i9;
        long j13;
        z23.c cVar2;
        int i10;
        boolean z3;
        String str6;
        String str7;
        androidx.work.b bVar3;
        androidx.work.b bVar4;
        long j14;
        long j15;
        long j16;
        q50 q50Var2;
        int i11;
        String str8 = (i6 & 1) != 0 ? a43Var.a : str;
        z23.c cVar3 = (i6 & 2) != 0 ? a43Var.b : cVar;
        String str9 = (i6 & 4) != 0 ? a43Var.c : str2;
        String str10 = (i6 & 8) != 0 ? a43Var.d : str3;
        androidx.work.b bVar5 = (i6 & 16) != 0 ? a43Var.e : bVar;
        androidx.work.b bVar6 = (i6 & 32) != 0 ? a43Var.f : bVar2;
        long j17 = (i6 & 64) != 0 ? a43Var.g : j;
        long j18 = (i6 & ChatMessage.IS_IMAGE) != 0 ? a43Var.h : j2;
        long j19 = (i6 & ChatMessage.NOT_SENT) != 0 ? a43Var.i : j3;
        q50 q50Var3 = (i6 & ChatMessage.OVERRIDE) != 0 ? a43Var.j : q50Var;
        int i12 = (i6 & 1024) != 0 ? a43Var.k : i;
        String str11 = str8;
        ob obVar3 = (i6 & 2048) != 0 ? a43Var.l : obVar;
        z23.c cVar4 = cVar3;
        long j20 = (i6 & 4096) != 0 ? a43Var.m : j4;
        long j21 = (i6 & 8192) != 0 ? a43Var.n : j5;
        long j22 = (i6 & 16384) != 0 ? a43Var.o : j6;
        long j23 = (i6 & 32768) != 0 ? a43Var.p : j7;
        boolean z4 = (i6 & 65536) != 0 ? a43Var.q : z2;
        long j24 = j23;
        js1 js1Var3 = (i6 & 131072) != 0 ? a43Var.r : js1Var;
        int i13 = (i6 & 262144) != 0 ? a43Var.s : i2;
        js1 js1Var4 = js1Var3;
        int i14 = (i6 & 524288) != 0 ? a43Var.t : i3;
        int i15 = i13;
        long j25 = (i6 & 1048576) != 0 ? a43Var.u : j8;
        int i16 = (i6 & 2097152) != 0 ? a43Var.v : i4;
        int i17 = (i6 & 4194304) != 0 ? a43Var.w : i5;
        if ((i6 & 8388608) != 0) {
            i7 = i16;
            str5 = a43Var.x;
            j9 = j20;
            j10 = j21;
            j11 = j22;
            j12 = j24;
            js1Var2 = js1Var4;
            i8 = i15;
            i9 = i14;
            j13 = j25;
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
            q50Var2 = q50Var3;
            i11 = i12;
            obVar2 = obVar3;
        } else {
            str5 = str4;
            i7 = i16;
            obVar2 = obVar3;
            j9 = j20;
            j10 = j21;
            j11 = j22;
            j12 = j24;
            js1Var2 = js1Var4;
            i8 = i15;
            i9 = i14;
            j13 = j25;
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
            q50Var2 = q50Var3;
            i11 = i12;
        }
        return a43Var.d(str11, cVar2, str6, str7, bVar3, bVar4, j14, j15, j16, q50Var2, i11, obVar2, j9, j10, j11, j12, z3, js1Var2, i8, i9, j13, i7, i10, str5);
    }

    public final long c() {
        return y.a(m(), this.k, this.l, this.m, this.n, this.s, n(), this.g, this.i, this.h, this.u);
    }

    public final a43 d(String str, z23.c cVar, String str2, String str3, androidx.work.b bVar, androidx.work.b bVar2, long j, long j2, long j3, q50 q50Var, int i, ob obVar, long j4, long j5, long j6, long j7, boolean z2, js1 js1Var, int i2, int i3, long j8, int i4, int i5, String str4) {
        v11.e(str, "id");
        v11.e(cVar, "state");
        v11.e(str2, "workerClassName");
        v11.e(str3, "inputMergerClassName");
        v11.e(bVar, "input");
        v11.e(bVar2, "output");
        v11.e(q50Var, "constraints");
        v11.e(obVar, "backoffPolicy");
        v11.e(js1Var, "outOfQuotaPolicy");
        return new a43(str, cVar, str2, str3, bVar, bVar2, j, j2, j3, q50Var, i, obVar, j4, j5, j6, j7, z2, js1Var, i2, i3, j8, i4, i5, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a43)) {
            return false;
        }
        a43 a43Var = (a43) obj;
        return v11.a(this.a, a43Var.a) && this.b == a43Var.b && v11.a(this.c, a43Var.c) && v11.a(this.d, a43Var.d) && v11.a(this.e, a43Var.e) && v11.a(this.f, a43Var.f) && this.g == a43Var.g && this.h == a43Var.h && this.i == a43Var.i && v11.a(this.j, a43Var.j) && this.k == a43Var.k && this.l == a43Var.l && this.m == a43Var.m && this.n == a43Var.n && this.o == a43Var.o && this.p == a43Var.p && this.q == a43Var.q && this.r == a43Var.r && this.s == a43Var.s && this.t == a43Var.t && this.u == a43Var.u && this.v == a43Var.v && this.w == a43Var.w && v11.a(this.x, a43Var.x);
    }

    public final int f() {
        return this.t;
    }

    public final long g() {
        return this.u;
    }

    public final int h() {
        return this.v;
    }

    public int hashCode() {
        int hashCode = ((((((((((((((((((((((((((((((((((((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + y23.a(this.g)) * 31) + y23.a(this.h)) * 31) + y23.a(this.i)) * 31) + this.j.hashCode()) * 31) + this.k) * 31) + this.l.hashCode()) * 31) + y23.a(this.m)) * 31) + y23.a(this.n)) * 31) + y23.a(this.o)) * 31) + y23.a(this.p)) * 31) + w71.a(this.q)) * 31) + this.r.hashCode()) * 31) + this.s) * 31) + this.t) * 31) + y23.a(this.u)) * 31) + this.v) * 31) + this.w) * 31;
        String str = this.x;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final int i() {
        return this.s;
    }

    public final int j() {
        return this.w;
    }

    public final String k() {
        return this.x;
    }

    public final boolean l() {
        return !v11.a(q50.k, this.j);
    }

    public final boolean m() {
        return this.b == z23.c.ENQUEUED && this.k > 0;
    }

    public final boolean n() {
        return this.h != 0;
    }

    public final void o(long j) {
        if (j > 18000000) {
            e91.e().k(z, "Backoff delay duration exceeds maximum value");
        }
        if (j < 10000) {
            e91.e().k(z, "Backoff delay duration less than minimum value");
        }
        this.m = z22.g(j, 10000L, 18000000L);
    }

    public final void p(String str) {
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
    public /* synthetic */ a43(java.lang.String r36, z23.c r37, java.lang.String r38, java.lang.String r39, androidx.work.b r40, androidx.work.b r41, long r42, long r44, long r46, defpackage.q50 r48, int r49, defpackage.ob r50, long r51, long r53, long r55, long r57, boolean r59, defpackage.js1 r60, int r61, int r62, long r63, int r65, int r66, java.lang.String r67, int r68, defpackage.sa0 r69) {
        /*
            Method dump skipped, instructions count: 251
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a43.<init>(java.lang.String, z23$c, java.lang.String, java.lang.String, androidx.work.b, androidx.work.b, long, long, long, q50, int, ob, long, long, long, long, boolean, js1, int, int, long, int, int, java.lang.String, int, sa0):void");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a43(String str, String str2) {
        this(str, null, str2, null, null, null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 0L, 0, 0, null, 16777210, null);
        v11.e(str, "id");
        v11.e(str2, "workerClassName_");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a43(String str, a43 a43Var) {
        this(str, a43Var.b, a43Var.c, a43Var.d, new androidx.work.b(a43Var.e), new androidx.work.b(a43Var.f), a43Var.g, a43Var.h, a43Var.i, new q50(a43Var.j), a43Var.k, a43Var.l, a43Var.m, a43Var.n, a43Var.o, a43Var.p, a43Var.q, a43Var.r, a43Var.s, 0, a43Var.u, a43Var.v, a43Var.w, a43Var.x, 524288, null);
        v11.e(str, "newId");
        v11.e(a43Var, "other");
    }
}
