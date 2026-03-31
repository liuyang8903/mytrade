package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class l40 {
    private final String a;
    private final Set b;
    private final Set c;
    private final int d;
    private final int e;
    private final x40 f;
    private final Set g;

    public static b c(c92 c92Var) {
        return new b(c92Var, new c92[0]);
    }

    public static b d(c92 c92Var, c92... c92VarArr) {
        return new b(c92Var, c92VarArr);
    }

    public static b e(Class cls) {
        return new b(cls, new Class[0]);
    }

    public static b f(Class cls, Class... clsArr) {
        return new b(cls, clsArr);
    }

    public static l40 l(final Object obj, Class cls) {
        return m(cls).f(new x40() { // from class: j40
            @Override // defpackage.x40
            public final Object a(r40 r40Var) {
                return l40.b(obj, r40Var);
            }
        }).d();
    }

    public static b m(Class cls) {
        return e(cls).g();
    }

    public static l40 q(final Object obj, Class cls, Class... clsArr) {
        return f(cls, clsArr).f(new x40() { // from class: k40
            @Override // defpackage.x40
            public final Object a(r40 r40Var) {
                return l40.a(obj, r40Var);
            }
        }).d();
    }

    public Set g() {
        return this.c;
    }

    public x40 h() {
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

    public l40 r(x40 x40Var) {
        return new l40(this.a, this.b, this.c, this.d, this.e, x40Var, this.g);
    }

    public String toString() {
        return "Component<" + Arrays.toString(this.b.toArray()) + ">{" + this.d + ", type=" + this.e + ", deps=" + Arrays.toString(this.c.toArray()) + "}";
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class b {
        private String a;
        private final Set b;
        private final Set c;
        private int d;
        private int e;
        private x40 f;
        private final Set g;

        /* JADX INFO: Access modifiers changed from: private */
        public b g() {
            this.e = 1;
            return this;
        }

        private b i(int i) {
            y42.d(this.d == 0, "Instantiation type has already been set.");
            this.d = i;
            return this;
        }

        private void j(c92 c92Var) {
            y42.a(!this.b.contains(c92Var), "Components are not allowed to depend on interfaces they themselves provide.");
        }

        public b b(ie0 ie0Var) {
            y42.c(ie0Var, "Null dependency");
            j(ie0Var.b());
            this.c.add(ie0Var);
            return this;
        }

        public b c() {
            return i(1);
        }

        public l40 d() {
            y42.d(this.f != null, "Missing required property: factory.");
            return new l40(this.a, new HashSet(this.b), new HashSet(this.c), this.d, this.e, this.f, this.g);
        }

        public b e() {
            return i(2);
        }

        public b f(x40 x40Var) {
            this.f = (x40) y42.c(x40Var, "Null factory");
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
            y42.c(cls, "Null interface");
            hashSet.add(c92.b(cls));
            for (Class cls2 : clsArr) {
                y42.c(cls2, "Null interface");
                this.b.add(c92.b(cls2));
            }
        }

        private b(c92 c92Var, c92... c92VarArr) {
            this.a = null;
            HashSet hashSet = new HashSet();
            this.b = hashSet;
            this.c = new HashSet();
            this.d = 0;
            this.e = 0;
            this.g = new HashSet();
            y42.c(c92Var, "Null interface");
            hashSet.add(c92Var);
            for (c92 c92Var2 : c92VarArr) {
                y42.c(c92Var2, "Null interface");
            }
            Collections.addAll(this.b, c92VarArr);
        }
    }

    private l40(String str, Set set, Set set2, int i, int i2, x40 x40Var, Set set3) {
        this.a = str;
        this.b = Collections.unmodifiableSet(set);
        this.c = Collections.unmodifiableSet(set2);
        this.d = i;
        this.e = i2;
        this.f = x40Var;
        this.g = Collections.unmodifiableSet(set3);
    }

    public static /* synthetic */ Object a(Object obj, r40 r40Var) {
        return obj;
    }

    public static /* synthetic */ Object b(Object obj, r40 r40Var) {
        return obj;
    }
}
