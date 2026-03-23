package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ny0 implements Iterable, f41 {
    private final jr0 m;

    public ny0(jr0 jr0Var) {
        v11.e(jr0Var, "iteratorFactory");
        this.m = jr0Var;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new oy0((Iterator) this.m.b());
    }
}
