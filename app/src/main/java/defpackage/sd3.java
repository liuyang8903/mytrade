package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class sd3 implements Iterator {
    private int m = 0;
    final /* synthetic */ wd3 n;

    sd3(wd3 wd3Var) {
        this.n = wd3Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        String str;
        int i = this.m;
        str = this.n.m;
        return i < str.length();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        String str;
        int i = this.m;
        str = this.n.m;
        if (i >= str.length()) {
            throw new NoSuchElementException();
        }
        this.m = i + 1;
        return new wd3(String.valueOf(i));
    }
}
