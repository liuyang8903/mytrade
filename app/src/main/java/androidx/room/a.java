package androidx.room;

import androidx.room.d;
import defpackage.bo0;
import defpackage.c80;
import defpackage.g03;
import defpackage.g52;
import defpackage.l80;
import defpackage.m80;
import defpackage.mj;
import defpackage.mk2;
import defpackage.n70;
import defpackage.oh;
import defpackage.qu2;
import defpackage.r80;
import defpackage.sa0;
import defpackage.t52;
import defpackage.vn0;
import defpackage.w11;
import defpackage.wn0;
import defpackage.xj;
import defpackage.zr0;
import java.util.Set;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class a {
    public static final C0037a a = new C0037a(null);

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    /* renamed from: androidx.room.a$a, reason: collision with other inner class name */
    public static final class C0037a {

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: androidx.room.a$a$a, reason: collision with other inner class name */
        static final class C0038a extends mk2 implements zr0 {
            int q;
            private /* synthetic */ Object r;
            final /* synthetic */ boolean s;
            final /* synthetic */ t52 t;
            final /* synthetic */ String[] u;
            final /* synthetic */ Callable v;

            /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
            /* renamed from: androidx.room.a$a$a$a, reason: collision with other inner class name */
            static final class C0039a extends mk2 implements zr0 {
                int q;
                private /* synthetic */ Object r;
                final /* synthetic */ boolean s;
                final /* synthetic */ t52 t;
                final /* synthetic */ wn0 u;
                final /* synthetic */ String[] v;
                final /* synthetic */ Callable w;

                /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
                /* renamed from: androidx.room.a$a$a$a$a, reason: collision with other inner class name */
                static final class C0040a extends mk2 implements zr0 {
                    Object q;
                    int r;
                    final /* synthetic */ t52 s;
                    final /* synthetic */ b t;
                    final /* synthetic */ mj u;
                    final /* synthetic */ Callable v;
                    final /* synthetic */ mj w;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0040a(t52 t52Var, b bVar, mj mjVar, Callable callable, mj mjVar2, n70 n70Var) {
                        super(2, n70Var);
                        this.s = t52Var;
                        this.t = bVar;
                        this.u = mjVar;
                        this.v = callable;
                        this.w = mjVar2;
                    }

                    @Override // defpackage.zr0
                    /* renamed from: B, reason: merged with bridge method [inline-methods] */
                    public final Object r(l80 l80Var, n70 n70Var) {
                        return ((C0040a) s(l80Var, n70Var)).x(qu2.a);
                    }

                    @Override // defpackage.cc
                    public final n70 s(Object obj, n70 n70Var) {
                        return new C0040a(this.s, this.t, this.u, this.v, this.w, n70Var);
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:18:0x0066, code lost:
                    
                        if (r4.l(r7, r6) == r0) goto L26;
                     */
                    /* JADX WARN: Removed duplicated region for block: B:11:0x0047  */
                    /* JADX WARN: Removed duplicated region for block: B:14:0x0048  */
                    /* JADX WARN: Removed duplicated region for block: B:17:0x0053 A[Catch: all -> 0x0017, TRY_LEAVE, TryCatch #0 {all -> 0x0017, blocks: (B:7:0x0012, B:9:0x003d, B:15:0x004b, B:17:0x0053, B:25:0x0025, B:27:0x0037), top: B:2:0x0008 }] */
                    /* JADX WARN: Removed duplicated region for block: B:19:0x0069  */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0066 -> B:8:0x0015). Please report as a decompilation issue!!! */
                    @Override // defpackage.cc
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public final java.lang.Object x(java.lang.Object r7) {
                        /*
                            r6 = this;
                            java.lang.Object r0 = defpackage.w11.c()
                            int r1 = r6.r
                            r2 = 2
                            r3 = 1
                            if (r1 == 0) goto L29
                            if (r1 == r3) goto L21
                            if (r1 != r2) goto L19
                            java.lang.Object r1 = r6.q
                            wj r1 = (defpackage.wj) r1
                            defpackage.g52.b(r7)     // Catch: java.lang.Throwable -> L17
                        L15:
                            r7 = r1
                            goto L3d
                        L17:
                            r7 = move-exception
                            goto L77
                        L19:
                            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                            r7.<init>(r0)
                            throw r7
                        L21:
                            java.lang.Object r1 = r6.q
                            wj r1 = (defpackage.wj) r1
                            defpackage.g52.b(r7)     // Catch: java.lang.Throwable -> L17
                            goto L4b
                        L29:
                            defpackage.g52.b(r7)
                            t52 r7 = r6.s
                            androidx.room.d r7 = r7.m()
                            androidx.room.a$a$a$a$b r1 = r6.t
                            r7.c(r1)
                            mj r7 = r6.u     // Catch: java.lang.Throwable -> L17
                            wj r7 = r7.iterator()     // Catch: java.lang.Throwable -> L17
                        L3d:
                            r6.q = r7     // Catch: java.lang.Throwable -> L17
                            r6.r = r3     // Catch: java.lang.Throwable -> L17
                            java.lang.Object r1 = r7.b(r6)     // Catch: java.lang.Throwable -> L17
                            if (r1 != r0) goto L48
                            goto L68
                        L48:
                            r5 = r1
                            r1 = r7
                            r7 = r5
                        L4b:
                            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L17
                            boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> L17
                            if (r7 == 0) goto L69
                            r1.next()     // Catch: java.lang.Throwable -> L17
                            java.util.concurrent.Callable r7 = r6.v     // Catch: java.lang.Throwable -> L17
                            java.lang.Object r7 = r7.call()     // Catch: java.lang.Throwable -> L17
                            mj r4 = r6.w     // Catch: java.lang.Throwable -> L17
                            r6.q = r1     // Catch: java.lang.Throwable -> L17
                            r6.r = r2     // Catch: java.lang.Throwable -> L17
                            java.lang.Object r7 = r4.l(r7, r6)     // Catch: java.lang.Throwable -> L17
                            if (r7 != r0) goto L15
                        L68:
                            return r0
                        L69:
                            t52 r7 = r6.s
                            androidx.room.d r7 = r7.m()
                            androidx.room.a$a$a$a$b r0 = r6.t
                            r7.n(r0)
                            qu2 r7 = defpackage.qu2.a
                            return r7
                        L77:
                            t52 r0 = r6.s
                            androidx.room.d r0 = r0.m()
                            androidx.room.a$a$a$a$b r1 = r6.t
                            r0.n(r1)
                            throw r7
                        */
                        throw new UnsupportedOperationException("Method not decompiled: androidx.room.a.C0037a.C0038a.C0039a.C0040a.x(java.lang.Object):java.lang.Object");
                    }
                }

                /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
                /* renamed from: androidx.room.a$a$a$a$b */
                public static final class b extends d.c {
                    final /* synthetic */ mj b;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    b(String[] strArr, mj mjVar) {
                        super(strArr);
                        this.b = mjVar;
                    }

                    @Override // androidx.room.d.c
                    public void c(Set set) {
                        this.b.y(qu2.a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0039a(boolean z, t52 t52Var, wn0 wn0Var, String[] strArr, Callable callable, n70 n70Var) {
                    super(2, n70Var);
                    this.s = z;
                    this.t = t52Var;
                    this.u = wn0Var;
                    this.v = strArr;
                    this.w = callable;
                }

                @Override // defpackage.zr0
                /* renamed from: B, reason: merged with bridge method [inline-methods] */
                public final Object r(l80 l80Var, n70 n70Var) {
                    return ((C0039a) s(l80Var, n70Var)).x(qu2.a);
                }

                @Override // defpackage.cc
                public final n70 s(Object obj, n70 n70Var) {
                    C0039a c0039a = new C0039a(this.s, this.t, this.u, this.v, this.w, n70Var);
                    c0039a.r = obj;
                    return c0039a;
                }

                @Override // defpackage.cc
                public final Object x(Object obj) {
                    Object c = w11.c();
                    int i = this.q;
                    if (i == 0) {
                        g52.b(obj);
                        l80 l80Var = (l80) this.r;
                        mj b2 = xj.b(-1, null, null, 6, null);
                        b bVar = new b(this.v, b2);
                        b2.y(qu2.a);
                        g03.a(l80Var.L().b(f.m));
                        c80 b3 = this.s ? r80.b(this.t) : r80.a(this.t);
                        mj b4 = xj.b(0, null, null, 7, null);
                        oh.b(l80Var, b3, null, new C0040a(this.t, bVar, b2, this.w, b4, null), 2, null);
                        wn0 wn0Var = this.u;
                        this.q = 1;
                        if (bo0.n(wn0Var, b4, this) == c) {
                            return c;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        g52.b(obj);
                    }
                    return qu2.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0038a(boolean z, t52 t52Var, String[] strArr, Callable callable, n70 n70Var) {
                super(2, n70Var);
                this.s = z;
                this.t = t52Var;
                this.u = strArr;
                this.v = callable;
            }

            @Override // defpackage.zr0
            /* renamed from: B, reason: merged with bridge method [inline-methods] */
            public final Object r(wn0 wn0Var, n70 n70Var) {
                return ((C0038a) s(wn0Var, n70Var)).x(qu2.a);
            }

            @Override // defpackage.cc
            public final n70 s(Object obj, n70 n70Var) {
                C0038a c0038a = new C0038a(this.s, this.t, this.u, this.v, n70Var);
                c0038a.r = obj;
                return c0038a;
            }

            @Override // defpackage.cc
            public final Object x(Object obj) {
                Object c = w11.c();
                int i = this.q;
                if (i == 0) {
                    g52.b(obj);
                    C0039a c0039a = new C0039a(this.s, this.t, (wn0) this.r, this.u, this.v, null);
                    this.q = 1;
                    if (m80.b(c0039a, this) == c) {
                        return c;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    g52.b(obj);
                }
                return qu2.a;
            }
        }

        public /* synthetic */ C0037a(sa0 sa0Var) {
            this();
        }

        public final vn0 a(t52 t52Var, boolean z, String[] strArr, Callable callable) {
            return bo0.t(new C0038a(z, t52Var, strArr, callable, null));
        }

        private C0037a() {
        }
    }

    public static final vn0 a(t52 t52Var, boolean z, String[] strArr, Callable callable) {
        return a.a(t52Var, z, strArr, callable);
    }
}
