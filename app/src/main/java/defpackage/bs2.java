package defpackage;

import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class bs2 implements as2 {
    private final Set a;
    private final zr2 b;
    private final es2 c;

    bs2(Set set, zr2 zr2Var, es2 es2Var) {
        this.a = set;
        this.b = zr2Var;
        this.c = es2Var;
    }

    @Override // defpackage.as2
    public wr2 a(String str, Class cls, gi0 gi0Var, rr2 rr2Var) {
        if (this.a.contains(gi0Var)) {
            return new ds2(this.b, str, gi0Var, rr2Var, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", gi0Var, this.a));
    }
}
