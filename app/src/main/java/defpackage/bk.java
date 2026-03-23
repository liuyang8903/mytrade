package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class bk extends ua2 {
    private final kh q;
    private final AtomicReferenceArray r;

    public bk(long j, bk bkVar, kh khVar, int i) {
        super(j, bkVar, i);
        this.q = khVar;
        this.r = new AtomicReferenceArray(lh.b * 2);
    }

    private final void z(int i, Object obj) {
        this.r.lazySet(i * 2, obj);
    }

    public final void A(int i, Object obj) {
        this.r.set((i * 2) + 1, obj);
    }

    public final void B(int i, Object obj) {
        z(i, obj);
    }

    @Override // defpackage.ua2
    public int n() {
        return lh.b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0062, code lost:
    
        s(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0065, code lost:
    
        if (r0 == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0067, code lost:
    
        r4 = u().n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x006d, code lost:
    
        if (r4 == null) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x006f, code lost:
    
        defpackage.zq1.b(r4, r5, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0072, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:?, code lost:
    
        return;
     */
    @Override // defpackage.ua2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void o(int r4, java.lang.Throwable r5, defpackage.z70 r6) {
        /*
            r3 = this;
            int r5 = defpackage.lh.b
            if (r4 < r5) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            if (r0 == 0) goto La
            int r4 = r4 - r5
        La:
            java.lang.Object r5 = r3.v(r4)
        Le:
            java.lang.Object r1 = r3.w(r4)
            boolean r2 = r1 instanceof defpackage.sz2
            if (r2 != 0) goto L73
            boolean r2 = r1 instanceof defpackage.tz2
            if (r2 == 0) goto L1b
            goto L73
        L1b:
            qk2 r2 = defpackage.lh.j()
            if (r1 == r2) goto L62
            qk2 r2 = defpackage.lh.i()
            if (r1 != r2) goto L28
            goto L62
        L28:
            qk2 r2 = defpackage.lh.p()
            if (r1 == r2) goto Le
            qk2 r2 = defpackage.lh.q()
            if (r1 != r2) goto L35
            goto Le
        L35:
            qk2 r4 = defpackage.lh.f()
            if (r1 == r4) goto L99
            qk2 r4 = defpackage.lh.d
            if (r1 != r4) goto L40
            goto L99
        L40:
            qk2 r4 = defpackage.lh.z()
            if (r1 != r4) goto L47
            goto L99
        L47:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "unexpected state: "
            r5.append(r6)
            r5.append(r1)
            java.lang.String r5 = r5.toString()
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        L62:
            r3.s(r4)
            if (r0 == 0) goto L99
            kh r4 = r3.u()
            lr0 r4 = r4.n
            if (r4 == 0) goto L99
            defpackage.zq1.b(r4, r5, r6)
            return
        L73:
            if (r0 == 0) goto L7a
            qk2 r2 = defpackage.lh.j()
            goto L7e
        L7a:
            qk2 r2 = defpackage.lh.i()
        L7e:
            boolean r1 = r3.r(r4, r1, r2)
            if (r1 == 0) goto Le
            r3.s(r4)
            r1 = r0 ^ 1
            r3.x(r4, r1)
            if (r0 == 0) goto L99
            kh r4 = r3.u()
            lr0 r4 = r4.n
            if (r4 == 0) goto L99
            defpackage.zq1.b(r4, r5, r6)
        L99:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bk.o(int, java.lang.Throwable, z70):void");
    }

    public final boolean r(int i, Object obj, Object obj2) {
        return ak.a(this.r, (i * 2) + 1, obj, obj2);
    }

    public final void s(int i) {
        z(i, null);
    }

    public final Object t(int i, Object obj) {
        return this.r.getAndSet((i * 2) + 1, obj);
    }

    public final kh u() {
        kh khVar = this.q;
        v11.b(khVar);
        return khVar;
    }

    public final Object v(int i) {
        return this.r.get(i * 2);
    }

    public final Object w(int i) {
        return this.r.get((i * 2) + 1);
    }

    public final void x(int i, boolean z) {
        if (z) {
            u().J0((this.o * lh.b) + i);
        }
        p();
    }

    public final Object y(int i) {
        Object v = v(i);
        s(i);
        return v;
    }
}
