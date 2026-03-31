package defpackage;

import androidx.lifecycle.f0;
import androidx.lifecycle.g;
import defpackage.la0;
import java.util.Arrays;
import java.util.Collection;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class vb3 {
    public static final vb3 a = new vb3();

    private vb3() {
    }

    public final f0.c a(Collection collection) {
        k61.e(collection, "initializers");
        pb3[] pb3VarArr = (pb3[]) collection.toArray(new pb3[0]);
        return new a51((pb3[]) Arrays.copyOf(pb3VarArr, pb3VarArr.length));
    }

    public final lb3 b(w81 w81Var, la0 la0Var, pb3... pb3VarArr) {
        lb3 lb3Var;
        pb3 pb3Var;
        nv0 b;
        k61.e(w81Var, "modelClass");
        k61.e(la0Var, "extras");
        k61.e(pb3VarArr, "initializers");
        int length = pb3VarArr.length;
        int i = 0;
        while (true) {
            lb3Var = null;
            if (i >= length) {
                pb3Var = null;
                break;
            }
            pb3Var = pb3VarArr[i];
            if (k61.a(pb3Var.a(), w81Var)) {
                break;
            }
            i++;
        }
        if (pb3Var != null && (b = pb3Var.b()) != null) {
            lb3Var = (lb3) b.invoke(la0Var);
        }
        if (lb3Var != null) {
            return lb3Var;
        }
        throw new IllegalArgumentException(("No initializer set for given class " + wb3.a(w81Var)).toString());
    }

    public final la0 c(yb3 yb3Var) {
        k61.e(yb3Var, "owner");
        return yb3Var instanceof g ? ((g) yb3Var).j() : la0.b.c;
    }

    public final f0.c d(yb3 yb3Var) {
        k61.e(yb3Var, "owner");
        return yb3Var instanceof g ? ((g) yb3Var).i() : ud0.a;
    }

    public final String e(w81 w81Var) {
        k61.e(w81Var, "modelClass");
        String a2 = wb3.a(w81Var);
        if (a2 == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return "androidx.lifecycle.ViewModelProvider.DefaultKey:" + a2;
    }

    public final lb3 f() {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }
}
