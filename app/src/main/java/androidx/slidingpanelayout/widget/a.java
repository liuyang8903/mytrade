package androidx.slidingpanelayout.widget;

import android.app.Activity;
import defpackage.b83;
import defpackage.bf2;
import defpackage.bw0;
import defpackage.ci;
import defpackage.hg3;
import defpackage.je3;
import defpackage.k61;
import defpackage.ks0;
import defpackage.l61;
import defpackage.mg0;
import defpackage.nr0;
import defpackage.nw2;
import defpackage.or0;
import defpackage.p71;
import defpackage.s80;
import defpackage.tr0;
import defpackage.u80;
import defpackage.w90;
import defpackage.x90;
import defpackage.ym0;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class a {
    private final je3 a;
    private final Executor b;
    private p71 c;
    private InterfaceC0043a d;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    /* renamed from: androidx.slidingpanelayout.widget.a$a, reason: collision with other inner class name */
    public interface InterfaceC0043a {
        void a(ks0 ks0Var);
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends nw2 implements bw0 {
        int n;
        final /* synthetic */ Activity p;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: androidx.slidingpanelayout.widget.a$b$a, reason: collision with other inner class name */
        public static final class C0044a implements or0 {
            final /* synthetic */ a m;

            public C0044a(a aVar) {
                this.m = aVar;
            }

            @Override // defpackage.or0
            public Object a(Object obj, s80 s80Var) {
                b83 b83Var;
                ks0 ks0Var = (ks0) obj;
                InterfaceC0043a interfaceC0043a = this.m.d;
                if (interfaceC0043a == null) {
                    b83Var = null;
                } else {
                    interfaceC0043a.a(ks0Var);
                    b83Var = b83.a;
                }
                return b83Var == l61.e() ? b83Var : b83.a;
            }
        }

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: androidx.slidingpanelayout.widget.a$b$b, reason: collision with other inner class name */
        public static final class C0045b implements nr0 {
            final /* synthetic */ nr0 m;
            final /* synthetic */ a n;

            /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
            /* renamed from: androidx.slidingpanelayout.widget.a$b$b$a, reason: collision with other inner class name */
            public static final class C0046a implements or0 {
                final /* synthetic */ or0 m;
                final /* synthetic */ a n;

                /* renamed from: androidx.slidingpanelayout.widget.a$b$b$a$a, reason: collision with other inner class name */
                public static final class C0047a extends u80 {
                    /* synthetic */ Object m;
                    int n;

                    public C0047a(s80 s80Var) {
                        super(s80Var);
                    }

                    @Override // defpackage.hc
                    public final Object invokeSuspend(Object obj) {
                        this.m = obj;
                        this.n |= Integer.MIN_VALUE;
                        return C0046a.this.a(null, this);
                    }
                }

                public C0046a(or0 or0Var, a aVar) {
                    this.m = or0Var;
                    this.n = aVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
                @Override // defpackage.or0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public java.lang.Object a(java.lang.Object r5, defpackage.s80 r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof androidx.slidingpanelayout.widget.a.b.C0045b.C0046a.C0047a
                        if (r0 == 0) goto L13
                        r0 = r6
                        androidx.slidingpanelayout.widget.a$b$b$a$a r0 = (androidx.slidingpanelayout.widget.a.b.C0045b.C0046a.C0047a) r0
                        int r1 = r0.n
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.n = r1
                        goto L18
                    L13:
                        androidx.slidingpanelayout.widget.a$b$b$a$a r0 = new androidx.slidingpanelayout.widget.a$b$b$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.m
                        java.lang.Object r1 = defpackage.l61.e()
                        int r2 = r0.n
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        defpackage.bf2.b(r6)
                        goto L4a
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        defpackage.bf2.b(r6)
                        or0 r6 = r4.m
                        hg3 r5 = (defpackage.hg3) r5
                        androidx.slidingpanelayout.widget.a r2 = r4.n
                        ks0 r5 = androidx.slidingpanelayout.widget.a.a(r2, r5)
                        if (r5 != 0) goto L41
                        goto L4a
                    L41:
                        r0.n = r3
                        java.lang.Object r5 = r6.a(r5, r0)
                        if (r5 != r1) goto L4a
                        return r1
                    L4a:
                        b83 r5 = defpackage.b83.a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.slidingpanelayout.widget.a.b.C0045b.C0046a.a(java.lang.Object, s80):java.lang.Object");
                }
            }

            public C0045b(nr0 nr0Var, a aVar) {
                this.m = nr0Var;
                this.n = aVar;
            }

            @Override // defpackage.nr0
            public Object b(or0 or0Var, s80 s80Var) {
                Object b = this.m.b(new C0046a(or0Var, this.n), s80Var);
                return b == l61.e() ? b : b83.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Activity activity, s80 s80Var) {
            super(2, s80Var);
            this.p = activity;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return a.this.new b(this.p, s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                nr0 k = tr0.k(new C0045b(a.this.a.a(this.p), a.this));
                C0044a c0044a = new C0044a(a.this);
                this.n = 1;
                if (k.b(c0044a, this) == e) {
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
            return ((b) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    public a(je3 je3Var, Executor executor) {
        k61.e(je3Var, "windowInfoTracker");
        k61.e(executor, "executor");
        this.a = je3Var;
        this.b = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ks0 d(hg3 hg3Var) {
        Object obj;
        Iterator it = hg3Var.a().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((mg0) obj) instanceof ks0) {
                break;
            }
        }
        if (obj instanceof ks0) {
            return (ks0) obj;
        }
        return null;
    }

    public final void e(Activity activity) {
        p71 b2;
        k61.e(activity, "activity");
        p71 p71Var = this.c;
        if (p71Var != null) {
            p71.a.a(p71Var, null, 1, null);
        }
        b2 = ci.b(x90.a(ym0.b(this.b)), null, null, new b(activity, null), 3, null);
        this.c = b2;
    }

    public final void f(InterfaceC0043a interfaceC0043a) {
        k61.e(interfaceC0043a, "onFoldingFeatureChangeListener");
        this.d = interfaceC0043a;
    }

    public final void g() {
        p71 p71Var = this.c;
        if (p71Var == null) {
            return;
        }
        p71.a.a(p71Var, null, 1, null);
    }
}
