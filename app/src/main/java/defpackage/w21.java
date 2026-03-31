package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class w21 implements Iterable, b91 {
    private final lv0 m;

    public w21(lv0 lv0Var) {
        k61.e(lv0Var, "iteratorFactory");
        this.m = lv0Var;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new x21((Iterator) this.m.invoke());
    }
}
