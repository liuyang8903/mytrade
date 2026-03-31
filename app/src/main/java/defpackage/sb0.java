package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class sb0 {
    public static final a a = new a(null);

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: sb0$a$a, reason: collision with other inner class name */
        static final class C0176a extends nw2 implements bw0 {
            int n;
            /* synthetic */ Object o;
            final /* synthetic */ List p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0176a(List list, s80 s80Var) {
                super(2, s80Var);
                this.p = list;
            }

            @Override // defpackage.hc
            public final s80 create(Object obj, s80 s80Var) {
                C0176a c0176a = new C0176a(this.p, s80Var);
                c0176a.o = obj;
                return c0176a;
            }

            @Override // defpackage.hc
            public final Object invokeSuspend(Object obj) {
                Object e = l61.e();
                int i = this.n;
                if (i == 0) {
                    bf2.b(obj);
                    z41 z41Var = (z41) this.o;
                    a aVar = sb0.a;
                    List list = this.p;
                    this.n = 1;
                    if (aVar.c(list, z41Var, this) == e) {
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
            public final Object invoke(z41 z41Var, s80 s80Var) {
                return ((C0176a) create(z41Var, s80Var)).invokeSuspend(b83.a);
            }
        }

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        static final class b extends u80 {
            Object m;
            Object n;
            /* synthetic */ Object o;
            int q;

            b(s80 s80Var) {
                super(s80Var);
            }

            @Override // defpackage.hc
            public final Object invokeSuspend(Object obj) {
                this.o = obj;
                this.q |= Integer.MIN_VALUE;
                return a.this.c(null, null, this);
            }
        }

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        static final class c extends nw2 implements bw0 {
            Object n;
            Object o;
            Object p;
            int q;
            /* synthetic */ Object r;
            final /* synthetic */ List s;
            final /* synthetic */ List t;

            /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
            /* renamed from: sb0$a$c$a, reason: collision with other inner class name */
            static final class C0177a extends nw2 implements nv0 {
                int n;
                final /* synthetic */ rb0 o;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0177a(rb0 rb0Var, s80 s80Var) {
                    super(1, s80Var);
                    this.o = rb0Var;
                }

                @Override // defpackage.hc
                public final s80 create(s80 s80Var) {
                    return new C0177a(this.o, s80Var);
                }

                @Override // defpackage.hc
                public final Object invokeSuspend(Object obj) {
                    Object e = l61.e();
                    int i = this.n;
                    if (i == 0) {
                        bf2.b(obj);
                        rb0 rb0Var = this.o;
                        this.n = 1;
                        if (rb0Var.b(this) == e) {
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

                @Override // defpackage.nv0
                /* renamed from: o, reason: merged with bridge method [inline-methods] */
                public final Object invoke(s80 s80Var) {
                    return ((C0177a) create(s80Var)).invokeSuspend(b83.a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(List list, List list2, s80 s80Var) {
                super(2, s80Var);
                this.s = list;
                this.t = list2;
            }

            @Override // defpackage.hc
            public final s80 create(Object obj, s80 s80Var) {
                c cVar = new c(this.s, this.t, s80Var);
                cVar.r = obj;
                return cVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x006e  */
            /* JADX WARN: Removed duplicated region for block: B:16:0x008a  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x008c A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:8:0x004a  */
            @Override // defpackage.hc
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                /*
                    r9 = this;
                    java.lang.Object r0 = defpackage.l61.e()
                    int r1 = r9.q
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L37
                    if (r1 == r3) goto L22
                    if (r1 != r2) goto L1a
                    java.lang.Object r1 = r9.n
                    java.util.Iterator r1 = (java.util.Iterator) r1
                    java.lang.Object r4 = r9.r
                    java.util.List r4 = (java.util.List) r4
                    defpackage.bf2.b(r10)
                    goto L44
                L1a:
                    java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r10.<init>(r0)
                    throw r10
                L22:
                    java.lang.Object r1 = r9.p
                    java.lang.Object r4 = r9.o
                    rb0 r4 = (defpackage.rb0) r4
                    java.lang.Object r5 = r9.n
                    java.util.Iterator r5 = (java.util.Iterator) r5
                    java.lang.Object r6 = r9.r
                    java.util.List r6 = (java.util.List) r6
                    defpackage.bf2.b(r10)
                    r8 = r6
                    r6 = r4
                    r4 = r8
                    goto L66
                L37:
                    defpackage.bf2.b(r10)
                    java.lang.Object r10 = r9.r
                    java.util.List r1 = r9.s
                    java.util.List r4 = r9.t
                    java.util.Iterator r1 = r1.iterator()
                L44:
                    boolean r5 = r1.hasNext()
                    if (r5 == 0) goto L8c
                    java.lang.Object r5 = r1.next()
                    rb0 r5 = (defpackage.rb0) r5
                    r9.r = r4
                    r9.n = r1
                    r9.o = r5
                    r9.p = r10
                    r9.q = r3
                    java.lang.Object r6 = r5.c(r10, r9)
                    if (r6 != r0) goto L61
                    goto L87
                L61:
                    r8 = r1
                    r1 = r10
                    r10 = r6
                    r6 = r5
                    r5 = r8
                L66:
                    java.lang.Boolean r10 = (java.lang.Boolean) r10
                    boolean r10 = r10.booleanValue()
                    if (r10 == 0) goto L8a
                    sb0$a$c$a r10 = new sb0$a$c$a
                    r7 = 0
                    r10.<init>(r6, r7)
                    r4.add(r10)
                    r9.r = r4
                    r9.n = r5
                    r9.o = r7
                    r9.p = r7
                    r9.q = r2
                    java.lang.Object r10 = r6.a(r1, r9)
                    if (r10 != r0) goto L88
                L87:
                    return r0
                L88:
                    r1 = r5
                    goto L44
                L8a:
                    r10 = r1
                    goto L88
                L8c:
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: sb0.a.c.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // defpackage.bw0
            /* renamed from: o, reason: merged with bridge method [inline-methods] */
            public final Object invoke(Object obj, s80 s80Var) {
                return ((c) create(obj, s80Var)).invokeSuspend(b83.a);
            }
        }

        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:16:0x006f  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0098  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x009b  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0046  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0086 -> B:13:0x0069). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0089 -> B:13:0x0069). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object c(java.util.List r7, defpackage.z41 r8, defpackage.s80 r9) {
            /*
                r6 = this;
                boolean r0 = r9 instanceof sb0.a.b
                if (r0 == 0) goto L13
                r0 = r9
                sb0$a$b r0 = (sb0.a.b) r0
                int r1 = r0.q
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.q = r1
                goto L18
            L13:
                sb0$a$b r0 = new sb0$a$b
                r0.<init>(r9)
            L18:
                java.lang.Object r9 = r0.o
                java.lang.Object r1 = defpackage.l61.e()
                int r2 = r0.q
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L46
                if (r2 == r4) goto L3e
                if (r2 != r3) goto L36
                java.lang.Object r7 = r0.n
                java.util.Iterator r7 = (java.util.Iterator) r7
                java.lang.Object r8 = r0.m
                hd2 r8 = (defpackage.hd2) r8
                defpackage.bf2.b(r9)     // Catch: java.lang.Throwable -> L34
                goto L69
            L34:
                r9 = move-exception
                goto L82
            L36:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L3e:
                java.lang.Object r7 = r0.m
                java.util.List r7 = (java.util.List) r7
                defpackage.bf2.b(r9)
                goto L60
            L46:
                defpackage.bf2.b(r9)
                java.util.ArrayList r9 = new java.util.ArrayList
                r9.<init>()
                sb0$a$c r2 = new sb0$a$c
                r5 = 0
                r2.<init>(r7, r9, r5)
                r0.m = r9
                r0.q = r4
                java.lang.Object r7 = r8.a(r2, r0)
                if (r7 != r1) goto L5f
                goto L81
            L5f:
                r7 = r9
            L60:
                hd2 r8 = new hd2
                r8.<init>()
                java.util.Iterator r7 = r7.iterator()
            L69:
                boolean r9 = r7.hasNext()
                if (r9 == 0) goto L92
                java.lang.Object r9 = r7.next()
                nv0 r9 = (defpackage.nv0) r9
                r0.m = r8     // Catch: java.lang.Throwable -> L34
                r0.n = r7     // Catch: java.lang.Throwable -> L34
                r0.q = r3     // Catch: java.lang.Throwable -> L34
                java.lang.Object r9 = r9.invoke(r0)     // Catch: java.lang.Throwable -> L34
                if (r9 != r1) goto L69
            L81:
                return r1
            L82:
                java.lang.Object r2 = r8.m
                if (r2 != 0) goto L89
                r8.m = r9
                goto L69
            L89:
                defpackage.k61.b(r2)
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                defpackage.nm0.a(r2, r9)
                goto L69
            L92:
                java.lang.Object r7 = r8.m
                java.lang.Throwable r7 = (java.lang.Throwable) r7
                if (r7 != 0) goto L9b
                b83 r7 = defpackage.b83.a
                return r7
            L9b:
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: sb0.a.c(java.util.List, z41, s80):java.lang.Object");
        }

        public final bw0 b(List list) {
            k61.e(list, "migrations");
            return new C0176a(list, null);
        }

        private a() {
        }
    }
}
