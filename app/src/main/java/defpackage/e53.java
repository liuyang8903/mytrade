package defpackage;

import defpackage.xx1;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class e53 {
    public static final a l = new a(null);
    private static final String[] m = {"INSERT", "UPDATE", "DELETE"};
    private final sf2 a;
    private final Map b;
    private final Map c;
    private final boolean d;
    private final nv0 e;
    private final Map f;
    private final String[] g;
    private final xx1 h;
    private final yx1 i;
    private final AtomicBoolean j;
    private lv0 k;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String b(String str, String str2) {
            return "room_table_modification_trigger_" + str + '_' + str2;
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends u80 {
        Object m;
        /* synthetic */ Object n;
        int p;

        b(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.n = obj;
            this.p |= Integer.MIN_VALUE;
            return e53.this.j(null, this);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class c extends nw2 implements bw0 {
        int n;
        private /* synthetic */ Object o;
        final /* synthetic */ int[] q;
        final /* synthetic */ boolean r;
        final /* synthetic */ String[] s;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        static final class a extends nw2 implements bw0 {
            int n;
            final /* synthetic */ e53 o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(e53 e53Var, s80 s80Var) {
                super(2, s80Var);
                this.o = e53Var;
            }

            @Override // defpackage.hc
            public final s80 create(Object obj, s80 s80Var) {
                return new a(this.o, s80Var);
            }

            @Override // defpackage.hc
            public final Object invokeSuspend(Object obj) {
                Object e = l61.e();
                int i = this.n;
                if (i == 0) {
                    bf2.b(obj);
                    e53 e53Var = this.o;
                    this.n = 1;
                    if (e53Var.x(this) == e) {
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

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        static final class b implements or0 {
            final /* synthetic */ hd2 m;
            final /* synthetic */ boolean n;
            final /* synthetic */ or0 o;
            final /* synthetic */ String[] p;
            final /* synthetic */ int[] q;

            /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
            static final class a extends u80 {
                Object m;
                Object n;
                /* synthetic */ Object o;
                int q;

                a(s80 s80Var) {
                    super(s80Var);
                }

                @Override // defpackage.hc
                public final Object invokeSuspend(Object obj) {
                    this.o = obj;
                    this.q |= Integer.MIN_VALUE;
                    return b.this.a(null, this);
                }
            }

            b(hd2 hd2Var, boolean z, or0 or0Var, String[] strArr, int[] iArr) {
                this.m = hd2Var;
                this.n = z;
                this.o = or0Var;
                this.p = strArr;
                this.q = iArr;
            }

            /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
            
                if (r14.a(r2, r0) == r1) goto L37;
             */
            /* JADX WARN: Code restructure failed: missing block: B:22:0x00a7, code lost:
            
                return r1;
             */
            /* JADX WARN: Code restructure failed: missing block: B:41:0x00a5, code lost:
            
                if (r14.a(r2, r0) == r1) goto L37;
             */
            /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
            @Override // defpackage.or0
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object a(int[] r13, defpackage.s80 r14) {
                /*
                    r12 = this;
                    boolean r0 = r14 instanceof e53.c.b.a
                    if (r0 == 0) goto L13
                    r0 = r14
                    e53$c$b$a r0 = (e53.c.b.a) r0
                    int r1 = r0.q
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.q = r1
                    goto L18
                L13:
                    e53$c$b$a r0 = new e53$c$b$a
                    r0.<init>(r14)
                L18:
                    java.lang.Object r14 = r0.o
                    java.lang.Object r1 = defpackage.l61.e()
                    int r2 = r0.q
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L3e
                    if (r2 == r4) goto L31
                    if (r2 != r3) goto L29
                    goto L31
                L29:
                    java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                    java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                    r13.<init>(r14)
                    throw r13
                L31:
                    java.lang.Object r13 = r0.n
                    int[] r13 = (int[]) r13
                    java.lang.Object r0 = r0.m
                    e53$c$b r0 = (e53.c.b) r0
                    defpackage.bf2.b(r14)
                    goto La9
                L3e:
                    defpackage.bf2.b(r14)
                    hd2 r14 = r12.m
                    java.lang.Object r2 = r14.m
                    if (r2 != 0) goto L60
                    boolean r14 = r12.n
                    if (r14 == 0) goto La8
                    or0 r14 = r12.o
                    java.lang.String[] r2 = r12.p
                    java.util.Set r2 = defpackage.f8.p0(r2)
                    r0.m = r12
                    r0.n = r13
                    r0.q = r4
                    java.lang.Object r14 = r14.a(r2, r0)
                    if (r14 != r1) goto La8
                    goto La7
                L60:
                    java.lang.String[] r2 = r12.p
                    int[] r4 = r12.q
                    java.util.ArrayList r5 = new java.util.ArrayList
                    r5.<init>()
                    int r6 = r2.length
                    r7 = 0
                    r8 = r7
                L6c:
                    if (r7 >= r6) goto L8f
                    r9 = r2[r7]
                    int r10 = r8 + 1
                    java.lang.Object r11 = r14.m
                    if (r11 == 0) goto L87
                    int[] r11 = (int[]) r11
                    r8 = r4[r8]
                    r11 = r11[r8]
                    r8 = r13[r8]
                    if (r11 == r8) goto L83
                    r5.add(r9)
                L83:
                    int r7 = r7 + 1
                    r8 = r10
                    goto L6c
                L87:
                    java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                    java.lang.String r14 = "Required value was null."
                    r13.<init>(r14)
                    throw r13
                L8f:
                    boolean r14 = r5.isEmpty()
                    if (r14 != 0) goto La8
                    or0 r14 = r12.o
                    java.util.Set r2 = defpackage.j20.A0(r5)
                    r0.m = r12
                    r0.n = r13
                    r0.q = r3
                    java.lang.Object r14 = r14.a(r2, r0)
                    if (r14 != r1) goto La8
                La7:
                    return r1
                La8:
                    r0 = r12
                La9:
                    hd2 r14 = r0.m
                    r14.m = r13
                    b83 r13 = defpackage.b83.a
                    return r13
                */
                throw new UnsupportedOperationException("Method not decompiled: e53.c.b.a(int[], s80):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(int[] iArr, boolean z, String[] strArr, s80 s80Var) {
            super(2, s80Var);
            this.q = iArr;
            this.r = z;
            this.s = strArr;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            c cVar = e53.this.new c(this.q, this.r, this.s, s80Var);
            cVar.o = obj;
            return cVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0092, code lost:
        
            if (r12.a(r4, r11) != r0) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x006e, code lost:
        
            if (defpackage.ai.e((defpackage.f90) r12, r5, r11) == r0) goto L28;
         */
        @Override // defpackage.hc
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = defpackage.l61.e()
                int r1 = r11.n
                r2 = 0
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L33
                if (r1 == r5) goto L2b
                if (r1 == r4) goto L23
                if (r1 == r3) goto L1a
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L1a:
                defpackage.bf2.b(r12)     // Catch: java.lang.Throwable -> L1f
                goto L95
            L1f:
                r0 = move-exception
                r12 = r0
                goto L9b
            L23:
                java.lang.Object r1 = r11.o
                or0 r1 = (defpackage.or0) r1
                defpackage.bf2.b(r12)
                goto L71
            L2b:
                java.lang.Object r1 = r11.o
                or0 r1 = (defpackage.or0) r1
                defpackage.bf2.b(r12)
                goto L5d
            L33:
                defpackage.bf2.b(r12)
                java.lang.Object r12 = r11.o
                or0 r12 = (defpackage.or0) r12
                e53 r1 = defpackage.e53.this
                xx1 r1 = defpackage.e53.e(r1)
                int[] r6 = r11.q
                boolean r1 = r1.c(r6)
                if (r1 == 0) goto L73
                e53 r1 = defpackage.e53.this
                sf2 r1 = defpackage.e53.d(r1)
                r11.o = r12
                r11.n = r5
                r5 = 0
                java.lang.Object r1 = defpackage.eb0.b(r1, r5, r11)
                if (r1 != r0) goto L5a
                goto L94
            L5a:
                r10 = r1
                r1 = r12
                r12 = r10
            L5d:
                f90 r12 = (defpackage.f90) r12
                e53$c$a r5 = new e53$c$a
                e53 r6 = defpackage.e53.this
                r5.<init>(r6, r2)
                r11.o = r1
                r11.n = r4
                java.lang.Object r12 = defpackage.ai.e(r12, r5, r11)
                if (r12 != r0) goto L71
                goto L94
            L71:
                r7 = r1
                goto L74
            L73:
                r7 = r12
            L74:
                hd2 r5 = new hd2     // Catch: java.lang.Throwable -> L1f
                r5.<init>()     // Catch: java.lang.Throwable -> L1f
                e53 r12 = defpackage.e53.this     // Catch: java.lang.Throwable -> L1f
                yx1 r12 = defpackage.e53.f(r12)     // Catch: java.lang.Throwable -> L1f
                e53$c$b r4 = new e53$c$b     // Catch: java.lang.Throwable -> L1f
                boolean r6 = r11.r     // Catch: java.lang.Throwable -> L1f
                java.lang.String[] r8 = r11.s     // Catch: java.lang.Throwable -> L1f
                int[] r9 = r11.q     // Catch: java.lang.Throwable -> L1f
                r4.<init>(r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L1f
                r11.o = r2     // Catch: java.lang.Throwable -> L1f
                r11.n = r3     // Catch: java.lang.Throwable -> L1f
                java.lang.Object r12 = r12.a(r4, r11)     // Catch: java.lang.Throwable -> L1f
                if (r12 != r0) goto L95
            L94:
                return r0
            L95:
                r91 r12 = new r91     // Catch: java.lang.Throwable -> L1f
                r12.<init>()     // Catch: java.lang.Throwable -> L1f
                throw r12     // Catch: java.lang.Throwable -> L1f
            L9b:
                e53 r0 = defpackage.e53.this
                xx1 r0 = defpackage.e53.e(r0)
                int[] r1 = r11.q
                r0.d(r1)
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: e53.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(or0 or0Var, s80 s80Var) {
            return ((c) create(or0Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class d extends u80 {
        Object m;
        Object n;
        /* synthetic */ Object o;
        int q;

        d(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return e53.this.n(this);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class e extends nw2 implements bw0 {
        int n;
        /* synthetic */ Object o;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        static final class a extends nw2 implements bw0 {
            int n;
            private /* synthetic */ Object o;
            final /* synthetic */ e53 p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(e53 e53Var, s80 s80Var) {
                super(2, s80Var);
                this.p = e53Var;
            }

            @Override // defpackage.hc
            public final s80 create(Object obj, s80 s80Var) {
                a aVar = new a(this.p, s80Var);
                aVar.o = obj;
                return aVar;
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
                a43 a43Var = (a43) this.o;
                e53 e53Var = this.p;
                this.n = 1;
                Object j = e53Var.j(a43Var, this);
                return j == e ? e : j;
            }

            @Override // defpackage.bw0
            /* renamed from: o, reason: merged with bridge method [inline-methods] */
            public final Object invoke(a43 a43Var, s80 s80Var) {
                return ((a) create(a43Var, s80Var)).invokeSuspend(b83.a);
            }
        }

        e(s80 s80Var) {
            super(2, s80Var);
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            e eVar = e53.this.new e(s80Var);
            eVar.o = obj;
            return eVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0054, code lost:
        
            if (r7 == r0) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0056, code lost:
        
            return r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0032, code lost:
        
            if (r7 == r0) goto L20;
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
                int r1 = r6.n
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                defpackage.bf2.b(r7)     // Catch: android.database.SQLException -> L5a
                goto L57
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1a:
                java.lang.Object r1 = r6.o
                b43 r1 = (defpackage.b43) r1
                defpackage.bf2.b(r7)
                goto L35
            L22:
                defpackage.bf2.b(r7)
                java.lang.Object r7 = r6.o
                r1 = r7
                b43 r1 = (defpackage.b43) r1
                r6.o = r1
                r6.n = r3
                java.lang.Object r7 = r1.a(r6)
                if (r7 != r0) goto L35
                goto L56
            L35:
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r7 = r7.booleanValue()
                if (r7 == 0) goto L42
                java.util.Set r7 = defpackage.uo2.d()
                return r7
            L42:
                b43$a r7 = b43.a.n     // Catch: android.database.SQLException -> L5a
                e53$e$a r3 = new e53$e$a     // Catch: android.database.SQLException -> L5a
                e53 r4 = defpackage.e53.this     // Catch: android.database.SQLException -> L5a
                r5 = 0
                r3.<init>(r4, r5)     // Catch: android.database.SQLException -> L5a
                r6.o = r5     // Catch: android.database.SQLException -> L5a
                r6.n = r2     // Catch: android.database.SQLException -> L5a
                java.lang.Object r7 = r1.d(r7, r3, r6)     // Catch: android.database.SQLException -> L5a
                if (r7 != r0) goto L57
            L56:
                return r0
            L57:
                java.util.Set r7 = (java.util.Set) r7     // Catch: android.database.SQLException -> L5a
                return r7
            L5a:
                java.util.Set r7 = defpackage.uo2.d()
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: e53.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(b43 b43Var, s80 s80Var) {
            return ((e) create(b43Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class f extends nw2 implements bw0 {
        int n;
        final /* synthetic */ lv0 p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(lv0 lv0Var, s80 s80Var) {
            super(2, s80Var);
            this.p = lv0Var;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return e53.this.new f(this.p, s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            try {
                if (i == 0) {
                    bf2.b(obj);
                    e53 e53Var = e53.this;
                    this.n = 1;
                    obj = e53Var.n(this);
                    if (obj == e) {
                        return e;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    bf2.b(obj);
                }
                this.p.invoke();
                return b83.a;
            } catch (Throwable th) {
                this.p.invoke();
                throw th;
            }
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((f) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class g extends u80 {
        Object m;
        Object n;
        Object o;
        Object p;
        int q;
        int r;
        int s;
        /* synthetic */ Object t;
        int v;

        g(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.t = obj;
            this.v |= Integer.MIN_VALUE;
            return e53.this.v(null, 0, this);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class h extends u80 {
        Object m;
        Object n;
        Object o;
        int p;
        int q;
        /* synthetic */ Object r;
        int t;

        h(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.r = obj;
            this.t |= Integer.MIN_VALUE;
            return e53.this.w(null, 0, this);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class i extends u80 {
        Object m;
        /* synthetic */ Object n;
        int p;

        i(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.n = obj;
            this.p |= Integer.MIN_VALUE;
            return e53.this.x(this);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class j extends nw2 implements bw0 {
        int n;
        /* synthetic */ Object o;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        static final class a extends nw2 implements bw0 {
            Object n;
            Object o;
            Object p;
            int q;
            int r;
            int s;
            int t;
            final /* synthetic */ xx1.a[] u;
            final /* synthetic */ e53 v;
            final /* synthetic */ b43 w;

            /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
            /* renamed from: e53$j$a$a, reason: collision with other inner class name */
            public /* synthetic */ class C0089a {
                public static final /* synthetic */ int[] a;

                static {
                    int[] iArr = new int[xx1.a.values().length];
                    try {
                        iArr[xx1.a.m.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[xx1.a.n.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[xx1.a.o.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(xx1.a[] aVarArr, e53 e53Var, b43 b43Var, s80 s80Var) {
                super(2, s80Var);
                this.u = aVarArr;
                this.v = e53Var;
                this.w = b43Var;
            }

            @Override // defpackage.hc
            public final s80 create(Object obj, s80 s80Var) {
                return new a(this.u, this.v, this.w, s80Var);
            }

            /* JADX WARN: Code restructure failed: missing block: B:24:0x0083, code lost:
            
                if (r7.v(r12, r6, r11) == r0) goto L25;
             */
            /* JADX WARN: Code restructure failed: missing block: B:25:0x0068, code lost:
            
                r6 = r12;
                r5 = r9;
             */
            /* JADX WARN: Removed duplicated region for block: B:12:0x003e  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x0089  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0086 -> B:10:0x0087). Please report as a decompilation issue!!! */
            @Override // defpackage.hc
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                /*
                    r11 = this;
                    java.lang.Object r0 = defpackage.l61.e()
                    int r1 = r11.t
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L2c
                    if (r1 == r3) goto Le
                    if (r1 != r2) goto L24
                Le:
                    int r1 = r11.s
                    int r4 = r11.r
                    int r5 = r11.q
                    java.lang.Object r6 = r11.p
                    b43 r6 = (defpackage.b43) r6
                    java.lang.Object r7 = r11.o
                    e53 r7 = (defpackage.e53) r7
                    java.lang.Object r8 = r11.n
                    xx1$a[] r8 = (xx1.a[]) r8
                    defpackage.bf2.b(r12)
                    goto L68
                L24:
                    java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r12.<init>(r0)
                    throw r12
                L2c:
                    defpackage.bf2.b(r12)
                    xx1$a[] r12 = r11.u
                    e53 r1 = r11.v
                    b43 r4 = r11.w
                    int r5 = r12.length
                    r6 = 0
                    r8 = r12
                    r7 = r1
                    r12 = r4
                    r1 = r5
                    r4 = r6
                L3c:
                    if (r4 >= r1) goto L89
                    r5 = r8[r4]
                    int r9 = r6 + 1
                    int[] r10 = e53.j.a.C0089a.a
                    int r5 = r5.ordinal()
                    r5 = r10[r5]
                    if (r5 == r3) goto L86
                    if (r5 == r2) goto L71
                    r10 = 3
                    if (r5 != r10) goto L6b
                    r11.n = r8
                    r11.o = r7
                    r11.p = r12
                    r11.q = r9
                    r11.r = r4
                    r11.s = r1
                    r11.t = r2
                    java.lang.Object r5 = defpackage.e53.i(r7, r12, r6, r11)
                    if (r5 != r0) goto L66
                    goto L85
                L66:
                    r6 = r12
                    r5 = r9
                L68:
                    r12 = r6
                    r6 = r5
                    goto L87
                L6b:
                    yv1 r12 = new yv1
                    r12.<init>()
                    throw r12
                L71:
                    r11.n = r8
                    r11.o = r7
                    r11.p = r12
                    r11.q = r9
                    r11.r = r4
                    r11.s = r1
                    r11.t = r3
                    java.lang.Object r5 = defpackage.e53.h(r7, r12, r6, r11)
                    if (r5 != r0) goto L66
                L85:
                    return r0
                L86:
                    r6 = r9
                L87:
                    int r4 = r4 + r3
                    goto L3c
                L89:
                    b83 r12 = defpackage.b83.a
                    return r12
                */
                throw new UnsupportedOperationException("Method not decompiled: e53.j.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // defpackage.bw0
            /* renamed from: o, reason: merged with bridge method [inline-methods] */
            public final Object invoke(a43 a43Var, s80 s80Var) {
                return ((a) create(a43Var, s80Var)).invokeSuspend(b83.a);
            }
        }

        j(s80 s80Var) {
            super(2, s80Var);
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            j jVar = e53.this.new j(s80Var);
            jVar.o = obj;
            return jVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x005e, code lost:
        
            if (r1.d(r3, r4, r7) == r0) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0060, code lost:
        
            return r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0032, code lost:
        
            if (r8 == r0) goto L21;
         */
        @Override // defpackage.hc
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = defpackage.l61.e()
                int r1 = r7.n
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                defpackage.bf2.b(r8)
                goto L61
            L12:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1a:
                java.lang.Object r1 = r7.o
                b43 r1 = (defpackage.b43) r1
                defpackage.bf2.b(r8)
                goto L35
            L22:
                defpackage.bf2.b(r8)
                java.lang.Object r8 = r7.o
                r1 = r8
                b43 r1 = (defpackage.b43) r1
                r7.o = r1
                r7.n = r3
                java.lang.Object r8 = r1.a(r7)
                if (r8 != r0) goto L35
                goto L60
            L35:
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r8 = r8.booleanValue()
                if (r8 == 0) goto L40
                b83 r8 = defpackage.b83.a
                return r8
            L40:
                e53 r8 = defpackage.e53.this
                xx1 r8 = defpackage.e53.e(r8)
                xx1$a[] r8 = r8.b()
                if (r8 == 0) goto L61
                b43$a r3 = b43.a.n
                e53$j$a r4 = new e53$j$a
                e53 r5 = defpackage.e53.this
                r6 = 0
                r4.<init>(r8, r5, r1, r6)
                r7.o = r6
                r7.n = r2
                java.lang.Object r8 = r1.d(r3, r4, r7)
                if (r8 != r0) goto L61
            L60:
                return r0
            L61:
                b83 r8 = defpackage.b83.a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: e53.j.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(b43 b43Var, s80 s80Var) {
            return ((j) create(b43Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    public e53(sf2 sf2Var, Map map, Map map2, String[] strArr, boolean z, nv0 nv0Var) {
        String str;
        k61.e(sf2Var, "database");
        k61.e(map, "shadowTablesMap");
        k61.e(map2, "viewTables");
        k61.e(strArr, "tableNames");
        k61.e(nv0Var, "onInvalidatedTablesIds");
        this.a = sf2Var;
        this.b = map;
        this.c = map2;
        this.d = z;
        this.e = nv0Var;
        this.j = new AtomicBoolean(false);
        this.k = new lv0() { // from class: d53
            @Override // defpackage.lv0
            public final Object invoke() {
                boolean o;
                o = e53.o();
                return Boolean.valueOf(o);
            }
        };
        this.f = new LinkedHashMap();
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i2 = 0; i2 < length; i2++) {
            String str2 = strArr[i2];
            Locale locale = Locale.ROOT;
            String lowerCase = str2.toLowerCase(locale);
            k61.d(lowerCase, "toLowerCase(...)");
            this.f.put(lowerCase, Integer.valueOf(i2));
            String str3 = (String) this.b.get(strArr[i2]);
            if (str3 != null) {
                str = str3.toLowerCase(locale);
                k61.d(str, "toLowerCase(...)");
            } else {
                str = null;
            }
            if (str != null) {
                lowerCase = str;
            }
            strArr2[i2] = lowerCase;
        }
        this.g = strArr2;
        for (Map.Entry entry : this.b.entrySet()) {
            String str4 = (String) entry.getValue();
            Locale locale2 = Locale.ROOT;
            String lowerCase2 = str4.toLowerCase(locale2);
            k61.d(lowerCase2, "toLowerCase(...)");
            if (this.f.containsKey(lowerCase2)) {
                String lowerCase3 = ((String) entry.getKey()).toLowerCase(locale2);
                k61.d(lowerCase3, "toLowerCase(...)");
                Map map3 = this.f;
                map3.put(lowerCase3, lh1.i(map3, lowerCase2));
            }
        }
        this.h = new xx1(this.g.length);
        this.i = new yx1(this.g.length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0052, code lost:
    
        if (r7 == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object j(defpackage.m32 r6, defpackage.s80 r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof e53.b
            if (r0 == 0) goto L13
            r0 = r7
            e53$b r0 = (e53.b) r0
            int r1 = r0.p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.p = r1
            goto L18
        L13:
            e53$b r0 = new e53$b
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.n
            java.lang.Object r1 = defpackage.l61.e()
            int r2 = r0.p
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r6 = r0.m
            java.util.Set r6 = (java.util.Set) r6
            defpackage.bf2.b(r7)
            return r6
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            java.lang.Object r6 = r0.m
            m32 r6 = (defpackage.m32) r6
            defpackage.bf2.b(r7)
            goto L55
        L40:
            defpackage.bf2.b(r7)
            c53 r7 = new c53
            r7.<init>()
            r0.m = r6
            r0.p = r4
            java.lang.String r2 = "SELECT * FROM room_table_modification_log WHERE invalidated = 1"
            java.lang.Object r7 = r6.c(r2, r7, r0)
            if (r7 != r1) goto L55
            goto L69
        L55:
            java.util.Set r7 = (java.util.Set) r7
            boolean r2 = r7.isEmpty()
            if (r2 != 0) goto L6a
            r0.m = r7
            r0.p = r3
            java.lang.String r2 = "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1"
            java.lang.Object r6 = defpackage.d43.b(r6, r2, r0)
            if (r6 != r1) goto L6a
        L69:
            return r1
        L6a:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e53.j(m32, s80):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set k(ci2 ci2Var) {
        k61.e(ci2Var, "statement");
        Set b2 = uo2.b();
        while (ci2Var.k0()) {
            b2.add(Integer.valueOf((int) ci2Var.getLong(0)));
        }
        return uo2.a(b2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0096 A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #0 {all -> 0x0031, blocks: (B:11:0x002d, B:12:0x008e, B:14:0x0096), top: B:10:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object n(defpackage.s80 r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof e53.d
            if (r0 == 0) goto L13
            r0 = r8
            e53$d r0 = (e53.d) r0
            int r1 = r0.q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.q = r1
            goto L18
        L13:
            e53$d r0 = new e53$d
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.o
            java.lang.Object r1 = defpackage.l61.e()
            int r2 = r0.q
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r1 = r0.n
            m10 r1 = (defpackage.m10) r1
            java.lang.Object r0 = r0.m
            e53 r0 = (defpackage.e53) r0
            defpackage.bf2.b(r8)     // Catch: java.lang.Throwable -> L31
            goto L8e
        L31:
            r8 = move-exception
            goto La4
        L34:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L3c:
            defpackage.bf2.b(r8)
            sf2 r8 = r7.a
            m10 r8 = r8.s()
            boolean r2 = r8.a()
            if (r2 == 0) goto La8
            java.util.concurrent.atomic.AtomicBoolean r2 = r7.j     // Catch: java.lang.Throwable -> L5c
            r4 = 0
            boolean r2 = r2.compareAndSet(r3, r4)     // Catch: java.lang.Throwable -> L5c
            if (r2 != 0) goto L60
            java.util.Set r0 = defpackage.uo2.d()     // Catch: java.lang.Throwable -> L5c
            r8.c()
            return r0
        L5c:
            r0 = move-exception
            r1 = r8
            r8 = r0
            goto La4
        L60:
            lv0 r2 = r7.k     // Catch: java.lang.Throwable -> L5c
            java.lang.Object r2 = r2.invoke()     // Catch: java.lang.Throwable -> L5c
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch: java.lang.Throwable -> L5c
            boolean r2 = r2.booleanValue()     // Catch: java.lang.Throwable -> L5c
            if (r2 != 0) goto L76
            java.util.Set r0 = defpackage.uo2.d()     // Catch: java.lang.Throwable -> L5c
            r8.c()
            return r0
        L76:
            sf2 r2 = r7.a     // Catch: java.lang.Throwable -> L5c
            e53$e r5 = new e53$e     // Catch: java.lang.Throwable -> L5c
            r6 = 0
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L5c
            r0.m = r7     // Catch: java.lang.Throwable -> L5c
            r0.n = r8     // Catch: java.lang.Throwable -> L5c
            r0.q = r3     // Catch: java.lang.Throwable -> L5c
            java.lang.Object r0 = r2.Q(r4, r5, r0)     // Catch: java.lang.Throwable -> L5c
            if (r0 != r1) goto L8b
            return r1
        L8b:
            r1 = r8
            r8 = r0
            r0 = r7
        L8e:
            java.util.Set r8 = (java.util.Set) r8     // Catch: java.lang.Throwable -> L31
            boolean r2 = r8.isEmpty()     // Catch: java.lang.Throwable -> L31
            if (r2 != 0) goto La0
            yx1 r2 = r0.i     // Catch: java.lang.Throwable -> L31
            r2.b(r8)     // Catch: java.lang.Throwable -> L31
            nv0 r0 = r0.e     // Catch: java.lang.Throwable -> L31
            r0.invoke(r8)     // Catch: java.lang.Throwable -> L31
        La0:
            r1.c()
            return r8
        La4:
            r1.c()
            throw r8
        La8:
            java.util.Set r8 = defpackage.uo2.d()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e53.n(s80):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean o() {
        return true;
    }

    private final String[] t(String[] strArr) {
        Set b2 = uo2.b();
        for (String str : strArr) {
            Map map = this.c;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            k61.d(lowerCase, "toLowerCase(...)");
            Set set = (Set) map.get(lowerCase);
            if (set != null) {
                b2.addAll(set);
            } else {
                b2.add(str);
            }
        }
        return (String[]) uo2.a(b2).toArray(new String[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00ff, code lost:
    
        if (defpackage.d43.b(r11, r3, r4) == r5) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x00ff -> B:11:0x0102). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object v(defpackage.m32 r18, int r19, defpackage.s80 r20) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e53.v(m32, int, s80):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0085 -> B:10:0x0087). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object w(defpackage.m32 r10, int r11, defpackage.s80 r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof e53.h
            if (r0 == 0) goto L13
            r0 = r12
            e53$h r0 = (e53.h) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            e53$h r0 = new e53$h
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.r
            java.lang.Object r1 = defpackage.l61.e()
            int r2 = r0.t
            r3 = 1
            if (r2 == 0) goto L42
            if (r2 != r3) goto L3a
            int r10 = r0.q
            int r11 = r0.p
            java.lang.Object r2 = r0.o
            java.lang.String[] r2 = (java.lang.String[]) r2
            java.lang.Object r4 = r0.n
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r0.m
            m32 r5 = (defpackage.m32) r5
            defpackage.bf2.b(r12)
            r12 = r4
            goto L87
        L3a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L42:
            defpackage.bf2.b(r12)
            java.lang.String[] r12 = r9.g
            r11 = r12[r11]
            java.lang.String[] r12 = defpackage.e53.m
            int r2 = r12.length
            r4 = 0
            r8 = r11
            r11 = r10
            r10 = r2
            r2 = r12
            r12 = r8
        L52:
            if (r4 >= r10) goto L8b
            r5 = r2[r4]
            e53$a r6 = defpackage.e53.l
            java.lang.String r5 = e53.a.a(r6, r12, r5)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "DROP TRIGGER IF EXISTS `"
            r6.append(r7)
            r6.append(r5)
            r5 = 96
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            r0.m = r11
            r0.n = r12
            r0.o = r2
            r0.p = r4
            r0.q = r10
            r0.t = r3
            java.lang.Object r5 = defpackage.d43.b(r11, r5, r0)
            if (r5 != r1) goto L85
            return r1
        L85:
            r5 = r11
            r11 = r4
        L87:
            int r4 = r11 + 1
            r11 = r5
            goto L52
        L8b:
            b83 r10 = defpackage.b83.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e53.w(m32, int, s80):java.lang.Object");
    }

    public final void l(vg2 vg2Var) {
        k61.e(vg2Var, "connection");
        ci2 l0 = vg2Var.l0("PRAGMA query_only");
        try {
            l0.k0();
            boolean F = l0.F(0);
            q9.a(l0, null);
            if (F) {
                return;
            }
            ug2.a(vg2Var, "PRAGMA temp_store = MEMORY");
            ug2.a(vg2Var, "PRAGMA recursive_triggers = 1");
            ug2.a(vg2Var, "DROP TABLE IF EXISTS room_table_modification_log");
            if (this.d) {
                ug2.a(vg2Var, "CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
            } else {
                ug2.a(vg2Var, vu2.D("CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)", "TEMP", "", false, 4, null));
            }
            this.h.a();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                q9.a(l0, th);
                throw th2;
            }
        }
    }

    public final nr0 m(String[] strArr, int[] iArr, boolean z) {
        k61.e(strArr, "resolvedTableNames");
        k61.e(iArr, "tableIds");
        return tr0.v(new c(iArr, z, strArr, null));
    }

    public final boolean p(int[] iArr) {
        k61.e(iArr, "tableIds");
        return this.h.c(iArr);
    }

    public final boolean q(int[] iArr) {
        k61.e(iArr, "tableIds");
        return this.h.d(iArr);
    }

    public final void r(lv0 lv0Var, lv0 lv0Var2) {
        k61.e(lv0Var, "onRefreshScheduled");
        k61.e(lv0Var2, "onRefreshCompleted");
        if (this.j.compareAndSet(false, true)) {
            lv0Var.invoke();
            ci.b(this.a.t(), new u90("Room Invalidation Tracker Refresh"), null, new f(lv0Var2, null), 2, null);
        }
    }

    public final void s() {
        this.h.e();
    }

    public final void u(lv0 lv0Var) {
        k61.e(lv0Var, "<set-?>");
        this.k = lv0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object x(defpackage.s80 r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof e53.i
            if (r0 == 0) goto L13
            r0 = r8
            e53$i r0 = (e53.i) r0
            int r1 = r0.p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.p = r1
            goto L18
        L13:
            e53$i r0 = new e53$i
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.n
            java.lang.Object r1 = defpackage.l61.e()
            int r2 = r0.p
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r0 = r0.m
            m10 r0 = (defpackage.m10) r0
            defpackage.bf2.b(r8)     // Catch: java.lang.Throwable -> L2d
            goto L5b
        L2d:
            r8 = move-exception
            goto L63
        L2f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L37:
            defpackage.bf2.b(r8)
            sf2 r8 = r7.a
            m10 r8 = r8.s()
            boolean r2 = r8.a()
            if (r2 == 0) goto L67
            sf2 r2 = r7.a     // Catch: java.lang.Throwable -> L5f
            e53$j r4 = new e53$j     // Catch: java.lang.Throwable -> L5f
            r5 = 0
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L5f
            r0.m = r8     // Catch: java.lang.Throwable -> L5f
            r0.p = r3     // Catch: java.lang.Throwable -> L5f
            r3 = 0
            java.lang.Object r0 = r2.Q(r3, r4, r0)     // Catch: java.lang.Throwable -> L5f
            if (r0 != r1) goto L5a
            return r1
        L5a:
            r0 = r8
        L5b:
            r0.c()
            goto L67
        L5f:
            r0 = move-exception
            r6 = r0
            r0 = r8
            r8 = r6
        L63:
            r0.c()
            throw r8
        L67:
            b83 r8 = defpackage.b83.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e53.x(s80):java.lang.Object");
    }

    public final i12 y(String[] strArr) {
        k61.e(strArr, "names");
        String[] t = t(strArr);
        int length = t.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            String str = t[i2];
            Map map = this.f;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            k61.d(lowerCase, "toLowerCase(...)");
            Integer num = (Integer) map.get(lowerCase);
            if (num == null) {
                throw new IllegalArgumentException("There is no table with name " + str);
            }
            iArr[i2] = num.intValue();
        }
        return f53.a(t, iArr);
    }
}
