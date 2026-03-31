package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class r13 {
    public final f90 a;
    private final Object[] b;
    private final b13[] c;
    private int d;

    public r13(f90 f90Var, int i) {
        this.a = f90Var;
        this.b = new Object[i];
        this.c = new b13[i];
    }

    public final void a(b13 b13Var, Object obj) {
        Object[] objArr = this.b;
        int i = this.d;
        objArr[i] = obj;
        b13[] b13VarArr = this.c;
        this.d = i + 1;
        k61.c(b13Var, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        b13VarArr[i] = b13Var;
    }

    public final void b(f90 f90Var) {
        int length = this.c.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i = length - 1;
            b13 b13Var = this.c[length];
            k61.b(b13Var);
            b13Var.b0(f90Var, this.b[length]);
            if (i < 0) {
                return;
            } else {
                length = i;
            }
        }
    }
}
