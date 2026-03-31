package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.PointerIcon;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class c32 {
    private final PointerIcon a;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class a {
        static PointerIcon a(Context context, int i) {
            return PointerIcon.getSystemIcon(context, i);
        }
    }

    private c32(PointerIcon pointerIcon) {
        this.a = pointerIcon;
    }

    public static c32 b(Context context, int i) {
        return Build.VERSION.SDK_INT >= 24 ? new c32(a.a(context, i)) : new c32(null);
    }

    public Object a() {
        return this.a;
    }
}
