package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class mt2 extends y implements mo1, nr0, pw0 {
    private static final /* synthetic */ AtomicReferenceFieldUpdater r = AtomicReferenceFieldUpdater.newUpdater(mt2.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;
    private int q;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends u80 {
        Object m;
        Object n;
        Object o;
        Object p;
        Object q;
        /* synthetic */ Object r;
        int t;

        a(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.r = obj;
            this.t |= Integer.MIN_VALUE;
            return mt2.this.b(null, this);
        }
    }

    public mt2(Object obj) {
        this._state$volatile = obj;
    }

    private final boolean s(Object obj, Object obj2) {
        int i;
        a0[] o;
        synchronized (this) {
            Object obj3 = r.get(this);
            if (obj != null && !k61.a(obj3, obj)) {
                return false;
            }
            if (k61.a(obj3, obj2)) {
                return true;
            }
            r.set(this, obj2);
            int i2 = this.q;
            if ((i2 & 1) != 0) {
                this.q = i2 + 2;
                return true;
            }
            int i3 = i2 + 1;
            this.q = i3;
            a0[] o2 = o();
            b83 b83Var = b83.a;
            while (true) {
                ot2[] ot2VarArr = (ot2[]) o2;
                if (ot2VarArr != null) {
                    for (ot2 ot2Var : ot2VarArr) {
                        if (ot2Var != null) {
                            ot2Var.g();
                        }
                    }
                }
                synchronized (this) {
                    i = this.q;
                    if (i == i3) {
                        this.q = i3 + 1;
                        return true;
                    }
                    o = o();
                    b83 b83Var2 = b83.a;
                }
                o2 = o;
                i3 = i;
            }
        }
    }

    @Override // defpackage.lo1, defpackage.or0
    public Object a(Object obj, s80 s80Var) {
        setValue(obj);
        return b83.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x00bf, code lost:
    
        if (defpackage.k61.a(r11, r12) == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00f2, code lost:
    
        if (r12 == r1) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0093, code lost:
    
        if (((defpackage.ov2) r11).b(r0) == r1) goto L54;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00b6 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:13:0x003e, B:14:0x00ac, B:16:0x00b6, B:18:0x00bb, B:20:0x00dc, B:22:0x00e2, B:26:0x00c1, B:29:0x00c8, B:38:0x0060, B:40:0x0073, B:41:0x009d), top: B:7:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00bb A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:13:0x003e, B:14:0x00ac, B:16:0x00b6, B:18:0x00bb, B:20:0x00dc, B:22:0x00e2, B:26:0x00c1, B:29:0x00c8, B:38:0x0060, B:40:0x0073, B:41:0x009d), top: B:7:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00e2 A[Catch: all -> 0x0043, TRY_LEAVE, TryCatch #0 {all -> 0x0043, blocks: (B:13:0x003e, B:14:0x00ac, B:16:0x00b6, B:18:0x00bb, B:20:0x00dc, B:22:0x00e2, B:26:0x00c1, B:29:0x00c8, B:38:0x0060, B:40:0x0073, B:41:0x009d), top: B:7:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v2, types: [a0] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1, types: [y] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x00e0 -> B:14:0x00ac). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00f2 -> B:14:0x00ac). Please report as a decompilation issue!!! */
    @Override // defpackage.up2, defpackage.nr0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b(defpackage.or0 r11, defpackage.s80 r12) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mt2.b(or0, s80):java.lang.Object");
    }

    @Override // defpackage.mo1
    public boolean c(Object obj, Object obj2) {
        if (obj == null) {
            obj = nw1.a;
        }
        if (obj2 == null) {
            obj2 = nw1.a;
        }
        return s(obj, obj2);
    }

    @Override // defpackage.pw0
    public nr0 d(f90 f90Var, int i, th thVar) {
        return nt2.d(this, f90Var, i, thVar);
    }

    @Override // defpackage.lo1
    public void e() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    @Override // defpackage.lo1
    public boolean g(Object obj) {
        setValue(obj);
        return true;
    }

    @Override // defpackage.mo1, defpackage.lt2
    public Object getValue() {
        sw2 sw2Var = nw1.a;
        Object obj = r.get(this);
        if (obj == sw2Var) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.y
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public ot2 k() {
        return new ot2();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.y
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public ot2[] l(int i) {
        return new ot2[i];
    }

    @Override // defpackage.mo1
    public void setValue(Object obj) {
        if (obj == null) {
            obj = nw1.a;
        }
        s(null, obj);
    }
}
