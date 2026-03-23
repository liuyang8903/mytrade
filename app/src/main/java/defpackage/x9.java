package defpackage;

import defpackage.ik2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class x9 implements ik2.c {
    private final ik2.c a;
    private final v9 b;

    public x9(ik2.c cVar, v9 v9Var) {
        v11.e(cVar, "delegate");
        v11.e(v9Var, "autoCloser");
        this.a = cVar;
        this.b = v9Var;
    }

    @Override // ik2.c
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public w9 a(ik2.b bVar) {
        v11.e(bVar, "configuration");
        return new w9(this.a.a(bVar), this.b);
    }
}
