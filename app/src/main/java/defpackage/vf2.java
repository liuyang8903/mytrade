package defpackage;

import defpackage.kb2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class vf2 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends mk2 implements zr0 {
        int q;
        private /* synthetic */ Object r;
        final /* synthetic */ zr0 s;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: vf2$a$a, reason: collision with other inner class name */
        static final class C0182a extends mk2 implements zr0 {
            Object q;
            int r;
            private /* synthetic */ Object s;
            final /* synthetic */ wn0 t;
            final /* synthetic */ zr0 u;

            /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
            /* renamed from: vf2$a$a$a, reason: collision with other inner class name */
            static final class C0183a extends mk2 implements zr0 {
                int q;
                final /* synthetic */ mj r;
                final /* synthetic */ zr0 s;

                /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
                /* renamed from: vf2$a$a$a$a, reason: collision with other inner class name */
                static final class C0184a extends mk2 implements zr0 {
                    int q;
                    private /* synthetic */ Object r;
                    final /* synthetic */ mj s;
                    final /* synthetic */ zr0 t;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0184a(mj mjVar, zr0 zr0Var, n70 n70Var) {
                        super(2, n70Var);
                        this.s = mjVar;
                        this.t = zr0Var;
                    }

                    @Override // defpackage.zr0
                    /* renamed from: B, reason: merged with bridge method [inline-methods] */
                    public final Object r(l80 l80Var, n70 n70Var) {
                        return ((C0184a) s(l80Var, n70Var)).x(qu2.a);
                    }

                    @Override // defpackage.cc
                    public final n70 s(Object obj, n70 n70Var) {
                        C0184a c0184a = new C0184a(this.s, this.t, n70Var);
                        c0184a.r = obj;
                        return c0184a;
                    }

                    @Override // defpackage.cc
                    public final Object x(Object obj) {
                        Object c = w11.c();
                        int i = this.q;
                        if (i == 0) {
                            g52.b(obj);
                            xf2 xf2Var = new xf2((l80) this.r, this.s);
                            zr0 zr0Var = this.t;
                            this.q = 1;
                            if (zr0Var.r(xf2Var, this) == c) {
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
                C0183a(mj mjVar, zr0 zr0Var, n70 n70Var) {
                    super(2, n70Var);
                    this.r = mjVar;
                    this.s = zr0Var;
                }

                @Override // defpackage.zr0
                /* renamed from: B, reason: merged with bridge method [inline-methods] */
                public final Object r(l80 l80Var, n70 n70Var) {
                    return ((C0183a) s(l80Var, n70Var)).x(qu2.a);
                }

                @Override // defpackage.cc
                public final n70 s(Object obj, n70 n70Var) {
                    return new C0183a(this.r, this.s, n70Var);
                }

                @Override // defpackage.cc
                public final Object x(Object obj) {
                    Object c = w11.c();
                    int i = this.q;
                    try {
                        if (i == 0) {
                            g52.b(obj);
                            C0184a c0184a = new C0184a(this.r, this.s, null);
                            this.q = 1;
                            if (m80.b(c0184a, this) == c) {
                                return c;
                            }
                        } else {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            g52.b(obj);
                        }
                        kb2.a.a(this.r, null, 1, null);
                    } catch (Throwable th) {
                        this.r.t(th);
                    }
                    return qu2.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0182a(wn0 wn0Var, zr0 zr0Var, n70 n70Var) {
                super(2, n70Var);
                this.t = wn0Var;
                this.u = zr0Var;
            }

            @Override // defpackage.zr0
            /* renamed from: B, reason: merged with bridge method [inline-methods] */
            public final Object r(l80 l80Var, n70 n70Var) {
                return ((C0182a) s(l80Var, n70Var)).x(qu2.a);
            }

            @Override // defpackage.cc
            public final n70 s(Object obj, n70 n70Var) {
                C0182a c0182a = new C0182a(this.t, this.u, n70Var);
                c0182a.s = obj;
                return c0182a;
            }

            /* JADX WARN: Code restructure failed: missing block: B:13:0x007b, code lost:
            
                if (r6.a(r13, r12) == r0) goto L20;
             */
            /* JADX WARN: Removed duplicated region for block: B:12:0x006b  */
            /* JADX WARN: Removed duplicated region for block: B:14:0x007e  */
            /* JADX WARN: Removed duplicated region for block: B:9:0x005f  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x007b -> B:6:0x001a). Please report as a decompilation issue!!! */
            @Override // defpackage.cc
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object x(java.lang.Object r13) {
                /*
                    r12 = this;
                    java.lang.Object r0 = defpackage.w11.c()
                    int r1 = r12.r
                    r2 = 2
                    r3 = 1
                    r4 = 0
                    if (r1 == 0) goto L31
                    if (r1 == r3) goto L25
                    if (r1 != r2) goto L1d
                    java.lang.Object r1 = r12.q
                    wj r1 = (defpackage.wj) r1
                    java.lang.Object r5 = r12.s
                    t21 r5 = (defpackage.t21) r5
                    defpackage.g52.b(r13)
                L1a:
                    r13 = r1
                    r1 = r5
                    goto L52
                L1d:
                    java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r13.<init>(r0)
                    throw r13
                L25:
                    java.lang.Object r1 = r12.q
                    wj r1 = (defpackage.wj) r1
                    java.lang.Object r5 = r12.s
                    t21 r5 = (defpackage.t21) r5
                    defpackage.g52.b(r13)
                    goto L63
                L31:
                    defpackage.g52.b(r13)
                    java.lang.Object r13 = r12.s
                    r5 = r13
                    l80 r5 = (defpackage.l80) r5
                    r13 = 0
                    r1 = 6
                    mj r13 = defpackage.xj.b(r13, r4, r4, r1, r4)
                    vf2$a$a$a r8 = new vf2$a$a$a
                    zr0 r1 = r12.u
                    r8.<init>(r13, r1, r4)
                    r9 = 3
                    r10 = 0
                    r6 = 0
                    r7 = 0
                    t21 r1 = defpackage.nh.b(r5, r6, r7, r8, r9, r10)
                    wj r13 = r13.iterator()
                L52:
                    r12.s = r1
                    r12.q = r13
                    r12.r = r3
                    java.lang.Object r5 = r13.b(r12)
                    if (r5 != r0) goto L5f
                    goto L7d
                L5f:
                    r11 = r1
                    r1 = r13
                    r13 = r5
                    r5 = r11
                L63:
                    java.lang.Boolean r13 = (java.lang.Boolean) r13
                    boolean r13 = r13.booleanValue()
                    if (r13 == 0) goto L7e
                    java.lang.Object r13 = r1.next()
                    wn0 r6 = r12.t
                    r12.s = r5
                    r12.q = r1
                    r12.r = r2
                    java.lang.Object r13 = r6.a(r13, r12)
                    if (r13 != r0) goto L1a
                L7d:
                    return r0
                L7e:
                    t21.a.a(r5, r4, r3, r4)
                    qu2 r13 = defpackage.qu2.a
                    return r13
                */
                throw new UnsupportedOperationException("Method not decompiled: vf2.a.C0182a.x(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(zr0 zr0Var, n70 n70Var) {
            super(2, n70Var);
            this.s = zr0Var;
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(wn0 wn0Var, n70 n70Var) {
            return ((a) s(wn0Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            a aVar = new a(this.s, n70Var);
            aVar.r = obj;
            return aVar;
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            Object c = w11.c();
            int i = this.q;
            if (i == 0) {
                g52.b(obj);
                C0182a c0182a = new C0182a((wn0) this.r, this.s, null);
                this.q = 1;
                if (m80.b(c0182a, this) == c) {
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

    public static final vn0 a(zr0 zr0Var) {
        v11.e(zr0Var, "block");
        return fo0.b(bo0.t(new a(zr0Var, null)), -2, null, 2, null);
    }
}
