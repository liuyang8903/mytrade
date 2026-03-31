package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class vm2 extends wm2 implements Iterator, s80, b91 {
    private int m;
    private Object n;
    private Iterator o;
    private s80 p;

    private final Throwable e() {
        int i = this.m;
        if (i == 4) {
            return new NoSuchElementException();
        }
        if (i == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.m);
    }

    private final Object g() {
        if (hasNext()) {
            return next();
        }
        throw new NoSuchElementException();
    }

    @Override // defpackage.wm2
    public Object c(Object obj, s80 s80Var) {
        this.n = obj;
        this.m = 3;
        this.p = s80Var;
        Object e = l61.e();
        if (e == l61.e()) {
            jc0.c(s80Var);
        }
        return e == l61.e() ? e : b83.a;
    }

    @Override // defpackage.s80
    public f90 getContext() {
        return fk0.m;
    }

    public final void h(s80 s80Var) {
        this.p = s80Var;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        while (true) {
            int i = this.m;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2 || i == 3) {
                        return true;
                    }
                    if (i == 4) {
                        return false;
                    }
                    throw e();
                }
                Iterator it = this.o;
                k61.b(it);
                if (it.hasNext()) {
                    this.m = 2;
                    return true;
                }
                this.o = null;
            }
            this.m = 5;
            s80 s80Var = this.p;
            k61.b(s80Var);
            this.p = null;
            s80Var.resumeWith(we2.b(b83.a));
        }
    }

    @Override // java.util.Iterator
    public Object next() {
        int i = this.m;
        if (i == 0 || i == 1) {
            return g();
        }
        if (i == 2) {
            this.m = 1;
            Iterator it = this.o;
            k61.b(it);
            return it.next();
        }
        if (i != 3) {
            throw e();
        }
        this.m = 0;
        Object obj = this.n;
        this.n = null;
        return obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // defpackage.s80
    public void resumeWith(Object obj) {
        bf2.b(obj);
        this.m = 4;
    }
}
