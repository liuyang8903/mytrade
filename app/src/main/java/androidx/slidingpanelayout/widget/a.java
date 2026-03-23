package androidx.slidingpanelayout.widget;

import android.app.Activity;
import defpackage.bo0;
import defpackage.d23;
import defpackage.g52;
import defpackage.i03;
import defpackage.je0;
import defpackage.jk0;
import defpackage.l80;
import defpackage.m80;
import defpackage.mk2;
import defpackage.n70;
import defpackage.oh;
import defpackage.p70;
import defpackage.po0;
import defpackage.qu2;
import defpackage.t21;
import defpackage.v11;
import defpackage.vn0;
import defpackage.w11;
import defpackage.wn0;
import defpackage.zr0;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class a {
    private final i03 a;
    private final Executor b;
    private t21 c;
    private InterfaceC0044a d;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    /* renamed from: androidx.slidingpanelayout.widget.a$a, reason: collision with other inner class name */
    public interface InterfaceC0044a {
        void a(po0 po0Var);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends mk2 implements zr0 {
        int q;
        final /* synthetic */ Activity s;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: androidx.slidingpanelayout.widget.a$b$a, reason: collision with other inner class name */
        public static final class C0045a implements wn0 {
            final /* synthetic */ a m;

            public C0045a(a aVar) {
                this.m = aVar;
            }

            @Override // defpackage.wn0
            public Object a(Object obj, n70 n70Var) {
                qu2 qu2Var;
                po0 po0Var = (po0) obj;
                InterfaceC0044a interfaceC0044a = this.m.d;
                if (interfaceC0044a == null) {
                    qu2Var = null;
                } else {
                    interfaceC0044a.a(po0Var);
                    qu2Var = qu2.a;
                }
                return qu2Var == w11.c() ? qu2Var : qu2.a;
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: androidx.slidingpanelayout.widget.a$b$b, reason: collision with other inner class name */
        public static final class C0046b implements vn0 {
            final /* synthetic */ vn0 m;
            final /* synthetic */ a n;

            /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
            /* renamed from: androidx.slidingpanelayout.widget.a$b$b$a, reason: collision with other inner class name */
            public static final class C0047a implements wn0 {
                final /* synthetic */ wn0 m;
                final /* synthetic */ a n;

                /* renamed from: androidx.slidingpanelayout.widget.a$b$b$a$a, reason: collision with other inner class name */
                public static final class C0048a extends p70 {
                    /* synthetic */ Object p;
                    int q;

                    public C0048a(n70 n70Var) {
                        super(n70Var);
                    }

                    @Override // defpackage.cc
                    public final Object x(Object obj) {
                        this.p = obj;
                        this.q |= Integer.MIN_VALUE;
                        return C0047a.this.a(null, this);
                    }
                }

                public C0047a(wn0 wn0Var, a aVar) {
                    this.m = wn0Var;
                    this.n = aVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
                @Override // defpackage.wn0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public java.lang.Object a(java.lang.Object r5, defpackage.n70 r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof androidx.slidingpanelayout.widget.a.b.C0046b.C0047a.C0048a
                        if (r0 == 0) goto L13
                        r0 = r6
                        androidx.slidingpanelayout.widget.a$b$b$a$a r0 = (androidx.slidingpanelayout.widget.a.b.C0046b.C0047a.C0048a) r0
                        int r1 = r0.q
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.q = r1
                        goto L18
                    L13:
                        androidx.slidingpanelayout.widget.a$b$b$a$a r0 = new androidx.slidingpanelayout.widget.a$b$b$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.p
                        java.lang.Object r1 = defpackage.w11.c()
                        int r2 = r0.q
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        defpackage.g52.b(r6)
                        goto L4a
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        defpackage.g52.b(r6)
                        wn0 r6 = r4.m
                        d23 r5 = (defpackage.d23) r5
                        androidx.slidingpanelayout.widget.a r2 = r4.n
                        po0 r5 = androidx.slidingpanelayout.widget.a.a(r2, r5)
                        if (r5 != 0) goto L41
                        goto L4a
                    L41:
                        r0.q = r3
                        java.lang.Object r5 = r6.a(r5, r0)
                        if (r5 != r1) goto L4a
                        return r1
                    L4a:
                        qu2 r5 = defpackage.qu2.a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.slidingpanelayout.widget.a.b.C0046b.C0047a.a(java.lang.Object, n70):java.lang.Object");
                }
            }

            public C0046b(vn0 vn0Var, a aVar) {
                this.m = vn0Var;
                this.n = aVar;
            }

            @Override // defpackage.vn0
            public Object b(wn0 wn0Var, n70 n70Var) {
                Object b = this.m.b(new C0047a(wn0Var, this.n), n70Var);
                return b == w11.c() ? b : qu2.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Activity activity, n70 n70Var) {
            super(2, n70Var);
            this.s = activity;
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(l80 l80Var, n70 n70Var) {
            return ((b) s(l80Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            return a.this.new b(this.s, n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            Object c = w11.c();
            int i = this.q;
            if (i == 0) {
                g52.b(obj);
                vn0 k = bo0.k(new C0046b(a.this.a.a(this.s), a.this));
                C0045a c0045a = new C0045a(a.this);
                this.q = 1;
                if (k.b(c0045a, this) == c) {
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

    public a(i03 i03Var, Executor executor) {
        v11.e(i03Var, "windowInfoTracker");
        v11.e(executor, "executor");
        this.a = i03Var;
        this.b = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final po0 d(d23 d23Var) {
        Object obj;
        Iterator it = d23Var.a().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((je0) obj) instanceof po0) {
                break;
            }
        }
        if (obj instanceof po0) {
            return (po0) obj;
        }
        return null;
    }

    public final void e(Activity activity) {
        t21 b2;
        v11.e(activity, "activity");
        t21 t21Var = this.c;
        if (t21Var != null) {
            t21.a.a(t21Var, null, 1, null);
        }
        b2 = oh.b(m80.a(jk0.b(this.b)), null, null, new b(activity, null), 3, null);
        this.c = b2;
    }

    public final void f(InterfaceC0044a interfaceC0044a) {
        v11.e(interfaceC0044a, "onFoldingFeatureChangeListener");
        this.d = interfaceC0044a;
    }

    public final void g() {
        t21 t21Var = this.c;
        if (t21Var == null) {
            return;
        }
        t21.a.a(t21Var, null, 1, null);
    }
}
