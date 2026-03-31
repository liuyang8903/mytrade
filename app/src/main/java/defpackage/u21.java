package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class u21 implements Iterator, b91 {
    private int m;
    private int n;
    private boolean o;

    public u21(int i) {
        this.m = i;
    }

    protected abstract Object c(int i);

    protected abstract void e(int i);

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.n < this.m;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object c = c(this.n);
        this.n++;
        this.o = true;
        return c;
    }

    @Override // java.util.Iterator
    public void remove() {
        if (!this.o) {
            throw new IllegalStateException("Call next() before removing an element.");
        }
        int i = this.n - 1;
        this.n = i;
        e(i);
        this.m--;
        this.o = false;
    }
}
