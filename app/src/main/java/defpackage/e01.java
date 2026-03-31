package defpackage;

import androidx.lifecycle.a0;
import androidx.lifecycle.f0;
import defpackage.la0;
import java.io.Closeable;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class e01 implements f0.c {
    public static final la0.c d = new a();
    private final Map a;
    private final f0.c b;
    private final f0.c c;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements la0.c {
        a() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b implements f0.c {
        final /* synthetic */ nb3 a;

        b(nb3 nb3Var) {
            this.a = nb3Var;
        }

        private lb3 d(mb3 mb3Var, Class cls, la0 la0Var) {
            y72 y72Var = (y72) ((c) il0.a(mb3Var, c.class)).a().get(cls);
            nv0 nv0Var = (nv0) la0Var.a(e01.d);
            Object obj = ((c) il0.a(mb3Var, c.class)).b().get(cls);
            if (obj == null) {
                if (nv0Var != null) {
                    throw new IllegalStateException("Found creation callback but class " + cls.getName() + " does not have an assisted factory specified in @HiltViewModel.");
                }
                if (y72Var != null) {
                    return (lb3) y72Var.get();
                }
                throw new IllegalStateException("Expected the @HiltViewModel-annotated class " + cls.getName() + " to be available in the multi-binding of @HiltViewModelMap but none was found.");
            }
            if (y72Var != null) {
                throw new AssertionError("Found the @HiltViewModel-annotated class " + cls.getName() + " in both the multi-bindings of @HiltViewModelMap and @HiltViewModelAssistedMap.");
            }
            if (nv0Var != null) {
                return (lb3) nv0Var.invoke(obj);
            }
            throw new IllegalStateException("Found @HiltViewModel-annotated class " + cls.getName() + " using @AssistedInject but no creation callback was provided in CreationExtras.");
        }

        @Override // androidx.lifecycle.f0.c
        public /* synthetic */ lb3 a(Class cls) {
            return sb3.b(this, cls);
        }

        @Override // androidx.lifecycle.f0.c
        public lb3 b(Class cls, la0 la0Var) {
            final ff2 ff2Var = new ff2();
            lb3 d = d(this.a.a(a0.a(la0Var)).b(ff2Var).build(), cls, la0Var);
            d.b(new Closeable() { // from class: f01
                @Override // java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                    ff2.this.a();
                }
            });
            return d;
        }

        @Override // androidx.lifecycle.f0.c
        public /* synthetic */ lb3 c(w81 w81Var, la0 la0Var) {
            return sb3.a(this, w81Var, la0Var);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface c {
        Map a();

        Map b();
    }

    public e01(Map map, f0.c cVar, nb3 nb3Var) {
        this.a = map;
        this.b = cVar;
        this.c = new b(nb3Var);
    }

    @Override // androidx.lifecycle.f0.c
    public lb3 a(Class cls) {
        return this.a.containsKey(cls) ? this.c.a(cls) : this.b.a(cls);
    }

    @Override // androidx.lifecycle.f0.c
    public lb3 b(Class cls, la0 la0Var) {
        return this.a.containsKey(cls) ? this.c.b(cls, la0Var) : this.b.b(cls, la0Var);
    }

    @Override // androidx.lifecycle.f0.c
    public /* synthetic */ lb3 c(w81 w81Var, la0 la0Var) {
        return sb3.a(this, w81Var, la0Var);
    }
}
