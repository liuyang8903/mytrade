package defpackage;

import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class k32 {
    private final int a;
    private final lv0 b;
    private final ReentrantLock c;
    private int d;
    private boolean e;
    private final l60[] f;
    private final bm2 g;
    private final u00 h;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends u80 {
        Object m;
        /* synthetic */ Object n;
        int p;

        a(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.n = obj;
            this.p |= Integer.MIN_VALUE;
            return k32.this.a(this);
        }
    }

    public k32(int i, lv0 lv0Var) {
        k61.e(lv0Var, "connectionFactory");
        this.a = i;
        this.b = lv0Var;
        this.c = new ReentrantLock();
        this.f = new l60[i];
        this.g = fm2.b(i, 0, 2, null);
        this.h = new u00(i);
    }

    private final void e() {
        if (this.d >= this.a) {
            return;
        }
        l60 l60Var = new l60((vg2) this.b.invoke(), null, 2, 0 == true ? 1 : 0);
        l60[] l60VarArr = this.f;
        int i = this.d;
        this.d = i + 1;
        l60VarArr[i] = l60Var;
        this.h.a(l60Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004f A[Catch: all -> 0x005b, TryCatch #1 {all -> 0x005b, blocks: (B:13:0x004b, B:15:0x004f, B:17:0x0057, B:18:0x005d, B:22:0x006b, B:23:0x0077), top: B:12:0x004b, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006b A[Catch: all -> 0x005b, TRY_ENTER, TryCatch #1 {all -> 0x005b, blocks: (B:13:0x004b, B:15:0x004f, B:17:0x0057, B:18:0x005d, B:22:0x006b, B:23:0x0077), top: B:12:0x004b, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(defpackage.s80 r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof k32.a
            if (r0 == 0) goto L13
            r0 = r5
            k32$a r0 = (k32.a) r0
            int r1 = r0.p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.p = r1
            goto L18
        L13:
            k32$a r0 = new k32$a
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.n
            java.lang.Object r1 = defpackage.l61.e()
            int r2 = r0.p
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r0 = r0.m
            k32 r0 = (defpackage.k32) r0
            defpackage.bf2.b(r5)
            goto L46
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L35:
            defpackage.bf2.b(r5)
            bm2 r5 = r4.g
            r0.m = r4
            r0.p = r3
            java.lang.Object r5 = r5.d(r0)
            if (r5 != r1) goto L45
            return r1
        L45:
            r0 = r4
        L46:
            java.util.concurrent.locks.ReentrantLock r5 = r0.c     // Catch: java.lang.Throwable -> L69
            r5.lock()     // Catch: java.lang.Throwable -> L69
            boolean r1 = r0.e     // Catch: java.lang.Throwable -> L5b
            if (r1 != 0) goto L6b
            u00 r1 = r0.h     // Catch: java.lang.Throwable -> L5b
            boolean r1 = r1.d()     // Catch: java.lang.Throwable -> L5b
            if (r1 == 0) goto L5d
            r0.e()     // Catch: java.lang.Throwable -> L5b
            goto L5d
        L5b:
            r1 = move-exception
            goto L78
        L5d:
            u00 r1 = r0.h     // Catch: java.lang.Throwable -> L5b
            java.lang.Object r1 = r1.e()     // Catch: java.lang.Throwable -> L5b
            l60 r1 = (defpackage.l60) r1     // Catch: java.lang.Throwable -> L5b
            r5.unlock()     // Catch: java.lang.Throwable -> L69
            return r1
        L69:
            r5 = move-exception
            goto L7c
        L6b:
            java.lang.String r1 = "Connection pool is closed"
            r2 = 21
            defpackage.ug2.b(r2, r1)     // Catch: java.lang.Throwable -> L5b
            r91 r1 = new r91     // Catch: java.lang.Throwable -> L5b
            r1.<init>()     // Catch: java.lang.Throwable -> L5b
            throw r1     // Catch: java.lang.Throwable -> L5b
        L78:
            r5.unlock()     // Catch: java.lang.Throwable -> L69
            throw r1     // Catch: java.lang.Throwable -> L69
        L7c:
            bm2 r0 = r0.g
            r0.a()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k32.a(s80):java.lang.Object");
    }

    public final void b() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            this.e = true;
            for (l60 l60Var : this.f) {
                if (l60Var != null) {
                    l60Var.close();
                }
            }
            b83 b83Var = b83.a;
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void c(StringBuilder sb) {
        k61.e(sb, "builder");
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            List c = j20.c();
            int f = this.h.f();
            for (int i = 0; i < f; i++) {
                c.add(this.h.c(i));
            }
            List a2 = j20.a(c);
            sb.append('\t' + super.toString() + " (");
            sb.append("capacity=" + this.a + ", ");
            sb.append("permits=" + this.g.b() + ", ");
            sb.append("queue=(size=" + a2.size() + ")[" + j20.c0(a2, null, null, null, 0, null, null, 63, null) + "], ");
            sb.append(")");
            sb.append('\n');
            l60[] l60VarArr = this.f;
            int length = l60VarArr.length;
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                l60 l60Var = l60VarArr[i3];
                i2++;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("\t\t[");
                sb2.append(i2);
                sb2.append("] - ");
                sb2.append(l60Var != null ? l60Var.toString() : null);
                sb.append(sb2.toString());
                sb.append('\n');
                if (l60Var != null) {
                    l60Var.b(sb);
                }
            }
            b83 b83Var = b83.a;
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void d(l60 l60Var) {
        k61.e(l60Var, "connection");
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            this.h.a(l60Var);
            b83 b83Var = b83.a;
            reentrantLock.unlock();
            this.g.a();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
