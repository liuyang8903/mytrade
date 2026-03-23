package defpackage;

import java.util.AbstractCollection;
import java.util.Collection;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class n extends AbstractCollection implements Collection, g41 {
    protected n() {
    }

    public abstract int f();

    @Override // java.util.AbstractCollection, java.util.Collection
    public final /* bridge */ int size() {
        return f();
    }
}
