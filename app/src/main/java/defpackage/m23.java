package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class m23 {
    private static final String a;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends mk2 implements zr0 {
        int q;
        final /* synthetic */ l23 r;
        final /* synthetic */ a43 s;
        final /* synthetic */ lq1 t;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: m23$a$a, reason: collision with other inner class name */
        static final class C0115a implements wn0 {
            final /* synthetic */ lq1 m;
            final /* synthetic */ a43 n;

            C0115a(lq1 lq1Var, a43 a43Var) {
                this.m = lq1Var;
                this.n = a43Var;
            }

            @Override // defpackage.wn0
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object a(s50 s50Var, n70 n70Var) {
                this.m.a(this.n, s50Var);
                return qu2.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(l23 l23Var, a43 a43Var, lq1 lq1Var, n70 n70Var) {
            super(2, n70Var);
            this.r = l23Var;
            this.s = a43Var;
            this.t = lq1Var;
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(l80 l80Var, n70 n70Var) {
            return ((a) s(l80Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            return new a(this.r, this.s, this.t, n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            Object c = w11.c();
            int i = this.q;
            if (i == 0) {
                g52.b(obj);
                vn0 b = this.r.b(this.s);
                C0115a c0115a = new C0115a(this.t, this.s);
                this.q = 1;
                if (b.b(c0115a, this) == c) {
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

    static {
        String i = e91.i("WorkConstraintsTracker");
        v11.d(i, "tagWithPrefix(\"WorkConstraintsTracker\")");
        a = i;
    }

    public static final fn1 a(Context context) {
        v11.e(context, "context");
        Object systemService = context.getSystemService("connectivity");
        v11.c(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        return new fn1((ConnectivityManager) systemService, 0L, 2, null);
    }

    public static final t21 c(l23 l23Var, a43 a43Var, c80 c80Var, lq1 lq1Var) {
        t21 b;
        v11.e(l23Var, "<this>");
        v11.e(a43Var, "spec");
        v11.e(c80Var, "dispatcher");
        v11.e(lq1Var, "listener");
        b = oh.b(m80.a(c80Var), null, null, new a(l23Var, a43Var, lq1Var, null), 3, null);
        return b;
    }
}
