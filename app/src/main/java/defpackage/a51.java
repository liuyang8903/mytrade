package defpackage;

import androidx.lifecycle.f0;
import java.util.Arrays;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class a51 implements f0.c {
    private final pb3[] a;

    public a51(pb3... pb3VarArr) {
        k61.e(pb3VarArr, "initializers");
        this.a = pb3VarArr;
    }

    @Override // androidx.lifecycle.f0.c
    public /* synthetic */ lb3 a(Class cls) {
        return sb3.b(this, cls);
    }

    @Override // androidx.lifecycle.f0.c
    public lb3 b(Class cls, la0 la0Var) {
        k61.e(cls, "modelClass");
        k61.e(la0Var, "extras");
        vb3 vb3Var = vb3.a;
        w81 c = t81.c(cls);
        pb3[] pb3VarArr = this.a;
        return vb3Var.b(c, la0Var, (pb3[]) Arrays.copyOf(pb3VarArr, pb3VarArr.length));
    }

    @Override // androidx.lifecycle.f0.c
    public /* synthetic */ lb3 c(w81 w81Var, la0 la0Var) {
        return sb3.a(this, w81Var, la0Var);
    }
}
