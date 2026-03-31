package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class sg3 {
    private static final String a;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends nw2 implements bw0 {
        int n;
        final /* synthetic */ rg3 o;
        final /* synthetic */ aj3 p;
        final /* synthetic */ my1 q;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: sg3$a$a, reason: collision with other inner class name */
        static final class C0178a implements or0 {
            final /* synthetic */ my1 m;
            final /* synthetic */ aj3 n;

            C0178a(my1 my1Var, aj3 aj3Var) {
                this.m = my1Var;
                this.n = aj3Var;
            }

            @Override // defpackage.or0
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object a(z60 z60Var, s80 s80Var) {
                this.m.a(this.n, z60Var);
                return b83.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(rg3 rg3Var, aj3 aj3Var, my1 my1Var, s80 s80Var) {
            super(2, s80Var);
            this.o = rg3Var;
            this.p = aj3Var;
            this.q = my1Var;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return new a(this.o, this.p, this.q, s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                nr0 d = this.o.d(this.p);
                C0178a c0178a = new C0178a(this.q, this.p);
                this.n = 1;
                if (d.b(c0178a, this) == e) {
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

    static {
        String i = ge1.i("WorkConstraintsTracker");
        k61.d(i, "tagWithPrefix(...)");
        a = i;
    }

    public static final rt1 a(Context context) {
        k61.e(context, "context");
        Object systemService = context.getSystemService("connectivity");
        k61.c(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        return new rt1((ConnectivityManager) systemService, 0L, 2, null);
    }

    public static final p71 c(rg3 rg3Var, aj3 aj3Var, m90 m90Var, my1 my1Var) {
        p71 b;
        k61.e(rg3Var, "<this>");
        k61.e(aj3Var, "spec");
        k61.e(m90Var, "dispatcher");
        k61.e(my1Var, "listener");
        b = ci.b(x90.a(m90Var), null, null, new a(rg3Var, aj3Var, my1Var, null), 3, null);
        return b;
    }
}
