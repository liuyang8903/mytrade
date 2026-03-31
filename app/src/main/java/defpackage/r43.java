package defpackage;

import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class r43 implements q43 {
    private final Set a;
    private final p43 b;
    private final u43 c;

    r43(Set set, p43 p43Var, u43 u43Var) {
        this.a = set;
        this.b = p43Var;
        this.c = u43Var;
    }

    @Override // defpackage.q43
    public m43 a(String str, Class cls, tk0 tk0Var, i43 i43Var) {
        if (this.a.contains(tk0Var)) {
            return new t43(this.b, str, tk0Var, i43Var, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", tk0Var, this.a));
    }
}
