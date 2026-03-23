package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class ph2 extends v implements ji1, vn0, ns0 {
    private static final AtomicReferenceFieldUpdater r = AtomicReferenceFieldUpdater.newUpdater(ph2.class, Object.class, "_state");
    private volatile Object _state;
    private int q;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends p70 {
        Object p;
        Object q;
        Object r;
        Object s;
        Object t;
        /* synthetic */ Object u;
        int w;

        a(n70 n70Var) {
            super(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            this.u = obj;
            this.w |= Integer.MIN_VALUE;
            return ph2.this.b(null, this);
        }
    }

    public ph2(Object obj) {
        this._state = obj;
    }

    private final boolean r(Object obj, Object obj2) {
        int i;
        x[] o;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = r;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !v11.a(obj3, obj)) {
                return false;
            }
            if (v11.a(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i2 = this.q;
            if ((i2 & 1) != 0) {
                this.q = i2 + 2;
                return true;
            }
            int i3 = i2 + 1;
            this.q = i3;
            x[] o2 = o();
            qu2 qu2Var = qu2.a;
            while (true) {
                rh2[] rh2VarArr = (rh2[]) o2;
                if (rh2VarArr != null) {
                    for (rh2 rh2Var : rh2VarArr) {
                        if (rh2Var != null) {
                            rh2Var.g();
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
                    qu2 qu2Var2 = qu2.a;
                }
                o2 = o;
                i3 = i;
            }
        }
    }

    @Override // defpackage.ii1, defpackage.wn0
    public Object a(Object obj, n70 n70Var) {
        setValue(obj);
        return qu2.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x00bc, code lost:
    
        if (defpackage.v11.a(r11, r12) == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00ef, code lost:
    
        if (r12 == r1) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0093, code lost:
    
        if (((defpackage.pj2) r11).b(r0) == r1) goto L54;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00b3 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:13:0x003e, B:14:0x00ab, B:16:0x00b3, B:18:0x00b8, B:20:0x00d9, B:22:0x00df, B:26:0x00be, B:29:0x00c5, B:38:0x0060, B:40:0x0073, B:41:0x009c), top: B:7:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00b8 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:13:0x003e, B:14:0x00ab, B:16:0x00b3, B:18:0x00b8, B:20:0x00d9, B:22:0x00df, B:26:0x00be, B:29:0x00c5, B:38:0x0060, B:40:0x0073, B:41:0x009c), top: B:7:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00df A[Catch: all -> 0x0043, TRY_LEAVE, TryCatch #0 {all -> 0x0043, blocks: (B:13:0x003e, B:14:0x00ab, B:16:0x00b3, B:18:0x00b8, B:20:0x00d9, B:22:0x00df, B:26:0x00be, B:29:0x00c5, B:38:0x0060, B:40:0x0073, B:41:0x009c), top: B:7:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v2, types: [x] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1, types: [v] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x00dd -> B:14:0x00ab). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00ef -> B:14:0x00ab). Please report as a decompilation issue!!! */
    @Override // defpackage.re2, defpackage.vn0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b(defpackage.wn0 r11, defpackage.n70 r12) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ph2.b(wn0, n70):java.lang.Object");
    }

    @Override // defpackage.ns0
    public vn0 c(z70 z70Var, int i, jh jhVar) {
        return qh2.d(this, z70Var, i, jhVar);
    }

    @Override // defpackage.ji1
    public boolean d(Object obj, Object obj2) {
        if (obj == null) {
            obj = po1.a;
        }
        if (obj2 == null) {
            obj2 = po1.a;
        }
        return r(obj, obj2);
    }

    @Override // defpackage.ji1, defpackage.oh2
    public Object getValue() {
        qk2 qk2Var = po1.a;
        Object obj = r.get(this);
        if (obj == qk2Var) {
            return null;
        }
        return obj;
    }

    @Override // defpackage.ii1
    public void j() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    @Override // defpackage.ii1
    public boolean l(Object obj) {
        setValue(obj);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.v
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public rh2 h() {
        return new rh2();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.v
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public rh2[] i(int i) {
        return new rh2[i];
    }

    @Override // defpackage.ji1
    public void setValue(Object obj) {
        if (obj == null) {
            obj = po1.a;
        }
        r(null, obj);
    }
}
