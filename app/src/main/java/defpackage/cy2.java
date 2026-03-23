package defpackage;

import androidx.lifecycle.f0;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class cy2 {
    public static final tx2 a(f0.c cVar, c41 c41Var, z80 z80Var) {
        v11.e(cVar, "factory");
        v11.e(c41Var, "modelClass");
        v11.e(z80Var, "extras");
        try {
            try {
                return cVar.c(c41Var, z80Var);
            } catch (AbstractMethodError unused) {
                return cVar.b(z31.a(c41Var), z80Var);
            }
        } catch (AbstractMethodError unused2) {
            return cVar.a(z31.a(c41Var));
        }
    }
}
