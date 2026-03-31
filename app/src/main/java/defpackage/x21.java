package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class x21 implements Iterator, b91 {
    private final Iterator m;
    private int n;

    public x21(Iterator it) {
        k61.e(it, "iterator");
        this.m = it;
    }

    @Override // java.util.Iterator
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final v21 next() {
        int i = this.n;
        this.n = i + 1;
        if (i < 0) {
            l20.s();
        }
        return new v21(i, this.m.next());
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.m.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
