package defpackage;

import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class c40 implements e40 {
    public static /* synthetic */ Object b(String str, n30 n30Var, t30 t30Var) {
        try {
            in0.b(str);
            return n30Var.h().a(t30Var);
        } finally {
            in0.a();
        }
    }

    @Override // defpackage.e40
    public List a(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (final n30 n30Var : componentRegistrar.getComponents()) {
            final String i = n30Var.i();
            if (i != null) {
                n30Var = n30Var.r(new z30() { // from class: b40
                    @Override // defpackage.z30
                    public final Object a(t30 t30Var) {
                        return c40.b(i, n30Var, t30Var);
                    }
                });
            }
            arrayList.add(n30Var);
        }
        return arrayList;
    }
}
