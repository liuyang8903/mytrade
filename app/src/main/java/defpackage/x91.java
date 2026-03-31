package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class x91 implements mw0, Serializable {
    private final int arity;

    public x91(int i) {
        this.arity = i;
    }

    @Override // defpackage.mw0
    public int getArity() {
        return this.arity;
    }

    public String toString() {
        String h = kd2.h(this);
        k61.d(h, "renderLambdaToString(...)");
        return h;
    }
}
