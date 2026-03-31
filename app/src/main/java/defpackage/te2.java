package defpackage;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class te2 implements r40 {
    private final Set a;
    private final Set b;
    private final Set c;
    private final Set d;
    private final Set e;
    private final Set f;
    private final r40 g;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class a implements g82 {
        private final Set a;
        private final g82 b;

        public a(Set set, g82 g82Var) {
            this.a = set;
            this.b = g82Var;
        }
    }

    te2(l40 l40Var, r40 r40Var) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (ie0 ie0Var : l40Var.g()) {
            if (ie0Var.d()) {
                if (ie0Var.f()) {
                    hashSet4.add(ie0Var.b());
                } else {
                    hashSet.add(ie0Var.b());
                }
            } else if (ie0Var.c()) {
                hashSet3.add(ie0Var.b());
            } else if (ie0Var.f()) {
                hashSet5.add(ie0Var.b());
            } else {
                hashSet2.add(ie0Var.b());
            }
        }
        if (!l40Var.k().isEmpty()) {
            hashSet.add(c92.b(g82.class));
        }
        this.a = Collections.unmodifiableSet(hashSet);
        this.b = Collections.unmodifiableSet(hashSet2);
        this.c = Collections.unmodifiableSet(hashSet3);
        this.d = Collections.unmodifiableSet(hashSet4);
        this.e = Collections.unmodifiableSet(hashSet5);
        this.f = l40Var.k();
        this.g = r40Var;
    }

    @Override // defpackage.r40
    public Object a(Class cls) {
        if (!this.a.contains(c92.b(cls))) {
            throw new re0(String.format("Attempting to request an undeclared dependency %s.", cls));
        }
        Object a2 = this.g.a(cls);
        return !cls.equals(g82.class) ? a2 : new a(this.f, (g82) a2);
    }

    @Override // defpackage.r40
    public Set b(c92 c92Var) {
        if (this.d.contains(c92Var)) {
            return this.g.b(c92Var);
        }
        throw new re0(String.format("Attempting to request an undeclared dependency Set<%s>.", c92Var));
    }

    @Override // defpackage.r40
    public z72 c(Class cls) {
        return f(c92.b(cls));
    }

    @Override // defpackage.r40
    public z72 d(c92 c92Var) {
        if (this.e.contains(c92Var)) {
            return this.g.d(c92Var);
        }
        throw new re0(String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", c92Var));
    }

    @Override // defpackage.r40
    public /* synthetic */ Set e(Class cls) {
        return q40.e(this, cls);
    }

    @Override // defpackage.r40
    public z72 f(c92 c92Var) {
        if (this.b.contains(c92Var)) {
            return this.g.f(c92Var);
        }
        throw new re0(String.format("Attempting to request an undeclared dependency Provider<%s>.", c92Var));
    }

    @Override // defpackage.r40
    public Object g(c92 c92Var) {
        if (this.a.contains(c92Var)) {
            return this.g.g(c92Var);
        }
        throw new re0(String.format("Attempting to request an undeclared dependency %s.", c92Var));
    }
}
