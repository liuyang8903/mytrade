package androidx.transition;

import android.view.ViewGroup;
import defpackage.a12;
import defpackage.g03;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class n {
    public static n a(ViewGroup viewGroup) {
        g03.a(viewGroup.getTag(a12.f));
        return null;
    }

    static void b(ViewGroup viewGroup, n nVar) {
        viewGroup.setTag(a12.f, nVar);
    }
}
