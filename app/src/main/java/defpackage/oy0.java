package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class oy0 implements Iterator, f41 {
    private final Iterator m;
    private int n;

    public oy0(Iterator it) {
        v11.e(it, "iterator");
        this.m = it;
    }

    @Override // java.util.Iterator
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final my0 next() {
        int i = this.n;
        this.n = i + 1;
        if (i < 0) {
            l10.p();
        }
        return new my0(i, this.m.next());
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
