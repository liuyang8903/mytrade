package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class as3 implements Iterator {
    private int m = 0;
    final /* synthetic */ fs3 n;

    as3(fs3 fs3Var) {
        this.n = fs3Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.m < this.n.p();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        if (this.m < this.n.p()) {
            fs3 fs3Var = this.n;
            int i = this.m;
            this.m = i + 1;
            return fs3Var.r(i);
        }
        throw new NoSuchElementException("Out of bounds index: " + this.m);
    }
}
