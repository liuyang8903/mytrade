package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class qd2 {
    private final List a;

    private qd2(int i) {
        this.a = new ArrayList(i);
    }

    public static qd2 c(int i) {
        return new qd2(i);
    }

    public qd2 a(Object obj) {
        this.a.add(nw1.c(obj, "Set contributions cannot be null"));
        return this;
    }

    public Set b() {
        return this.a.isEmpty() ? Collections.EMPTY_SET : this.a.size() == 1 ? Collections.singleton(this.a.get(0)) : Collections.unmodifiableSet(new HashSet(this.a));
    }
}
