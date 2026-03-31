package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class tk extends ql2 {
    private final xh e;
    private final /* synthetic */ AtomicReferenceArray f;

    public tk(long j, tk tkVar, xh xhVar, int i) {
        super(j, tkVar, i);
        this.e = xhVar;
        this.f = new AtomicReferenceArray(yh.b * 2);
    }

    private final void E(int i, Object obj) {
        z().set(i * 2, obj);
    }

    private final /* synthetic */ AtomicReferenceArray z() {
        return this.f;
    }

    public final Object A(int i) {
        return z().get(i * 2);
    }

    public final Object B(int i) {
        return z().get((i * 2) + 1);
    }

    public final void C(int i, boolean z) {
        if (z) {
            y().o1((this.c * yh.b) + i);
        }
        t();
    }

    public final Object D(int i) {
        Object A = A(i);
        w(i);
        return A;
    }

    public final void F(int i, Object obj) {
        z().set((i * 2) + 1, obj);
    }

    public final void G(int i, Object obj) {
        E(i, obj);
    }

    @Override // defpackage.ql2
    public int r() {
        return yh.b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0062, code lost:
    
        w(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0065, code lost:
    
        if (r0 == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0067, code lost:
    
        r4 = y().n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x006d, code lost:
    
        if (r4 == null) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x006f, code lost:
    
        defpackage.az1.a(r4, r5, r6);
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
    @Override // defpackage.ql2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void s(int r4, java.lang.Throwable r5, defpackage.f90 r6) {
        /*
            r3 = this;
            int r5 = defpackage.yh.b
            if (r4 < r5) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            if (r0 == 0) goto La
            int r4 = r4 - r5
        La:
            java.lang.Object r5 = r3.A(r4)
        Le:
            java.lang.Object r1 = r3.B(r4)
            boolean r2 = r1 instanceof defpackage.nd3
            if (r2 != 0) goto L73
            boolean r2 = r1 instanceof defpackage.od3
            if (r2 == 0) goto L1b
            goto L73
        L1b:
            sw2 r2 = defpackage.yh.j()
            if (r1 == r2) goto L62
            sw2 r2 = defpackage.yh.i()
            if (r1 != r2) goto L28
            goto L62
        L28:
            sw2 r2 = defpackage.yh.p()
            if (r1 == r2) goto Le
            sw2 r2 = defpackage.yh.q()
            if (r1 != r2) goto L35
            goto Le
        L35:
            sw2 r4 = defpackage.yh.f()
            if (r1 == r4) goto L99
            sw2 r4 = defpackage.yh.d
            if (r1 != r4) goto L40
            goto L99
        L40:
            sw2 r4 = defpackage.yh.z()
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
            r3.w(r4)
            if (r0 == 0) goto L99
            xh r4 = r3.y()
            nv0 r4 = r4.n
            if (r4 == 0) goto L99
            defpackage.az1.a(r4, r5, r6)
            return
        L73:
            if (r0 == 0) goto L7a
            sw2 r2 = defpackage.yh.j()
            goto L7e
        L7a:
            sw2 r2 = defpackage.yh.i()
        L7e:
            boolean r1 = r3.v(r4, r1, r2)
            if (r1 == 0) goto Le
            r3.w(r4)
            r1 = r0 ^ 1
            r3.C(r4, r1)
            if (r0 == 0) goto L99
            xh r4 = r3.y()
            nv0 r4 = r4.n
            if (r4 == 0) goto L99
            defpackage.az1.a(r4, r5, r6)
        L99:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tk.s(int, java.lang.Throwable, f90):void");
    }

    public final boolean v(int i, Object obj, Object obj2) {
        return sk.a(z(), (i * 2) + 1, obj, obj2);
    }

    public final void w(int i) {
        E(i, null);
    }

    public final Object x(int i, Object obj) {
        return z().getAndSet((i * 2) + 1, obj);
    }

    public final xh y() {
        xh xhVar = this.e;
        k61.b(xhVar);
        return xhVar;
    }
}
