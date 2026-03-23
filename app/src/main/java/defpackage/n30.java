package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class n30 {
    private final String a;
    private final Set b;
    private final Set c;
    private final int d;
    private final int e;
    private final z30 f;
    private final Set g;

    public static b c(sz1 sz1Var) {
        return new b(sz1Var, new sz1[0]);
    }

    public static b d(sz1 sz1Var, sz1... sz1VarArr) {
        return new b(sz1Var, sz1VarArr);
    }

    public static b e(Class cls) {
        return new b(cls, new Class[0]);
    }

    public static b f(Class cls, Class... clsArr) {
        return new b(cls, clsArr);
    }

    public static n30 l(final Object obj, Class cls) {
        return m(cls).f(new z30() { // from class: l30
            @Override // defpackage.z30
            public final Object a(t30 t30Var) {
                return n30.b(obj, t30Var);
            }
        }).d();
    }

    public static b m(Class cls) {
        return e(cls).g();
    }

    public static n30 q(final Object obj, Class cls, Class... clsArr) {
        return f(cls, clsArr).f(new z30() { // from class: m30
            @Override // defpackage.z30
            public final Object a(t30 t30Var) {
                return n30.a(obj, t30Var);
            }
        }).d();
    }

    public Set g() {
        return this.c;
    }

    public z30 h() {
        return this.f;
    }

    public String i() {
        return this.a;
    }

    public Set j() {
        return this.b;
    }

    public Set k() {
        return this.g;
    }

    public boolean n() {
        return this.d == 1;
    }

    public boolean o() {
        return this.d == 2;
    }

    public boolean p() {
        return this.e == 0;
    }

    public n30 r(z30 z30Var) {
        return new n30(this.a, this.b, this.c, this.d, this.e, z30Var, this.g);
    }

    public String toString() {
        return "Component<" + Arrays.toString(this.b.toArray()) + ">{" + this.d + ", type=" + this.e + ", deps=" + Arrays.toString(this.c.toArray()) + "}";
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class b {
        private String a;
        private final Set b;
        private final Set c;
        private int d;
        private int e;
        private z30 f;
        private final Set g;

        /* JADX INFO: Access modifiers changed from: private */
        public b g() {
            this.e = 1;
            return this;
        }

        private b i(int i) {
            lw1.d(this.d == 0, "Instantiation type has already been set.");
            this.d = i;
            return this;
        }

        private void j(sz1 sz1Var) {
            lw1.a(!this.b.contains(sz1Var), "Components are not allowed to depend on interfaces they themselves provide.");
        }

        public b b(mc0 mc0Var) {
            lw1.c(mc0Var, "Null dependency");
            j(mc0Var.b());
            this.c.add(mc0Var);
            return this;
        }

        public b c() {
            return i(1);
        }

        public n30 d() {
            lw1.d(this.f != null, "Missing required property: factory.");
            return new n30(this.a, new HashSet(this.b), new HashSet(this.c), this.d, this.e, this.f, this.g);
        }

        public b e() {
            return i(2);
        }

        public b f(z30 z30Var) {
            this.f = (z30) lw1.c(z30Var, "Null factory");
            return this;
        }

        public b h(String str) {
            this.a = str;
            return this;
        }

        private b(Class cls, Class... clsArr) {
            this.a = null;
            HashSet hashSet = new HashSet();
            this.b = hashSet;
            this.c = new HashSet();
            this.d = 0;
            this.e = 0;
            this.g = new HashSet();
            lw1.c(cls, "Null interface");
            hashSet.add(sz1.b(cls));
            for (Class cls2 : clsArr) {
                lw1.c(cls2, "Null interface");
                this.b.add(sz1.b(cls2));
            }
        }

        private b(sz1 sz1Var, sz1... sz1VarArr) {
            this.a = null;
            HashSet hashSet = new HashSet();
            this.b = hashSet;
            this.c = new HashSet();
            this.d = 0;
            this.e = 0;
            this.g = new HashSet();
            lw1.c(sz1Var, "Null interface");
            hashSet.add(sz1Var);
            for (sz1 sz1Var2 : sz1VarArr) {
                lw1.c(sz1Var2, "Null interface");
            }
            Collections.addAll(this.b, sz1VarArr);
        }
    }

    private n30(String str, Set set, Set set2, int i, int i2, z30 z30Var, Set set3) {
        this.a = str;
        this.b = Collections.unmodifiableSet(set);
        this.c = Collections.unmodifiableSet(set2);
        this.d = i;
        this.e = i2;
        this.f = z30Var;
        this.g = Collections.unmodifiableSet(set3);
    }

    public static /* synthetic */ Object a(Object obj, t30 t30Var) {
        return obj;
    }

    public static /* synthetic */ Object b(Object obj, t30 t30Var) {
        return obj;
    }
}
