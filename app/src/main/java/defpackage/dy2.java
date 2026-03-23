package defpackage;

import androidx.lifecycle.f0;
import androidx.lifecycle.g;
import defpackage.z80;
import java.util.Arrays;
import java.util.Collection;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class dy2 {
    public static final dy2 a = new dy2();

    private dy2() {
    }

    public final f0.c a(Collection collection) {
        v11.e(collection, "initializers");
        xx2[] xx2VarArr = (xx2[]) collection.toArray(new xx2[0]);
        return new p01((xx2[]) Arrays.copyOf(xx2VarArr, xx2VarArr.length));
    }

    public final tx2 b(c41 c41Var, z80 z80Var, xx2... xx2VarArr) {
        tx2 tx2Var;
        xx2 xx2Var;
        lr0 b;
        v11.e(c41Var, "modelClass");
        v11.e(z80Var, "extras");
        v11.e(xx2VarArr, "initializers");
        int length = xx2VarArr.length;
        int i = 0;
        while (true) {
            tx2Var = null;
            if (i >= length) {
                xx2Var = null;
                break;
            }
            xx2Var = xx2VarArr[i];
            if (v11.a(xx2Var.a(), c41Var)) {
                break;
            }
            i++;
        }
        if (xx2Var != null && (b = xx2Var.b()) != null) {
            tx2Var = (tx2) b.g(z80Var);
        }
        if (tx2Var != null) {
            return tx2Var;
        }
        throw new IllegalArgumentException(("No initializer set for given class " + ey2.a(c41Var)).toString());
    }

    public final z80 c(gy2 gy2Var) {
        v11.e(gy2Var, "owner");
        return gy2Var instanceof g ? ((g) gy2Var).j() : z80.b.c;
    }

    public final f0.c d(gy2 gy2Var) {
        v11.e(gy2Var, "owner");
        return gy2Var instanceof g ? ((g) gy2Var).i() : wb0.a;
    }

    public final String e(c41 c41Var) {
        v11.e(c41Var, "modelClass");
        String a2 = ey2.a(c41Var);
        if (a2 == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return "androidx.lifecycle.ViewModelProvider.DefaultKey:" + a2;
    }

    public final tx2 f() {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }
}
