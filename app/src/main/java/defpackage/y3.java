package defpackage;

import android.content.Context;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.f0;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class y3 implements ws0 {
    private final gy2 m;
    private final Context n;
    private volatile w3 o;
    private final Object p = new Object();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements f0.c {
        final /* synthetic */ Context a;

        a(Context context) {
            this.a = context;
        }

        @Override // androidx.lifecycle.f0.c
        public /* synthetic */ tx2 a(Class cls) {
            return ay2.b(this, cls);
        }

        @Override // androidx.lifecycle.f0.c
        public tx2 b(Class cls, z80 z80Var) {
            d82 d82Var = new d82(z80Var);
            return new c(((b) ui0.a(this.a, b.class)).f().a(d82Var).build(), d82Var);
        }

        @Override // androidx.lifecycle.f0.c
        public /* synthetic */ tx2 c(c41 c41Var, z80 z80Var) {
            return ay2.a(this, c41Var, z80Var);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface b {
        x3 f();
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class c extends tx2 {
        private final w3 n;
        private final d82 o;

        c(w3 w3Var, d82 d82Var) {
            this.n = w3Var;
            this.o = d82Var;
        }

        @Override // defpackage.tx2
        protected void l() {
            super.l();
            ((k52) ((d) vi0.a(this.n, d.class)).a()).a();
        }

        w3 m() {
            return this.n;
        }

        d82 o() {
            return this.o;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface d {
        a4 a();
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static abstract class e {
        static a4 a() {
            return new k52();
        }
    }

    y3(ComponentActivity componentActivity) {
        this.m = componentActivity;
        this.n = componentActivity;
    }

    private w3 a() {
        return ((c) d(this.m, this.n).b(c.class)).m();
    }

    private f0 d(gy2 gy2Var, Context context) {
        return new f0(gy2Var, new a(context));
    }

    @Override // defpackage.ws0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public w3 e() {
        if (this.o == null) {
            synchronized (this.p) {
                try {
                    if (this.o == null) {
                        this.o = a();
                    }
                } finally {
                }
            }
        }
        return this.o;
    }

    public d82 c() {
        return ((c) d(this.m, this.n).b(c.class)).o();
    }
}
