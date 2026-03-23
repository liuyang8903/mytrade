package defpackage;

import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class gy0 implements if0 {
    private final Map a = new HashMap();

    @Override // defpackage.if0
    public ff0 a(long j) {
        return (ff0) this.a.get(Long.valueOf(j));
    }

    @Override // defpackage.if0
    public void b(long j) {
        this.a.remove(Long.valueOf(j));
    }

    @Override // defpackage.if0
    public void c(ff0 ff0Var) {
        this.a.put(Long.valueOf(ff0Var.b()), ff0Var);
    }
}
