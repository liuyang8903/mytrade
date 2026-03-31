package defpackage;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import defpackage.n52;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class h71 {
    static final /* synthetic */ i91[] f = {kd2.f(new i72(h71.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0))};
    private final Context a;
    private final String b;
    private final ThreadLocal c;
    private final uc2 d;
    private final tb0 e;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends nw2 implements bw0 {
        int n;
        final /* synthetic */ nv0 p;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: h71$a$a, reason: collision with other inner class name */
        static final class C0098a extends nw2 implements bw0 {
            int n;
            /* synthetic */ Object o;
            final /* synthetic */ nv0 p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0098a(nv0 nv0Var, s80 s80Var) {
                super(2, s80Var);
                this.p = nv0Var;
            }

            @Override // defpackage.hc
            public final s80 create(Object obj, s80 s80Var) {
                C0098a c0098a = new C0098a(this.p, s80Var);
                c0098a.o = obj;
                return c0098a;
            }

            @Override // defpackage.hc
            public final Object invokeSuspend(Object obj) {
                l61.e();
                if (this.n != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
                this.p.invoke((jo1) this.o);
                return b83.a;
            }

            @Override // defpackage.bw0
            /* renamed from: o, reason: merged with bridge method [inline-methods] */
            public final Object invoke(jo1 jo1Var, s80 s80Var) {
                return ((C0098a) create(jo1Var, s80Var)).invokeSuspend(b83.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(nv0 nv0Var, s80 s80Var) {
            super(2, s80Var);
            this.p = nv0Var;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return h71.this.new a(this.p, s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            try {
                if (i == 0) {
                    bf2.b(obj);
                    if (k61.a(h71.this.c.get(), qg.a(true))) {
                        throw new IllegalStateException("Don't call JavaDataStorage.edit() from within an existing edit() callback.\nThis causes deadlocks, and is generally indicative of a code smell.\nInstead, either pass around the initial `MutablePreferences` instance, or don't do everything in a single callback. ");
                    }
                    h71.this.c.set(qg.a(true));
                    tb0 tb0Var = h71.this.e;
                    C0098a c0098a = new C0098a(this.p, null);
                    this.n = 1;
                    obj = s52.a(tb0Var, c0098a, this);
                    if (obj == e) {
                        return e;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    bf2.b(obj);
                }
                return (n52) obj;
            } finally {
                h71.this.c.set(qg.a(false));
            }
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((a) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends nw2 implements bw0 {
        int n;

        b(s80 s80Var) {
            super(2, s80Var);
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return h71.this.new b(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Map a;
            Object e = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                nr0 b = h71.this.e.b();
                this.n = 1;
                obj = tr0.t(b, this);
                if (obj == e) {
                    return e;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
            }
            n52 n52Var = (n52) obj;
            return (n52Var == null || (a = n52Var.a()) == null) ? lh1.h() : a;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((b) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class c extends nw2 implements bw0 {
        int n;
        final /* synthetic */ n52.a p;
        final /* synthetic */ Object q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(n52.a aVar, Object obj, s80 s80Var) {
            super(2, s80Var);
            this.p = aVar;
            this.q = obj;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return h71.this.new c(this.p, this.q, s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object b;
            Object e = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                nr0 b2 = h71.this.e.b();
                this.n = 1;
                obj = tr0.t(b2, this);
                if (obj == e) {
                    return e;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
            }
            n52 n52Var = (n52) obj;
            return (n52Var == null || (b = n52Var.b(this.p)) == null) ? this.q : b;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((c) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class d extends nw2 implements bw0 {
        int n;
        final /* synthetic */ n52.a p;
        final /* synthetic */ Object q;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        static final class a extends nw2 implements bw0 {
            int n;
            /* synthetic */ Object o;
            final /* synthetic */ n52.a p;
            final /* synthetic */ Object q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(n52.a aVar, Object obj, s80 s80Var) {
                super(2, s80Var);
                this.p = aVar;
                this.q = obj;
            }

            @Override // defpackage.hc
            public final s80 create(Object obj, s80 s80Var) {
                a aVar = new a(this.p, this.q, s80Var);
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
                ((jo1) this.o).i(this.p, this.q);
                return b83.a;
            }

            @Override // defpackage.bw0
            /* renamed from: o, reason: merged with bridge method [inline-methods] */
            public final Object invoke(jo1 jo1Var, s80 s80Var) {
                return ((a) create(jo1Var, s80Var)).invokeSuspend(b83.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(n52.a aVar, Object obj, s80 s80Var) {
            super(2, s80Var);
            this.p = aVar;
            this.q = obj;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return h71.this.new d(this.p, this.q, s80Var);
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
            tb0 tb0Var = h71.this.e;
            a aVar = new a(this.p, this.q, null);
            this.n = 1;
            Object a2 = s52.a(tb0Var, aVar, this);
            return a2 == e ? e : a2;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((d) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    public h71(Context context, String str) {
        k61.e(context, "context");
        k61.e(str, "name");
        this.a = context;
        this.b = str;
        this.c = new ThreadLocal();
        this.d = i52.b(str, new ae2(new nv0() { // from class: f71
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                n52 e;
                e = h71.e(h71.this, (ca0) obj);
                return e;
            }
        }), new nv0() { // from class: g71
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                List f2;
                f2 = h71.f(h71.this, (Context) obj);
                return f2;
            }
        }, null, 8, null);
        this.e = i(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n52 e(h71 h71Var, ca0 ca0Var) {
        k61.e(ca0Var, "ex");
        Log.w(kd2.b(h71.class).b(), "CorruptionException in " + h71Var.b + " DataStore running in process " + Process.myPid(), ca0Var);
        return p52.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List f(h71 h71Var, Context context) {
        k61.e(context, "it");
        return j20.d(dq2.b(context, h71Var.b, null, 4, null));
    }

    private final tb0 i(Context context) {
        return (tb0) this.d.a(context, f[0]);
    }

    public final n52 g(nv0 nv0Var) {
        Object b2;
        k61.e(nv0Var, "transform");
        b2 = bi.b(null, new a(nv0Var, null), 1, null);
        return (n52) b2;
    }

    public final Map h() {
        Object b2;
        b2 = bi.b(null, new b(null), 1, null);
        return (Map) b2;
    }

    public final Object j(n52.a aVar, Object obj) {
        Object b2;
        k61.e(aVar, "key");
        b2 = bi.b(null, new c(aVar, obj, null), 1, null);
        return b2;
    }

    public final n52 k(n52.a aVar, Object obj) {
        Object b2;
        k61.e(aVar, "key");
        b2 = bi.b(null, new d(aVar, obj, null), 1, null);
        return (n52) b2;
    }
}
