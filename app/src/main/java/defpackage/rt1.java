package defpackage;

import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.os.Build;
import defpackage.jm2;
import defpackage.p71;
import defpackage.rt1;
import defpackage.z60;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class rt1 implements p60 {
    private final ConnectivityManager a;
    private final long b;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends nw2 implements bw0 {
        int n;
        private /* synthetic */ Object o;
        final /* synthetic */ x60 p;
        final /* synthetic */ rt1 q;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: rt1$a$a, reason: collision with other inner class name */
        static final class C0174a extends nw2 implements bw0 {
            int n;
            final /* synthetic */ rt1 o;
            final /* synthetic */ t62 p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0174a(rt1 rt1Var, t62 t62Var, s80 s80Var) {
                super(2, s80Var);
                this.o = rt1Var;
                this.p = t62Var;
            }

            @Override // defpackage.hc
            public final s80 create(Object obj, s80 s80Var) {
                return new C0174a(this.o, this.p, s80Var);
            }

            @Override // defpackage.hc
            public final Object invokeSuspend(Object obj) {
                String str;
                Object e = l61.e();
                int i = this.n;
                if (i == 0) {
                    bf2.b(obj);
                    long j = this.o.b;
                    this.n = 1;
                    if (zd0.b(j, this) == e) {
                        return e;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    bf2.b(obj);
                }
                ge1 e2 = ge1.e();
                str = sg3.a;
                e2.a(str, "NetworkRequestConstraintController didn't receive neither onCapabilitiesChanged/onLost callback, sending `ConstraintsNotMet` after " + this.o.b + " ms");
                this.p.r(new z60.b(7));
                return b83.a;
            }

            @Override // defpackage.bw0
            /* renamed from: o, reason: merged with bridge method [inline-methods] */
            public final Object invoke(w90 w90Var, s80 s80Var) {
                return ((C0174a) create(w90Var, s80Var)).invokeSuspend(b83.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(x60 x60Var, rt1 rt1Var, s80 s80Var) {
            super(2, s80Var);
            this.p = x60Var;
            this.q = rt1Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final b83 s(p71 p71Var, t62 t62Var, z60 z60Var) {
            p71.a.a(p71Var, null, 1, null);
            t62Var.r(z60Var);
            return b83.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final b83 t(lv0 lv0Var) {
            lv0Var.invoke();
            return b83.a;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            a aVar = new a(this.p, this.q, s80Var);
            aVar.o = obj;
            return aVar;
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            final p71 b;
            Object e = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                final t62 t62Var = (t62) this.o;
                NetworkRequest d = this.p.d();
                if (d == null) {
                    jm2.a.a(t62Var.w(), null, 1, null);
                    return b83.a;
                }
                b = ci.b(t62Var, null, null, new C0174a(this.q, t62Var, null), 3, null);
                nv0 nv0Var = new nv0() { // from class: pt1
                    @Override // defpackage.nv0
                    public final Object invoke(Object obj2) {
                        b83 s;
                        s = rt1.a.s(p71.this, t62Var, (z60) obj2);
                        return s;
                    }
                };
                final lv0 b2 = Build.VERSION.SDK_INT >= 30 ? bq2.a.b(this.q.a, d, nv0Var) : x41.b.b(this.q.a, d, nv0Var);
                lv0 lv0Var = new lv0() { // from class: qt1
                    @Override // defpackage.lv0
                    public final Object invoke() {
                        b83 t;
                        t = rt1.a.t(lv0.this);
                        return t;
                    }
                };
                this.n = 1;
                if (r62.a(t62Var, lv0Var, this) == e) {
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
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final Object invoke(t62 t62Var, s80 s80Var) {
            return ((a) create(t62Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    public rt1(ConnectivityManager connectivityManager, long j) {
        k61.e(connectivityManager, "connManager");
        this.a = connectivityManager;
        this.b = j;
    }

    @Override // defpackage.p60
    public boolean a(aj3 aj3Var) {
        k61.e(aj3Var, "workSpec");
        if (c(aj3Var)) {
            throw new IllegalStateException("isCurrentlyConstrained() must never be called onNetworkRequestConstraintController. isCurrentlyConstrained() is called only on older platforms where NetworkRequest isn't supported");
        }
        return false;
    }

    @Override // defpackage.p60
    public nr0 b(x60 x60Var) {
        k61.e(x60Var, "constraints");
        return tr0.e(new a(x60Var, this, null));
    }

    @Override // defpackage.p60
    public boolean c(aj3 aj3Var) {
        k61.e(aj3Var, "workSpec");
        return aj3Var.j.d() != null;
    }

    public /* synthetic */ rt1(ConnectivityManager connectivityManager, long j, int i, qc0 qc0Var) {
        this(connectivityManager, (i & 2) != 0 ? 1000L : j);
    }
}
