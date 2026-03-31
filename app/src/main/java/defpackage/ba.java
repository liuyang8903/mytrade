package defpackage;

import defpackage.hw2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ba implements hw2.c {
    private final hw2.c a;
    private final s9 b;

    public ba(hw2.c cVar, s9 s9Var) {
        k61.e(cVar, "delegate");
        k61.e(s9Var, "autoCloser");
        this.a = cVar;
        this.b = s9Var;
    }

    @Override // hw2.c
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public x9 a(hw2.b bVar) {
        k61.e(bVar, "configuration");
        return new x9(this.a.a(bVar), this.b);
    }
}
