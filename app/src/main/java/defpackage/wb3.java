package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class wb3 implements Iterator {
    private int m = 0;
    final /* synthetic */ bc3 n;

    wb3(bc3 bc3Var) {
        this.n = bc3Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.m < this.n.r();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        if (this.m < this.n.r()) {
            bc3 bc3Var = this.n;
            int i = this.m;
            this.m = i + 1;
            return bc3Var.s(i);
        }
        throw new NoSuchElementException("Out of bounds index: " + this.m);
    }
}
