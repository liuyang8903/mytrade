package defpackage;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class z42 implements t30 {
    private final Set a;
    private final Set b;
    private final Set c;
    private final Set d;
    private final Set e;
    private final Set f;
    private final t30 g;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class a implements vy1 {
        private final Set a;
        private final vy1 b;

        public a(Set set, vy1 vy1Var) {
            this.a = set;
            this.b = vy1Var;
        }
    }

    z42(n30 n30Var, t30 t30Var) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (mc0 mc0Var : n30Var.g()) {
            if (mc0Var.d()) {
                if (mc0Var.f()) {
                    hashSet4.add(mc0Var.b());
                } else {
                    hashSet.add(mc0Var.b());
                }
            } else if (mc0Var.c()) {
                hashSet3.add(mc0Var.b());
            } else if (mc0Var.f()) {
                hashSet5.add(mc0Var.b());
            } else {
                hashSet2.add(mc0Var.b());
            }
        }
        if (!n30Var.k().isEmpty()) {
            hashSet.add(sz1.b(vy1.class));
        }
        this.a = Collections.unmodifiableSet(hashSet);
        this.b = Collections.unmodifiableSet(hashSet2);
        this.c = Collections.unmodifiableSet(hashSet3);
        this.d = Collections.unmodifiableSet(hashSet4);
        this.e = Collections.unmodifiableSet(hashSet5);
        this.f = n30Var.k();
        this.g = t30Var;
    }

    @Override // defpackage.t30
    public Object a(Class cls) {
        if (!this.a.contains(sz1.b(cls))) {
            throw new rc0(String.format("Attempting to request an undeclared dependency %s.", cls));
        }
        Object a2 = this.g.a(cls);
        return !cls.equals(vy1.class) ? a2 : new a(this.f, (vy1) a2);
    }

    @Override // defpackage.t30
    public Set b(sz1 sz1Var) {
        if (this.d.contains(sz1Var)) {
            return this.g.b(sz1Var);
        }
        throw new rc0(String.format("Attempting to request an undeclared dependency Set<%s>.", sz1Var));
    }

    @Override // defpackage.t30
    public oy1 c(Class cls) {
        return f(sz1.b(cls));
    }

    @Override // defpackage.t30
    public oy1 d(sz1 sz1Var) {
        if (this.e.contains(sz1Var)) {
            return this.g.d(sz1Var);
        }
        throw new rc0(String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", sz1Var));
    }

    @Override // defpackage.t30
    public /* synthetic */ Set e(Class cls) {
        return s30.e(this, cls);
    }

    @Override // defpackage.t30
    public oy1 f(sz1 sz1Var) {
        if (this.b.contains(sz1Var)) {
            return this.g.f(sz1Var);
        }
        throw new rc0(String.format("Attempting to request an undeclared dependency Provider<%s>.", sz1Var));
    }

    @Override // defpackage.t30
    public Object g(sz1 sz1Var) {
        if (this.a.contains(sz1Var)) {
            return this.g.g(sz1Var);
        }
        throw new rc0(String.format("Attempting to request an undeclared dependency %s.", sz1Var));
    }
}
