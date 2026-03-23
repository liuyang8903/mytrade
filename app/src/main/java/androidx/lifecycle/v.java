package androidx.lifecycle;

import androidx.lifecycle.i;
import defpackage.ae0;
import defpackage.b52;
import defpackage.g52;
import defpackage.jb1;
import defpackage.ki1;
import defpackage.l80;
import defpackage.m80;
import defpackage.mk2;
import defpackage.n70;
import defpackage.nh;
import defpackage.oh;
import defpackage.p32;
import defpackage.p61;
import defpackage.qu2;
import defpackage.t21;
import defpackage.v11;
import defpackage.w11;
import defpackage.wi;
import defpackage.zr0;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class v {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends mk2 implements zr0 {
        int q;
        private /* synthetic */ Object r;
        final /* synthetic */ i s;
        final /* synthetic */ i.b t;
        final /* synthetic */ zr0 u;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: androidx.lifecycle.v$a$a, reason: collision with other inner class name */
        static final class C0028a extends mk2 implements zr0 {
            final /* synthetic */ zr0 A;
            Object q;
            Object r;
            Object s;
            Object t;
            Object u;
            Object v;
            int w;
            final /* synthetic */ i x;
            final /* synthetic */ i.b y;
            final /* synthetic */ l80 z;

            /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
            /* renamed from: androidx.lifecycle.v$a$a$a, reason: collision with other inner class name */
            static final class C0029a implements l {
                final /* synthetic */ i.a m;
                final /* synthetic */ p32 n;
                final /* synthetic */ l80 o;
                final /* synthetic */ i.a p;
                final /* synthetic */ wi q;
                final /* synthetic */ ki1 r;
                final /* synthetic */ zr0 s;

                /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
                /* renamed from: androidx.lifecycle.v$a$a$a$a, reason: collision with other inner class name */
                static final class C0030a extends mk2 implements zr0 {
                    Object q;
                    Object r;
                    int s;
                    final /* synthetic */ ki1 t;
                    final /* synthetic */ zr0 u;

                    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
                    /* renamed from: androidx.lifecycle.v$a$a$a$a$a, reason: collision with other inner class name */
                    static final class C0031a extends mk2 implements zr0 {
                        int q;
                        private /* synthetic */ Object r;
                        final /* synthetic */ zr0 s;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        C0031a(zr0 zr0Var, n70 n70Var) {
                            super(2, n70Var);
                            this.s = zr0Var;
                        }

                        @Override // defpackage.zr0
                        /* renamed from: B, reason: merged with bridge method [inline-methods] */
                        public final Object r(l80 l80Var, n70 n70Var) {
                            return ((C0031a) s(l80Var, n70Var)).x(qu2.a);
                        }

                        @Override // defpackage.cc
                        public final n70 s(Object obj, n70 n70Var) {
                            C0031a c0031a = new C0031a(this.s, n70Var);
                            c0031a.r = obj;
                            return c0031a;
                        }

                        @Override // defpackage.cc
                        public final Object x(Object obj) {
                            Object c = w11.c();
                            int i = this.q;
                            if (i == 0) {
                                g52.b(obj);
                                l80 l80Var = (l80) this.r;
                                zr0 zr0Var = this.s;
                                this.q = 1;
                                if (zr0Var.r(l80Var, this) == c) {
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
                    C0030a(ki1 ki1Var, zr0 zr0Var, n70 n70Var) {
                        super(2, n70Var);
                        this.t = ki1Var;
                        this.u = zr0Var;
                    }

                    @Override // defpackage.zr0
                    /* renamed from: B, reason: merged with bridge method [inline-methods] */
                    public final Object r(l80 l80Var, n70 n70Var) {
                        return ((C0030a) s(l80Var, n70Var)).x(qu2.a);
                    }

                    @Override // defpackage.cc
                    public final n70 s(Object obj, n70 n70Var) {
                        return new C0030a(this.t, this.u, n70Var);
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:28:0x003f, code lost:
                    
                        if (r7.b(null, r6) == r0) goto L19;
                     */
                    @Override // defpackage.cc
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public final java.lang.Object x(java.lang.Object r7) {
                        /*
                            r6 = this;
                            java.lang.Object r0 = defpackage.w11.c()
                            int r1 = r6.s
                            r2 = 2
                            r3 = 1
                            r4 = 0
                            if (r1 == 0) goto L2e
                            if (r1 == r3) goto L21
                            if (r1 != r2) goto L19
                            java.lang.Object r0 = r6.q
                            ki1 r0 = (defpackage.ki1) r0
                            defpackage.g52.b(r7)     // Catch: java.lang.Throwable -> L17
                            goto L55
                        L17:
                            r7 = move-exception
                            goto L61
                        L19:
                            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                            r7.<init>(r0)
                            throw r7
                        L21:
                            java.lang.Object r1 = r6.r
                            zr0 r1 = (defpackage.zr0) r1
                            java.lang.Object r3 = r6.q
                            ki1 r3 = (defpackage.ki1) r3
                            defpackage.g52.b(r7)
                            r7 = r3
                            goto L42
                        L2e:
                            defpackage.g52.b(r7)
                            ki1 r7 = r6.t
                            zr0 r1 = r6.u
                            r6.q = r7
                            r6.r = r1
                            r6.s = r3
                            java.lang.Object r3 = r7.b(r4, r6)
                            if (r3 != r0) goto L42
                            goto L53
                        L42:
                            androidx.lifecycle.v$a$a$a$a$a r3 = new androidx.lifecycle.v$a$a$a$a$a     // Catch: java.lang.Throwable -> L5d
                            r3.<init>(r1, r4)     // Catch: java.lang.Throwable -> L5d
                            r6.q = r7     // Catch: java.lang.Throwable -> L5d
                            r6.r = r4     // Catch: java.lang.Throwable -> L5d
                            r6.s = r2     // Catch: java.lang.Throwable -> L5d
                            java.lang.Object r1 = defpackage.m80.b(r3, r6)     // Catch: java.lang.Throwable -> L5d
                            if (r1 != r0) goto L54
                        L53:
                            return r0
                        L54:
                            r0 = r7
                        L55:
                            qu2 r7 = defpackage.qu2.a     // Catch: java.lang.Throwable -> L17
                            r0.a(r4)
                            qu2 r7 = defpackage.qu2.a
                            return r7
                        L5d:
                            r0 = move-exception
                            r5 = r0
                            r0 = r7
                            r7 = r5
                        L61:
                            r0.a(r4)
                            throw r7
                        */
                        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.v.a.C0028a.C0029a.C0030a.x(java.lang.Object):java.lang.Object");
                    }
                }

                C0029a(i.a aVar, p32 p32Var, l80 l80Var, i.a aVar2, wi wiVar, ki1 ki1Var, zr0 zr0Var) {
                    this.m = aVar;
                    this.n = p32Var;
                    this.o = l80Var;
                    this.p = aVar2;
                    this.q = wiVar;
                    this.r = ki1Var;
                    this.s = zr0Var;
                }

                @Override // androidx.lifecycle.l
                public final void b(p61 p61Var, i.a aVar) {
                    t21 b;
                    v11.e(p61Var, "<unused var>");
                    v11.e(aVar, "event");
                    if (aVar == this.m) {
                        p32 p32Var = this.n;
                        b = oh.b(this.o, null, null, new C0030a(this.r, this.s, null), 3, null);
                        p32Var.m = b;
                        return;
                    }
                    if (aVar == this.p) {
                        t21 t21Var = (t21) this.n.m;
                        if (t21Var != null) {
                            t21.a.a(t21Var, null, 1, null);
                        }
                        this.n.m = null;
                    }
                    if (aVar == i.a.ON_DESTROY) {
                        wi wiVar = this.q;
                        b52.a aVar2 = b52.m;
                        wiVar.i(b52.a(qu2.a));
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0028a(i iVar, i.b bVar, l80 l80Var, zr0 zr0Var, n70 n70Var) {
                super(2, n70Var);
                this.x = iVar;
                this.y = bVar;
                this.z = l80Var;
                this.A = zr0Var;
            }

            @Override // defpackage.zr0
            /* renamed from: B, reason: merged with bridge method [inline-methods] */
            public final Object r(l80 l80Var, n70 n70Var) {
                return ((C0028a) s(l80Var, n70Var)).x(qu2.a);
            }

            @Override // defpackage.cc
            public final n70 s(Object obj, n70 n70Var) {
                return new C0028a(this.x, this.y, this.z, this.A, n70Var);
            }

            /* JADX WARN: Removed duplicated region for block: B:21:0x00c6  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x00cf  */
            /* JADX WARN: Removed duplicated region for block: B:26:? A[SYNTHETIC] */
            @Override // defpackage.cc
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object x(java.lang.Object r14) {
                /*
                    r13 = this;
                    java.lang.Object r0 = defpackage.w11.c()
                    int r1 = r13.w
                    r2 = 0
                    r3 = 1
                    if (r1 == 0) goto L37
                    if (r1 != r3) goto L2f
                    java.lang.Object r0 = r13.v
                    zr0 r0 = (defpackage.zr0) r0
                    java.lang.Object r0 = r13.u
                    l80 r0 = (defpackage.l80) r0
                    java.lang.Object r0 = r13.t
                    androidx.lifecycle.i r0 = (androidx.lifecycle.i) r0
                    java.lang.Object r0 = r13.s
                    androidx.lifecycle.i$b r0 = (androidx.lifecycle.i.b) r0
                    java.lang.Object r0 = r13.r
                    r1 = r0
                    p32 r1 = (defpackage.p32) r1
                    java.lang.Object r0 = r13.q
                    r4 = r0
                    p32 r4 = (defpackage.p32) r4
                    defpackage.g52.b(r14)     // Catch: java.lang.Throwable -> L2b
                    goto La9
                L2b:
                    r0 = move-exception
                    r14 = r0
                    goto Lc0
                L2f:
                    java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r14.<init>(r0)
                    throw r14
                L37:
                    defpackage.g52.b(r14)
                    androidx.lifecycle.i r14 = r13.x
                    androidx.lifecycle.i$b r14 = r14.b()
                    androidx.lifecycle.i$b r1 = androidx.lifecycle.i.b.m
                    if (r14 != r1) goto L47
                    qu2 r14 = defpackage.qu2.a
                    return r14
                L47:
                    p32 r6 = new p32
                    r6.<init>()
                    p32 r1 = new p32
                    r1.<init>()
                    androidx.lifecycle.i$b r14 = r13.y     // Catch: java.lang.Throwable -> La1
                    androidx.lifecycle.i r12 = r13.x     // Catch: java.lang.Throwable -> La1
                    l80 r7 = r13.z     // Catch: java.lang.Throwable -> La1
                    zr0 r11 = r13.A     // Catch: java.lang.Throwable -> La1
                    r13.q = r6     // Catch: java.lang.Throwable -> La1
                    r13.r = r1     // Catch: java.lang.Throwable -> La1
                    r13.s = r14     // Catch: java.lang.Throwable -> La1
                    r13.t = r12     // Catch: java.lang.Throwable -> La1
                    r13.u = r7     // Catch: java.lang.Throwable -> La1
                    r13.v = r11     // Catch: java.lang.Throwable -> La1
                    r13.w = r3     // Catch: java.lang.Throwable -> La1
                    xi r9 = new xi     // Catch: java.lang.Throwable -> La1
                    n70 r4 = defpackage.w11.b(r13)     // Catch: java.lang.Throwable -> La1
                    r9.<init>(r4, r3)     // Catch: java.lang.Throwable -> La1
                    r9.D()     // Catch: java.lang.Throwable -> La1
                    androidx.lifecycle.i$a$a r4 = androidx.lifecycle.i.a.Companion     // Catch: java.lang.Throwable -> La1
                    androidx.lifecycle.i$a r5 = r4.c(r14)     // Catch: java.lang.Throwable -> La1
                    androidx.lifecycle.i$a r8 = r4.a(r14)     // Catch: java.lang.Throwable -> La1
                    r14 = 0
                    ki1 r10 = defpackage.mi1.b(r14, r3, r2)     // Catch: java.lang.Throwable -> La1
                    androidx.lifecycle.v$a$a$a r4 = new androidx.lifecycle.v$a$a$a     // Catch: java.lang.Throwable -> La1
                    r4.<init>(r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> La1
                    r1.m = r4     // Catch: java.lang.Throwable -> La1
                    java.lang.String r14 = "null cannot be cast to non-null type androidx.lifecycle.LifecycleEventObserver"
                    defpackage.v11.c(r4, r14)     // Catch: java.lang.Throwable -> La1
                    androidx.lifecycle.l r4 = (androidx.lifecycle.l) r4     // Catch: java.lang.Throwable -> La1
                    r12.a(r4)     // Catch: java.lang.Throwable -> La1
                    java.lang.Object r14 = r9.z()     // Catch: java.lang.Throwable -> La1
                    java.lang.Object r4 = defpackage.w11.c()     // Catch: java.lang.Throwable -> La1
                    if (r14 != r4) goto La5
                    defpackage.la0.c(r13)     // Catch: java.lang.Throwable -> La1
                    goto La5
                La1:
                    r0 = move-exception
                    r14 = r0
                    r4 = r6
                    goto Lc0
                La5:
                    if (r14 != r0) goto La8
                    return r0
                La8:
                    r4 = r6
                La9:
                    java.lang.Object r14 = r4.m
                    t21 r14 = (defpackage.t21) r14
                    if (r14 == 0) goto Lb2
                    t21.a.a(r14, r2, r3, r2)
                Lb2:
                    java.lang.Object r14 = r1.m
                    androidx.lifecycle.l r14 = (androidx.lifecycle.l) r14
                    if (r14 == 0) goto Lbd
                    androidx.lifecycle.i r0 = r13.x
                    r0.d(r14)
                Lbd:
                    qu2 r14 = defpackage.qu2.a
                    return r14
                Lc0:
                    java.lang.Object r0 = r4.m
                    t21 r0 = (defpackage.t21) r0
                    if (r0 == 0) goto Lc9
                    t21.a.a(r0, r2, r3, r2)
                Lc9:
                    java.lang.Object r0 = r1.m
                    androidx.lifecycle.l r0 = (androidx.lifecycle.l) r0
                    if (r0 == 0) goto Ld4
                    androidx.lifecycle.i r1 = r13.x
                    r1.d(r0)
                Ld4:
                    throw r14
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.v.a.C0028a.x(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(i iVar, i.b bVar, zr0 zr0Var, n70 n70Var) {
            super(2, n70Var);
            this.s = iVar;
            this.t = bVar;
            this.u = zr0Var;
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(l80 l80Var, n70 n70Var) {
            return ((a) s(l80Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            a aVar = new a(this.s, this.t, this.u, n70Var);
            aVar.r = obj;
            return aVar;
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            Object c = w11.c();
            int i = this.q;
            if (i == 0) {
                g52.b(obj);
                l80 l80Var = (l80) this.r;
                jb1 j0 = ae0.c().j0();
                C0028a c0028a = new C0028a(this.s, this.t, l80Var, this.u, null);
                this.q = 1;
                if (nh.c(j0, c0028a, this) == c) {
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

    public static final Object a(p61 p61Var, i.b bVar, zr0 zr0Var, n70 n70Var) {
        Object b = b(p61Var.E(), bVar, zr0Var, n70Var);
        return b == w11.c() ? b : qu2.a;
    }

    public static final Object b(i iVar, i.b bVar, zr0 zr0Var, n70 n70Var) {
        if (bVar == i.b.n) {
            throw new IllegalArgumentException("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.");
        }
        if (iVar.b() == i.b.m) {
            return qu2.a;
        }
        Object b = m80.b(new a(iVar, bVar, zr0Var, null), n70Var);
        return b == w11.c() ? b : qu2.a;
    }
}
