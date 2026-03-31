package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class hk implements pw0 {
    public final f90 m;
    public final int n;
    public final th o;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends nw2 implements bw0 {
        int n;
        private /* synthetic */ Object o;
        final /* synthetic */ or0 p;
        final /* synthetic */ hk q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(or0 or0Var, hk hkVar, s80 s80Var) {
            super(2, s80Var);
            this.p = or0Var;
            this.q = hkVar;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            a aVar = new a(this.p, this.q, s80Var);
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
                or0 or0Var = this.p;
                ad2 o = this.q.o(w90Var);
                this.n = 1;
                if (tr0.o(or0Var, o, this) == e) {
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
    static final class b extends nw2 implements bw0 {
        int n;
        /* synthetic */ Object o;

        b(s80 s80Var) {
            super(2, s80Var);
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            b bVar = hk.this.new b(s80Var);
            bVar.o = obj;
            return bVar;
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                t62 t62Var = (t62) this.o;
                hk hkVar = hk.this;
                this.n = 1;
                if (hkVar.i(t62Var, this) == e) {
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
        public final Object invoke(t62 t62Var, s80 s80Var) {
            return ((b) create(t62Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    public hk(f90 f90Var, int i, th thVar) {
        this.m = f90Var;
        this.n = i;
        this.o = thVar;
    }

    static /* synthetic */ Object h(hk hkVar, or0 or0Var, s80 s80Var) {
        Object d = x90.d(new a(or0Var, hkVar, null), s80Var);
        return d == l61.e() ? d : b83.a;
    }

    @Override // defpackage.nr0
    public Object b(or0 or0Var, s80 s80Var) {
        return h(this, or0Var, s80Var);
    }

    @Override // defpackage.pw0
    public nr0 d(f90 f90Var, int i, th thVar) {
        f90 U = f90Var.U(this.m);
        if (thVar == th.m) {
            int i2 = this.n;
            if (i2 != -3) {
                if (i != -3) {
                    if (i2 != -2) {
                        if (i != -2) {
                            i += i2;
                            if (i < 0) {
                                i = Integer.MAX_VALUE;
                            }
                        }
                    }
                }
                i = i2;
            }
            thVar = this.o;
        }
        return (k61.a(U, this.m) && i == this.n && thVar == this.o) ? this : k(U, i, thVar);
    }

    protected String f() {
        return null;
    }

    protected abstract Object i(t62 t62Var, s80 s80Var);

    protected abstract hk k(f90 f90Var, int i, th thVar);

    public nr0 l() {
        return null;
    }

    public final bw0 m() {
        return new b(null);
    }

    public final int n() {
        int i = this.n;
        if (i == -3) {
            return -2;
        }
        return i;
    }

    public ad2 o(w90 w90Var) {
        return r62.d(w90Var, this.m, n(), this.o, aa0.o, null, m(), 16, null);
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String f = f();
        if (f != null) {
            arrayList.add(f);
        }
        if (this.m != fk0.m) {
            arrayList.add("context=" + this.m);
        }
        if (this.n != -3) {
            arrayList.add("capacity=" + this.n);
        }
        if (this.o != th.m) {
            arrayList.add("onBufferOverflow=" + this.o);
        }
        return kc0.a(this) + '[' + j20.c0(arrayList, ", ", null, null, 0, null, null, 62, null) + ']';
    }
}
