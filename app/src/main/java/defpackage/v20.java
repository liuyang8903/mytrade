package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class v20 {
    private final Context a;

    public v20(Context context) {
        this.a = context;
    }

    public Drawable a(int i) {
        return b(i, t92.G);
    }

    public Drawable b(int i, int i2) {
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i80.c(this.a, i2), PorterDuff.Mode.SRC_ATOP);
        Drawable drawable = this.a.getDrawable(i);
        if (drawable != null) {
            drawable.mutate();
            drawable.setColorFilter(porterDuffColorFilter);
        }
        return drawable;
    }

    public Drawable c(int i) {
        return b(i, t92.H);
    }
}
