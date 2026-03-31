package defpackage;

import android.util.SparseArray;
import android.view.View;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class vc1 {
    private static final SparseArray a = new SparseArray();

    public static Object a(View view, Object obj, int i) {
        Object tag = view.getTag(i);
        view.setTag(i, obj);
        return tag;
    }
}
