package defpackage;

import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class uf3 extends de3 {
    @Override // defpackage.de3
    public final nd3 a(String str, rl3 rl3Var, List list) {
        if (str == null || str.isEmpty() || !rl3Var.h(str)) {
            throw new IllegalArgumentException(String.format("Command not found: %s", str));
        }
        nd3 d = rl3Var.d(str);
        if (d instanceof sc3) {
            return ((sc3) d).a(rl3Var, list);
        }
        throw new IllegalArgumentException(String.format("Function %s is not defined", str));
    }
}
