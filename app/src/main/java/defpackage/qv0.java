package defpackage;

import android.app.Activity;
import androidx.lifecycle.a0;
import androidx.lifecycle.f0;
import defpackage.z80;
import java.io.Closeable;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class qv0 implements f0.c {
    public static final z80.c d = new b();
    private final Map a;
    private final f0.c b;
    private final f0.c c;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements f0.c {
        final /* synthetic */ vx2 a;

        a(vx2 vx2Var) {
            this.a = vx2Var;
        }

        private tx2 d(ux2 ux2Var, Class cls, z80 z80Var) {
            ny1 ny1Var = (ny1) ((d) vi0.a(ux2Var, d.class)).a().get(cls);
            lr0 lr0Var = (lr0) z80Var.a(qv0.d);
            Object obj = ((d) vi0.a(ux2Var, d.class)).b().get(cls);
            if (obj == null) {
                if (lr0Var != null) {
                    throw new IllegalStateException("Found creation callback but class " + cls.getName() + " does not have an assisted factory specified in @HiltViewModel.");
                }
                if (ny1Var != null) {
                    return (tx2) ny1Var.get();
                }
                throw new IllegalStateException("Expected the @HiltViewModel-annotated class " + cls.getName() + " to be available in the multi-binding of @HiltViewModelMap but none was found.");
            }
            if (ny1Var != null) {
                throw new AssertionError("Found the @HiltViewModel-annotated class " + cls.getName() + " in both the multi-bindings of @HiltViewModelMap and @HiltViewModelAssistedMap.");
            }
            if (lr0Var != null) {
                return (tx2) lr0Var.g(obj);
            }
            throw new IllegalStateException("Found @HiltViewModel-annotated class " + cls.getName() + " using @AssistedInject but no creation callback was provided in CreationExtras.");
        }

        @Override // androidx.lifecycle.f0.c
        public /* synthetic */ tx2 a(Class cls) {
            return ay2.b(this, cls);
        }

        @Override // androidx.lifecycle.f0.c
        public tx2 b(Class cls, z80 z80Var) {
            final k52 k52Var = new k52();
            tx2 d = d(this.a.a(a0.a(z80Var)).b(k52Var).build(), cls, z80Var);
            d.f(new Closeable() { // from class: pv0
                @Override // java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                    k52.this.a();
                }
            });
            return d;
        }

        @Override // androidx.lifecycle.f0.c
        public /* synthetic */ tx2 c(c41 c41Var, z80 z80Var) {
            return ay2.a(this, c41Var, z80Var);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements z80.c {
        b() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    interface c {
        Map b();

        vx2 f();
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface d {
        Map a();

        Map b();
    }

    public qv0(Map map, f0.c cVar, vx2 vx2Var) {
        this.a = map;
        this.b = cVar;
        this.c = new a(vx2Var);
    }

    public static f0.c d(Activity activity, f0.c cVar) {
        c cVar2 = (c) vi0.a(activity, c.class);
        return new qv0(cVar2.b(), cVar, cVar2.f());
    }

    @Override // androidx.lifecycle.f0.c
    public tx2 a(Class cls) {
        return this.a.containsKey(cls) ? this.c.a(cls) : this.b.a(cls);
    }

    @Override // androidx.lifecycle.f0.c
    public tx2 b(Class cls, z80 z80Var) {
        return this.a.containsKey(cls) ? this.c.b(cls, z80Var) : this.b.b(cls, z80Var);
    }

    @Override // androidx.lifecycle.f0.c
    public /* synthetic */ tx2 c(c41 c41Var, z80 z80Var) {
        return ay2.a(this, c41Var, z80Var);
    }
}
