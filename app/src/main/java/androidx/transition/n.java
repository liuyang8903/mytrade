package androidx.transition;

import android.view.ViewGroup;
import defpackage.he3;
import defpackage.ka2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class n {
    public static n a(ViewGroup viewGroup) {
        he3.a(viewGroup.getTag(ka2.f));
        return null;
    }

    static void b(ViewGroup viewGroup, n nVar) {
        viewGroup.setTag(ka2.f, nVar);
    }
}
