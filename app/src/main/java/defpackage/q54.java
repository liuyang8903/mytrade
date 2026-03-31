package defpackage;

import java.util.NoSuchElementException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class q54 extends s54 {
    private int m = 0;
    private final int n;
    final /* synthetic */ e64 o;

    q54(e64 e64Var) {
        this.o = e64Var;
        this.n = e64Var.f();
    }

    @Override // defpackage.u54
    public final byte a() {
        int i = this.m;
        if (i >= this.n) {
            throw new NoSuchElementException();
        }
        this.m = i + 1;
        return this.o.d(i);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.m < this.n;
    }
}
