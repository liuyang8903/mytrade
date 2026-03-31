package defpackage;

import defpackage.gc;
import defpackage.z60;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class gc implements p60 {
    private final s60 a;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends nw2 implements bw0 {
        int n;
        private /* synthetic */ Object o;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: gc$a$a, reason: collision with other inner class name */
        public static final class C0095a implements q60 {
            final /* synthetic */ gc a;
            final /* synthetic */ t62 b;

            C0095a(gc gcVar, t62 t62Var) {
                this.a = gcVar;
                this.b = t62Var;
            }

            @Override // defpackage.q60
            public void a(Object obj) {
                this.b.w().r(this.a.f(obj) ? new z60.b(this.a.e()) : z60.a.a);
            }
        }

        a(s80 s80Var) {
            super(2, s80Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final b83 r(gc gcVar, C0095a c0095a) {
            gcVar.a.f(c0095a);
            return b83.a;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            a aVar = gc.this.new a(s80Var);
            aVar.o = obj;
            return aVar;
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                t62 t62Var = (t62) this.o;
                final C0095a c0095a = new C0095a(gc.this, t62Var);
                gc.this.a.c(c0095a);
                final gc gcVar = gc.this;
                lv0 lv0Var = new lv0() { // from class: fc
                    @Override // defpackage.lv0
                    public final Object invoke() {
                        b83 r;
                        r = gc.a.r(gc.this, c0095a);
                        return r;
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
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public final Object invoke(t62 t62Var, s80 s80Var) {
            return ((a) create(t62Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    public gc(s60 s60Var) {
        k61.e(s60Var, "tracker");
        this.a = s60Var;
    }

    @Override // defpackage.p60
    public boolean a(aj3 aj3Var) {
        k61.e(aj3Var, "workSpec");
        return c(aj3Var) && f(this.a.e());
    }

    @Override // defpackage.p60
    public nr0 b(x60 x60Var) {
        k61.e(x60Var, "constraints");
        return tr0.e(new a(null));
    }

    protected abstract int e();

    protected abstract boolean f(Object obj);
}
