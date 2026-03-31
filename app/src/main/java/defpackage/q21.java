package defpackage;

import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class q21 implements oh0 {
    private final Map a = new HashMap();

    @Override // defpackage.oh0
    public lh0 a(long j) {
        return (lh0) this.a.get(Long.valueOf(j));
    }

    @Override // defpackage.oh0
    public void b(long j) {
        this.a.remove(Long.valueOf(j));
    }

    @Override // defpackage.oh0
    public void c(lh0 lh0Var) {
        this.a.put(Long.valueOf(lh0Var.b()), lh0Var);
    }
}
