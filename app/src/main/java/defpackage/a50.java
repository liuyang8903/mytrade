package defpackage;

import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class a50 implements c50 {
    public static /* synthetic */ Object b(String str, l40 l40Var, r40 r40Var) {
        try {
            tq0.b(str);
            return l40Var.h().a(r40Var);
        } finally {
            tq0.a();
        }
    }

    @Override // defpackage.c50
    public List a(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (final l40 l40Var : componentRegistrar.getComponents()) {
            final String i = l40Var.i();
            if (i != null) {
                l40Var = l40Var.r(new x40() { // from class: z40
                    @Override // defpackage.x40
                    public final Object a(r40 r40Var) {
                        return a50.b(i, l40Var, r40Var);
                    }
                });
            }
            arrayList.add(l40Var);
        }
        return arrayList;
    }
}
