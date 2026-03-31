package androidx.lifecycle;

import androidx.lifecycle.i;
import defpackage.ai;
import defpackage.b83;
import defpackage.bf2;
import defpackage.bw0;
import defpackage.ci;
import defpackage.dg0;
import defpackage.hd2;
import defpackage.k61;
import defpackage.l61;
import defpackage.lg1;
import defpackage.mj;
import defpackage.no1;
import defpackage.nw2;
import defpackage.ob1;
import defpackage.p71;
import defpackage.s80;
import defpackage.w90;
import defpackage.we2;
import defpackage.x90;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class v {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends nw2 implements bw0 {
        int n;
        private /* synthetic */ Object o;
        final /* synthetic */ i p;
        final /* synthetic */ i.b q;
        final /* synthetic */ bw0 r;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: androidx.lifecycle.v$a$a, reason: collision with other inner class name */
        static final class C0027a extends nw2 implements bw0 {
            Object n;
            Object o;
            Object p;
            Object q;
            Object r;
            Object s;
            int t;
            final /* synthetic */ i u;
            final /* synthetic */ i.b v;
            final /* synthetic */ w90 w;
            final /* synthetic */ bw0 x;

            /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
            /* renamed from: androidx.lifecycle.v$a$a$a, reason: collision with other inner class name */
            static final class C0028a implements l {
                final /* synthetic */ i.a m;
                final /* synthetic */ hd2 n;
                final /* synthetic */ w90 o;
                final /* synthetic */ i.a p;
                final /* synthetic */ mj q;
                final /* synthetic */ no1 r;
                final /* synthetic */ bw0 s;

                /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
                /* renamed from: androidx.lifecycle.v$a$a$a$a, reason: collision with other inner class name */
                static final class C0029a extends nw2 implements bw0 {
                    Object n;
                    Object o;
                    int p;
                    final /* synthetic */ no1 q;
                    final /* synthetic */ bw0 r;

                    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
                    /* renamed from: androidx.lifecycle.v$a$a$a$a$a, reason: collision with other inner class name */
                    static final class C0030a extends nw2 implements bw0 {
                        int n;
                        private /* synthetic */ Object o;
                        final /* synthetic */ bw0 p;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        C0030a(bw0 bw0Var, s80 s80Var) {
                            super(2, s80Var);
                            this.p = bw0Var;
                        }

                        @Override // defpackage.hc
                        public final s80 create(Object obj, s80 s80Var) {
                            C0030a c0030a = new C0030a(this.p, s80Var);
                            c0030a.o = obj;
                            return c0030a;
                        }

                        @Override // defpackage.hc
                        public final Object invokeSuspend(Object obj) {
                            Object e = l61.e();
                            int i = this.n;
                            if (i == 0) {
                                bf2.b(obj);
                                w90 w90Var = (w90) this.o;
                                bw0 bw0Var = this.p;
                                this.n = 1;
                                if (bw0Var.invoke(w90Var, this) == e) {
                                    return e;
                                }
                            } else {
                                if (i != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                bf2.b(obj);
                            }
                            return b83.a;
                        }

                        @Override // defpackage.bw0
                        /* renamed from: o, reason: merged with bridge method [inline-methods] */
                        public final Object invoke(w90 w90Var, s80 s80Var) {
                            return ((C0030a) create(w90Var, s80Var)).invokeSuspend(b83.a);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0029a(no1 no1Var, bw0 bw0Var, s80 s80Var) {
                        super(2, s80Var);
                        this.q = no1Var;
                        this.r = bw0Var;
                    }

                    @Override // defpackage.hc
                    public final s80 create(Object obj, s80 s80Var) {
                        return new C0029a(this.q, this.r, s80Var);
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:28:0x003f, code lost:
                    
                        if (r7.g(null, r6) == r0) goto L19;
                     */
                    @Override // defpackage.hc
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                        /*
                            r6 = this;
                            java.lang.Object r0 = defpackage.l61.e()
                            int r1 = r6.p
                            r2 = 2
                            r3 = 1
                            r4 = 0
                            if (r1 == 0) goto L2e
                            if (r1 == r3) goto L21
                            if (r1 != r2) goto L19
                            java.lang.Object r0 = r6.n
                            no1 r0 = (defpackage.no1) r0
                            defpackage.bf2.b(r7)     // Catch: java.lang.Throwable -> L17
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
                            java.lang.Object r1 = r6.o
                            bw0 r1 = (defpackage.bw0) r1
                            java.lang.Object r3 = r6.n
                            no1 r3 = (defpackage.no1) r3
                            defpackage.bf2.b(r7)
                            r7 = r3
                            goto L42
                        L2e:
                            defpackage.bf2.b(r7)
                            no1 r7 = r6.q
                            bw0 r1 = r6.r
                            r6.n = r7
                            r6.o = r1
                            r6.p = r3
                            java.lang.Object r3 = r7.g(r4, r6)
                            if (r3 != r0) goto L42
                            goto L53
                        L42:
                            androidx.lifecycle.v$a$a$a$a$a r3 = new androidx.lifecycle.v$a$a$a$a$a     // Catch: java.lang.Throwable -> L5d
                            r3.<init>(r1, r4)     // Catch: java.lang.Throwable -> L5d
                            r6.n = r7     // Catch: java.lang.Throwable -> L5d
                            r6.o = r4     // Catch: java.lang.Throwable -> L5d
                            r6.p = r2     // Catch: java.lang.Throwable -> L5d
                            java.lang.Object r1 = defpackage.x90.d(r3, r6)     // Catch: java.lang.Throwable -> L5d
                            if (r1 != r0) goto L54
                        L53:
                            return r0
                        L54:
                            r0 = r7
                        L55:
                            b83 r7 = defpackage.b83.a     // Catch: java.lang.Throwable -> L17
                            r0.e(r4)
                            b83 r7 = defpackage.b83.a
                            return r7
                        L5d:
                            r0 = move-exception
                            r5 = r0
                            r0 = r7
                            r7 = r5
                        L61:
                            r0.e(r4)
                            throw r7
                        */
                        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.v.a.C0027a.C0028a.C0029a.invokeSuspend(java.lang.Object):java.lang.Object");
                    }

                    @Override // defpackage.bw0
                    /* renamed from: o, reason: merged with bridge method [inline-methods] */
                    public final Object invoke(w90 w90Var, s80 s80Var) {
                        return ((C0029a) create(w90Var, s80Var)).invokeSuspend(b83.a);
                    }
                }

                C0028a(i.a aVar, hd2 hd2Var, w90 w90Var, i.a aVar2, mj mjVar, no1 no1Var, bw0 bw0Var) {
                    this.m = aVar;
                    this.n = hd2Var;
                    this.o = w90Var;
                    this.p = aVar2;
                    this.q = mjVar;
                    this.r = no1Var;
                    this.s = bw0Var;
                }

                @Override // androidx.lifecycle.l
                public final void b(ob1 ob1Var, i.a aVar) {
                    p71 b;
                    k61.e(ob1Var, "<unused var>");
                    k61.e(aVar, "event");
                    if (aVar == this.m) {
                        hd2 hd2Var = this.n;
                        b = ci.b(this.o, null, null, new C0029a(this.r, this.s, null), 3, null);
                        hd2Var.m = b;
                        return;
                    }
                    if (aVar == this.p) {
                        p71 p71Var = (p71) this.n.m;
                        if (p71Var != null) {
                            p71.a.a(p71Var, null, 1, null);
                        }
                        this.n.m = null;
                    }
                    if (aVar == i.a.ON_DESTROY) {
                        mj mjVar = this.q;
                        we2.a aVar2 = we2.n;
                        mjVar.resumeWith(we2.b(b83.a));
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0027a(i iVar, i.b bVar, w90 w90Var, bw0 bw0Var, s80 s80Var) {
                super(2, s80Var);
                this.u = iVar;
                this.v = bVar;
                this.w = w90Var;
                this.x = bw0Var;
            }

            @Override // defpackage.hc
            public final s80 create(Object obj, s80 s80Var) {
                return new C0027a(this.u, this.v, this.w, this.x, s80Var);
            }

            /* JADX WARN: Removed duplicated region for block: B:21:0x00c6  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x00cf  */
            /* JADX WARN: Removed duplicated region for block: B:26:? A[SYNTHETIC] */
            @Override // defpackage.hc
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r14) {
                /*
                    r13 = this;
                    java.lang.Object r0 = defpackage.l61.e()
                    int r1 = r13.t
                    r2 = 0
                    r3 = 1
                    if (r1 == 0) goto L37
                    if (r1 != r3) goto L2f
                    java.lang.Object r0 = r13.s
                    bw0 r0 = (defpackage.bw0) r0
                    java.lang.Object r0 = r13.r
                    w90 r0 = (defpackage.w90) r0
                    java.lang.Object r0 = r13.q
                    androidx.lifecycle.i r0 = (androidx.lifecycle.i) r0
                    java.lang.Object r0 = r13.p
                    androidx.lifecycle.i$b r0 = (androidx.lifecycle.i.b) r0
                    java.lang.Object r0 = r13.o
                    r1 = r0
                    hd2 r1 = (defpackage.hd2) r1
                    java.lang.Object r0 = r13.n
                    r4 = r0
                    hd2 r4 = (defpackage.hd2) r4
                    defpackage.bf2.b(r14)     // Catch: java.lang.Throwable -> L2b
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
                    defpackage.bf2.b(r14)
                    androidx.lifecycle.i r14 = r13.u
                    androidx.lifecycle.i$b r14 = r14.b()
                    androidx.lifecycle.i$b r1 = androidx.lifecycle.i.b.m
                    if (r14 != r1) goto L47
                    b83 r14 = defpackage.b83.a
                    return r14
                L47:
                    hd2 r6 = new hd2
                    r6.<init>()
                    hd2 r1 = new hd2
                    r1.<init>()
                    androidx.lifecycle.i$b r14 = r13.v     // Catch: java.lang.Throwable -> La1
                    androidx.lifecycle.i r12 = r13.u     // Catch: java.lang.Throwable -> La1
                    w90 r7 = r13.w     // Catch: java.lang.Throwable -> La1
                    bw0 r11 = r13.x     // Catch: java.lang.Throwable -> La1
                    r13.n = r6     // Catch: java.lang.Throwable -> La1
                    r13.o = r1     // Catch: java.lang.Throwable -> La1
                    r13.p = r14     // Catch: java.lang.Throwable -> La1
                    r13.q = r12     // Catch: java.lang.Throwable -> La1
                    r13.r = r7     // Catch: java.lang.Throwable -> La1
                    r13.s = r11     // Catch: java.lang.Throwable -> La1
                    r13.t = r3     // Catch: java.lang.Throwable -> La1
                    oj r9 = new oj     // Catch: java.lang.Throwable -> La1
                    s80 r4 = defpackage.l61.c(r13)     // Catch: java.lang.Throwable -> La1
                    r9.<init>(r4, r3)     // Catch: java.lang.Throwable -> La1
                    r9.E()     // Catch: java.lang.Throwable -> La1
                    androidx.lifecycle.i$a$a r4 = androidx.lifecycle.i.a.Companion     // Catch: java.lang.Throwable -> La1
                    androidx.lifecycle.i$a r5 = r4.c(r14)     // Catch: java.lang.Throwable -> La1
                    androidx.lifecycle.i$a r8 = r4.a(r14)     // Catch: java.lang.Throwable -> La1
                    r14 = 0
                    no1 r10 = defpackage.to1.b(r14, r3, r2)     // Catch: java.lang.Throwable -> La1
                    androidx.lifecycle.v$a$a$a r4 = new androidx.lifecycle.v$a$a$a     // Catch: java.lang.Throwable -> La1
                    r4.<init>(r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> La1
                    r1.m = r4     // Catch: java.lang.Throwable -> La1
                    java.lang.String r14 = "null cannot be cast to non-null type androidx.lifecycle.LifecycleEventObserver"
                    defpackage.k61.c(r4, r14)     // Catch: java.lang.Throwable -> La1
                    androidx.lifecycle.l r4 = (androidx.lifecycle.l) r4     // Catch: java.lang.Throwable -> La1
                    r12.a(r4)     // Catch: java.lang.Throwable -> La1
                    java.lang.Object r14 = r9.x()     // Catch: java.lang.Throwable -> La1
                    java.lang.Object r4 = defpackage.l61.e()     // Catch: java.lang.Throwable -> La1
                    if (r14 != r4) goto La5
                    defpackage.jc0.c(r13)     // Catch: java.lang.Throwable -> La1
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
                    p71 r14 = (defpackage.p71) r14
                    if (r14 == 0) goto Lb2
                    p71.a.a(r14, r2, r3, r2)
                Lb2:
                    java.lang.Object r14 = r1.m
                    androidx.lifecycle.l r14 = (androidx.lifecycle.l) r14
                    if (r14 == 0) goto Lbd
                    androidx.lifecycle.i r0 = r13.u
                    r0.d(r14)
                Lbd:
                    b83 r14 = defpackage.b83.a
                    return r14
                Lc0:
                    java.lang.Object r0 = r4.m
                    p71 r0 = (defpackage.p71) r0
                    if (r0 == 0) goto Lc9
                    p71.a.a(r0, r2, r3, r2)
                Lc9:
                    java.lang.Object r0 = r1.m
                    androidx.lifecycle.l r0 = (androidx.lifecycle.l) r0
                    if (r0 == 0) goto Ld4
                    androidx.lifecycle.i r1 = r13.u
                    r1.d(r0)
                Ld4:
                    throw r14
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.v.a.C0027a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // defpackage.bw0
            /* renamed from: o, reason: merged with bridge method [inline-methods] */
            public final Object invoke(w90 w90Var, s80 s80Var) {
                return ((C0027a) create(w90Var, s80Var)).invokeSuspend(b83.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(i iVar, i.b bVar, bw0 bw0Var, s80 s80Var) {
            super(2, s80Var);
            this.p = iVar;
            this.q = bVar;
            this.r = bw0Var;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            a aVar = new a(this.p, this.q, this.r, s80Var);
            aVar.o = obj;
            return aVar;
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                w90 w90Var = (w90) this.o;
                lg1 s0 = dg0.c().s0();
                C0027a c0027a = new C0027a(this.p, this.q, w90Var, this.r, null);
                this.n = 1;
                if (ai.e(s0, c0027a, this) == e) {
                    return e;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
            }
            return b83.a;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((a) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    public static final Object a(ob1 ob1Var, i.b bVar, bw0 bw0Var, s80 s80Var) {
        Object b = b(ob1Var.G(), bVar, bw0Var, s80Var);
        return b == l61.e() ? b : b83.a;
    }

    public static final Object b(i iVar, i.b bVar, bw0 bw0Var, s80 s80Var) {
        if (bVar == i.b.n) {
            throw new IllegalArgumentException("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.");
        }
        if (iVar.b() == i.b.m) {
            return b83.a;
        }
        Object d = x90.d(new a(iVar, bVar, bw0Var, null), s80Var);
        return d == l61.e() ? d : b83.a;
    }
}
