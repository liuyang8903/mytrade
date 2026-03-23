package defpackage;

import androidx.lifecycle.f0;
import java.util.Arrays;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class p01 implements f0.c {
    private final xx2[] a;

    public p01(xx2... xx2VarArr) {
        v11.e(xx2VarArr, "initializers");
        this.a = xx2VarArr;
    }

    @Override // androidx.lifecycle.f0.c
    public /* synthetic */ tx2 a(Class cls) {
        return ay2.b(this, cls);
    }

    @Override // androidx.lifecycle.f0.c
    public tx2 b(Class cls, z80 z80Var) {
        v11.e(cls, "modelClass");
        v11.e(z80Var, "extras");
        dy2 dy2Var = dy2.a;
        c41 c = z31.c(cls);
        xx2[] xx2VarArr = this.a;
        return dy2Var.b(c, z80Var, (xx2[]) Arrays.copyOf(xx2VarArr, xx2VarArr.length));
    }

    @Override // androidx.lifecycle.f0.c
    public /* synthetic */ tx2 c(c41 c41Var, z80 z80Var) {
        return ay2.a(this, c41Var, z80Var);
    }
}
