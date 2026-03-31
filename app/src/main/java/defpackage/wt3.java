package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class wt3 implements Iterator {
    private int m = 0;
    final /* synthetic */ au3 n;

    wt3(au3 au3Var) {
        this.n = au3Var;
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
        return new au3(String.valueOf(i));
    }
}
