package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class v10 {
    private final Context a;

    public v10(Context context) {
        this.a = context;
    }

    public Drawable a(int i) {
        return b(i, j02.H);
    }

    public Drawable b(int i, int i2) {
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(c70.c(this.a, i2), PorterDuff.Mode.SRC_ATOP);
        Drawable drawable = this.a.getDrawable(i);
        if (drawable != null) {
            drawable.mutate();
            drawable.setColorFilter(porterDuffColorFilter);
        }
        return drawable;
    }

    public Drawable c(int i) {
        return b(i, j02.I);
    }
}
