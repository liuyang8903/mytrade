package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class w74 extends y74 {
    /* synthetic */ w74(u74 u74Var) {
        super(null);
    }

    @Override // defpackage.y74
    final void a(Object obj, long j) {
        ((k74) t94.k(obj, j)).b();
    }

    @Override // defpackage.y74
    final void b(Object obj, Object obj2, long j) {
        k74 k74Var = (k74) t94.k(obj, j);
        k74 k74Var2 = (k74) t94.k(obj2, j);
        int size = k74Var.size();
        int size2 = k74Var2.size();
        if (size > 0 && size2 > 0) {
            if (!k74Var.c()) {
                k74Var = k74Var.l(size2 + size);
            }
            k74Var.addAll(k74Var2);
        }
        if (size > 0) {
            k74Var2 = k74Var;
        }
        t94.x(obj, j, k74Var2);
    }
}
