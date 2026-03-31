package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract /* synthetic */ class gb0 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends nw2 implements bw0 {
        int n;
        final /* synthetic */ sf2 o;
        final /* synthetic */ boolean p;
        final /* synthetic */ boolean q;
        final /* synthetic */ nv0 r;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: gb0$a$a, reason: collision with other inner class name */
        public static final class C0093a extends nw2 implements bw0 {
            Object n;
            int o;
            /* synthetic */ Object p;
            final /* synthetic */ boolean q;
            final /* synthetic */ boolean r;
            final /* synthetic */ sf2 s;
            final /* synthetic */ nv0 t;

            /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
            /* renamed from: gb0$a$a$a, reason: collision with other inner class name */
            public static final class C0094a extends nw2 implements bw0 {
                int n;
                private /* synthetic */ Object o;
                final /* synthetic */ nv0 p;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0094a(s80 s80Var, nv0 nv0Var) {
                    super(2, s80Var);
                    this.p = nv0Var;
                }

                @Override // defpackage.hc
                public final s80 create(Object obj, s80 s80Var) {
                    C0094a c0094a = new C0094a(s80Var, this.p);
                    c0094a.o = obj;
                    return c0094a;
                }

                @Override // defpackage.hc
                public final Object invokeSuspend(Object obj) {
                    l61.e();
                    if (this.n != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    bf2.b(obj);
                    a43 a43Var = (a43) this.o;
                    k61.c(a43Var, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                    return this.p.invoke(((oc2) a43Var).b());
                }

                @Override // defpackage.bw0
                /* renamed from: o, reason: merged with bridge method [inline-methods] */
                public final Object invoke(a43 a43Var, s80 s80Var) {
                    return ((C0094a) create(a43Var, s80Var)).invokeSuspend(b83.a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0093a(boolean z, boolean z2, sf2 sf2Var, s80 s80Var, nv0 nv0Var) {
                super(2, s80Var);
                this.q = z;
                this.r = z2;
                this.s = sf2Var;
                this.t = nv0Var;
            }

            @Override // defpackage.hc
            public final s80 create(Object obj, s80 s80Var) {
                C0093a c0093a = new C0093a(this.q, this.r, this.s, s80Var, this.t);
                c0093a.p = obj;
                return c0093a;
            }

            /* JADX WARN: Code restructure failed: missing block: B:26:0x009f, code lost:
            
                if (r8 != r0) goto L37;
             */
            /* JADX WARN: Removed duplicated region for block: B:10:0x00bb  */
            @Override // defpackage.hc
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                /*
                    Method dump skipped, instructions count: 216
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: gb0.a.C0093a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // defpackage.bw0
            /* renamed from: o, reason: merged with bridge method [inline-methods] */
            public final Object invoke(b43 b43Var, s80 s80Var) {
                return ((C0093a) create(b43Var, s80Var)).invokeSuspend(b83.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(sf2 sf2Var, boolean z, boolean z2, nv0 nv0Var, s80 s80Var) {
            super(2, s80Var);
            this.o = sf2Var;
            this.p = z;
            this.q = z2;
            this.r = nv0Var;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return new a(this.o, this.p, this.q, this.r, s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
                return obj;
            }
            bf2.b(obj);
            sf2 sf2Var = this.o;
            boolean z = this.p;
            C0093a c0093a = new C0093a(this.q, z, sf2Var, null, this.r);
            this.n = 1;
            Object Q = sf2Var.Q(z, c0093a, this);
            return Q == e ? e : Q;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((a) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b extends nw2 implements bw0 {
        int n;
        final /* synthetic */ sf2 o;
        final /* synthetic */ boolean p;
        final /* synthetic */ boolean q;
        final /* synthetic */ nv0 r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(s80 s80Var, sf2 sf2Var, boolean z, boolean z2, nv0 nv0Var) {
            super(2, s80Var);
            this.o = sf2Var;
            this.p = z;
            this.q = z2;
            this.r = nv0Var;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return new b(s80Var, this.o, this.p, this.q, this.r);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
                return obj;
            }
            bf2.b(obj);
            sf2 sf2Var = this.o;
            boolean z = this.p;
            d dVar = new d(this.q, z, sf2Var, null, this.r);
            this.n = 1;
            Object Q = sf2Var.Q(z, dVar, this);
            return Q == e ? e : Q;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((b) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class c extends u80 {
        Object m;
        Object n;
        boolean o;
        boolean p;
        /* synthetic */ Object q;
        int r;

        c(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.q = obj;
            this.r |= Integer.MIN_VALUE;
            return eb0.d(null, false, false, null, this);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class d extends nw2 implements bw0 {
        Object n;
        int o;
        /* synthetic */ Object p;
        final /* synthetic */ boolean q;
        final /* synthetic */ boolean r;
        final /* synthetic */ sf2 s;
        final /* synthetic */ nv0 t;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        public static final class a extends nw2 implements bw0 {
            int n;
            private /* synthetic */ Object o;
            final /* synthetic */ nv0 p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(s80 s80Var, nv0 nv0Var) {
                super(2, s80Var);
                this.p = nv0Var;
            }

            @Override // defpackage.hc
            public final s80 create(Object obj, s80 s80Var) {
                a aVar = new a(s80Var, this.p);
                aVar.o = obj;
                return aVar;
            }

            @Override // defpackage.hc
            public final Object invokeSuspend(Object obj) {
                l61.e();
                if (this.n != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
                a43 a43Var = (a43) this.o;
                k61.c(a43Var, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                return this.p.invoke(((oc2) a43Var).b());
            }

            @Override // defpackage.bw0
            /* renamed from: o, reason: merged with bridge method [inline-methods] */
            public final Object invoke(a43 a43Var, s80 s80Var) {
                return ((a) create(a43Var, s80Var)).invokeSuspend(b83.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z, boolean z2, sf2 sf2Var, s80 s80Var, nv0 nv0Var) {
            super(2, s80Var);
            this.q = z;
            this.r = z2;
            this.s = sf2Var;
            this.t = nv0Var;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            d dVar = new d(this.q, this.r, this.s, s80Var, this.t);
            dVar.p = obj;
            return dVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x009f, code lost:
        
            if (r8 != r0) goto L37;
         */
        /* JADX WARN: Removed duplicated region for block: B:10:0x00bb  */
        @Override // defpackage.hc
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                Method dump skipped, instructions count: 216
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: gb0.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(b43 b43Var, s80 s80Var) {
            return ((d) create(b43Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    public static final Object a(sf2 sf2Var, boolean z, s80 s80Var) {
        if (!sf2Var.E()) {
            return sf2Var.t().E();
        }
        he3.a(s80Var.getContext().c(x33.m));
        return z ? sf2Var.C() : sf2Var.w();
    }

    public static final Object b(sf2 sf2Var, boolean z, boolean z2, nv0 nv0Var) {
        k61.e(sf2Var, "db");
        k61.e(nv0Var, "block");
        sf2Var.f();
        sf2Var.g();
        return ng2.a(new a(sf2Var, z, z2, nv0Var, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00ae A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00af A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object c(defpackage.sf2 r14, boolean r15, boolean r16, defpackage.nv0 r17, defpackage.s80 r18) {
        /*
            r0 = r18
            boolean r1 = r0 instanceof gb0.c
            if (r1 == 0) goto L16
            r1 = r0
            gb0$c r1 = (gb0.c) r1
            int r2 = r1.r
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L16
            int r2 = r2 - r3
            r1.r = r2
        L14:
            r6 = r1
            goto L1c
        L16:
            gb0$c r1 = new gb0$c
            r1.<init>(r0)
            goto L14
        L1c:
            java.lang.Object r0 = r6.q
            java.lang.Object r7 = defpackage.l61.e()
            int r1 = r6.r
            r2 = 3
            r3 = 2
            r8 = 1
            if (r1 == 0) goto L53
            if (r1 == r8) goto L4f
            if (r1 == r3) goto L3b
            if (r1 != r2) goto L33
            defpackage.bf2.b(r0)
            return r0
        L33:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L3b:
            boolean r14 = r6.p
            boolean r15 = r6.o
            java.lang.Object r1 = r6.n
            nv0 r1 = (defpackage.nv0) r1
            java.lang.Object r3 = r6.m
            sf2 r3 = (defpackage.sf2) r3
            defpackage.bf2.b(r0)
            r12 = r14
            r13 = r1
            r10 = r3
        L4d:
            r11 = r15
            goto L99
        L4f:
            defpackage.bf2.b(r0)
            return r0
        L53:
            defpackage.bf2.b(r0)
            boolean r0 = r14.E()
            if (r0 == 0) goto L7f
            boolean r0 = r14.L()
            if (r0 == 0) goto L7f
            boolean r0 = r14.F()
            if (r0 == 0) goto L7f
            gb0$d r0 = new gb0$d
            r4 = 0
            r3 = r14
            r2 = r15
            r1 = r16
            r5 = r17
            r0.<init>(r1, r2, r3, r4, r5)
            r2 = r0
            r6.r = r8
            java.lang.Object r14 = r14.Q(r15, r2, r6)
            if (r14 != r7) goto L7e
            goto Lae
        L7e:
            return r14
        L7f:
            r4 = r16
            r6.m = r14
            r5 = r17
            r6.n = r5
            r6.o = r15
            r6.p = r4
            r6.r = r3
            java.lang.Object r3 = defpackage.eb0.b(r14, r4, r6)
            if (r3 != r7) goto L94
            goto Lae
        L94:
            r10 = r14
            r0 = r3
            r12 = r4
            r13 = r5
            goto L4d
        L99:
            f90 r0 = (defpackage.f90) r0
            gb0$b r8 = new gb0$b
            r9 = 0
            r8.<init>(r9, r10, r11, r12, r13)
            r14 = 0
            r6.m = r14
            r6.n = r14
            r6.r = r2
            java.lang.Object r14 = defpackage.ai.e(r0, r8, r6)
            if (r14 != r7) goto Laf
        Lae:
            return r7
        Laf:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gb0.c(sf2, boolean, boolean, nv0, s80):java.lang.Object");
    }

    public static final int d(File file) {
        k61.e(file, "databaseFile");
        FileChannel channel = new FileInputStream(file).getChannel();
        try {
            ByteBuffer allocate = ByteBuffer.allocate(4);
            channel.tryLock(60L, 4L, true);
            channel.position(60L);
            if (channel.read(allocate) != 4) {
                throw new IOException("Bad database header, unable to read 4 bytes at offset 60");
            }
            allocate.rewind();
            int i = allocate.getInt();
            q10.a(channel, null);
            return i;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                q10.a(channel, th);
                throw th2;
            }
        }
    }
}
